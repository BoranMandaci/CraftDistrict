import java.nio.file.Files
import java.nio.file.StandardCopyOption
import java.util.zip.Deflater
import org.apache.tools.zip.ZipEntry
import java.util.zip.ZipFile
import org.apache.tools.zip.ZipOutputStream
import net.fabricmc.loom.api.LoomGradleExtensionAPI
import net.fabricmc.loom.task.RemapJarTask
import org.gradle.workers.WorkerExecutor
import javax.inject.Inject

plugins {
    id("dev.kikugie.stonecutter")
    id("dev.architectury.loom") version "1.17-SNAPSHOT" apply false
    id("architectury-plugin") version "3.5-SNAPSHOT" apply false
    id("com.gradleup.shadow") version "9.4.3" apply false
}

stonecutter active "1.21.1" /* [SC] DO NOT EDIT */

abstract class ReleaseWorkers @Inject constructor(val executor: WorkerExecutor)

private class ReleaseZipOutputStream(file: java.io.File) : ZipOutputStream(file) {
    fun compressionStrategy(strategy: Int) { def.setStrategy(strategy) }
}

/** Pick the smaller of the two lossless DEFLATE strategies for JSON entries. */
private class JsonCompression : AutoCloseable {
    private val normal = Deflater(Deflater.BEST_COMPRESSION, true)
    private val filtered = Deflater(Deflater.BEST_COMPRESSION, true).apply { setStrategy(Deflater.FILTERED) }
    private val buffer = ByteArray(8192)

    private fun size(deflater: Deflater, data: ByteArray): Int {
        deflater.reset()
        deflater.setInput(data)
        deflater.finish()
        var length = 0
        while (!deflater.finished()) length += deflater.deflate(buffer)
        return length
    }

    fun strategy(data: ByteArray): Int =
        if (size(filtered, data) < size(normal, data)) Deflater.FILTERED else Deflater.DEFAULT_STRATEGY

    override fun close() {
        normal.end()
        filtered.end()
    }
}

// Recompress production archives only. Entry contents, paths and manifests stay intact.
fun compressReleaseJar(archive: java.io.File) {
    val temporary = Files.createTempFile(archive.toPath().parent, archive.name, ".tmp")
    try {
        ZipFile(archive).use { source ->
            ReleaseZipOutputStream(temporary.toFile()).use { output ->
                output.setLevel(Deflater.BEST_COMPRESSION)
                JsonCompression().use { compression ->
                    source.entries().asSequence().forEach { entry ->
                        val copy = ZipEntry(entry.name).apply {
                            time = entry.time
                            size = entry.size
                            comment = entry.comment
                            entry.extra?.let { extra = it }
                        }
                        val json = if (!entry.isDirectory && entry.name.endsWith(".json"))
                            source.getInputStream(entry).use { it.readBytes() } else null
                        output.compressionStrategy(if (json != null) compression.strategy(json) else Deflater.DEFAULT_STRATEGY)
                        output.putNextEntry(copy)
                        if (json != null) output.write(json)
                        else if (!entry.isDirectory) source.getInputStream(entry).use { it.copyTo(output) }
                        output.closeEntry()
                    }
                }
            }
        }
        if (Files.size(temporary) < archive.length()) {
            Files.move(temporary, archive.toPath(), StandardCopyOption.REPLACE_EXISTING)
        }
    } finally {
        Files.deleteIfExists(temporary)
    }
}

subprojects {
    plugins.withId("dev.architectury.loom") {
        extensions.configure<LoomGradleExtensionAPI> {
            runs.configureEach {
                // Limit the development game JVM, independently of the Gradle daemon.
                jvmArguments.add("-Xmx6G")
            }
        }
    }

    tasks.withType<RemapJarTask>().configureEach {
        val workers = project.objects.newInstance(ReleaseWorkers::class.java)
        inputs.property("release_compression_strategy", 2)
        doLast {
            // Loom submits asynchronous work; finish it before touching its output.
            workers.executor.await()
            val archive = archiveFile.get().asFile
            val originalSize = archive.length()
            compressReleaseJar(archive)
            logger.lifecycle("${archive.name}: $originalSize -> ${archive.length()} bytes")
        }
    }
}

tasks.register("chiseledBuild") {
    group = "build"
    description = "Builds all configured Minecraft version and loader combinations."
    dependsOn(stonecutter.tasks.named("build").map { it.values })
}
