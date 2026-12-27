import groovy.json.JsonOutput
import groovy.json.JsonGenerator
import groovy.json.JsonSlurper
import java.io.FilterReader
import java.io.File
import java.io.Reader
import java.io.StringReader
import java.math.BigDecimal
import java.security.MessageDigest
import java.util.zip.Deflater

object DistributionJson {
    val writer: JsonGenerator = JsonGenerator.Options().disableUnicodeEscaping().build()
    private val vectors = setOf("from", "to", "origin", "uv", "translation", "rotation", "scale")

    private fun modelFloat(number: Number): Number {
        val value = number.toFloat()
        require(value.isFinite()) { "Non-finite model coordinate" }
        // Preserve signed zero; every other spelling round-trips to the same Minecraft float.
        if (value.toRawBits() == Int.MIN_VALUE) return value
        val decimal = BigDecimal(value.toString()).stripTrailingZeros()
        return if (decimal.scale() < 0) decimal.setScale(0) else decimal
    }

    @Suppress("UNCHECKED_CAST")
    private fun omitDefaultUvs(element: MutableMap<String, Any?>) {
        fun coordinates(key: String): List<Float>? {
            val values = element[key] as? List<*> ?: return null
            if (values.size != 3 || values.any { it !is Number }) return null
            return values.map { (it as Number).toFloat() }
        }
        val (x, y, z) = coordinates("from") ?: return
        val (X, Y, Z) = coordinates("to") ?: return
        val faces = element["faces"] as? Map<*, *> ?: return
        for ((direction, value) in faces) {
            val face = value as? MutableMap<String, Any?> ?: continue
            val uv = face["uv"] as? List<*> ?: continue
            if (uv.size != 4 || uv.any { it !is Number }) continue
            // Vanilla BlockElement.uvsByFace (1.20.1 and 1.21.1).
            val defaultUv = when (direction) {
                "down" -> floatArrayOf(x, 16f - Z, X, 16f - z)
                "up" -> floatArrayOf(x, z, X, Z)
                "north" -> floatArrayOf(16f - X, 16f - Y, 16f - x, 16f - y)
                "south" -> floatArrayOf(x, 16f - Y, X, 16f - y)
                "west" -> floatArrayOf(z, 16f - Y, Z, 16f - y)
                "east" -> floatArrayOf(16f - Z, 16f - Y, 16f - z, 16f - y)
                else -> continue
            }
            if (uv.indices.all { (uv[it] as Number).toFloat().toRawBits() == defaultUv[it].toRawBits() }) {
                face.remove("uv")
            }
        }
    }

    @Suppress("UNCHECKED_CAST")
    fun model(value: Any?, key: String = "", vanillaUvs: Boolean = true): Any? = when (value) {
        is MutableMap<*, *> -> (value as MutableMap<String, Any?>).apply {
            val useVanillaUvs = vanillaUvs && !(key.isEmpty() && containsKey("loader"))
            keys.toList().forEach { name -> this[name] = model(this[name], name, useVanillaUvs) }
            if (containsKey("from") && containsKey("to")) {
                remove("name") // Editor-only labels remain in the editable source models.
                if (get("shade") == true) remove("shade") // Vanilla's element default.
                if (useVanillaUvs && key == "elements") omitDefaultUvs(this)
            }
            if (key == "rotation" && get("rescale") == false) remove("rescale")
            if (containsKey("texture") && (get("rotation") as? Number)?.toDouble() == 0.0) remove("rotation")
        }
        is List<*> -> if (key in vectors && value.all { it is Number }) {
            value.map { modelFloat(it as Number) }
        } else value.map { model(it, key, vanillaUvs) }
        else -> value
    }
}

/** Share identical texture bindings in production models while keeping source models editable. */
object DistributionMaterials {
    private const val DIRECTORY = "block/shared_materials"
    private const val ID_PREFIX = "craftdistrict:$DIRECTORY/"
    private const val VANILLA_PARENT = "minecraft:block/block"
    private const val MIN_SAVING = 128
    private data class Candidate(val file: File, val text: String, val model: Map<String, Any?>)

    private fun compressedSize(text: String): Int {
        val deflater = Deflater(Deflater.BEST_COMPRESSION, true)
        try {
            deflater.setInput(text.toByteArray(Charsets.UTF_8))
            deflater.finish()
            val buffer = ByteArray(8192)
            var size = 0
            while (!deflater.finished()) size += deflater.deflate(buffer)
            return size
        } finally {
            deflater.end()
        }
    }

    @Suppress("UNCHECKED_CAST")
    fun share(models: File, originals: File): IntArray {
        val directory = models.resolve(DIRECTORY).canonicalFile
        require(directory.toPath().startsWith(models.canonicalFile.toPath()) && !originals.resolve(DIRECTORY).exists())
        // A previous incremental copy may still have production-only parents. Clear only
        // the generated files and reconstruct those children from their editable originals.
        directory.listFiles()?.forEach { file ->
            require(file.isFile && file.name.matches(Regex("[0-9a-f]{16}\\.json")))
            check(file.delete())
        }
        val writer = DistributionJson.writer
        val parser = JsonSlurper()
        val candidates = mutableListOf<Candidate>()
        models.walkTopDown().filter { it.isFile && it.extension == "json" }.forEach { file ->
            var text = file.readText(Charsets.UTF_8)
            var model = parser.parseText(text) as Map<String, Any?>
            if ((model["parent"] as? String)?.startsWith(ID_PREFIX) == true) {
                val original = originals.resolve(file.relativeTo(models).path)
                if (!original.isFile) {
                    check(file.delete())
                    return@forEach
                }
                text = writer.toJson(DistributionJson.model(parser.parse(original)))
                file.writeText(text, Charsets.UTF_8)
                model = parser.parseText(text) as Map<String, Any?>
            }
            if (model["parent"] == VANILLA_PARENT && !model.containsKey("loader")
                && (model["elements"] as? List<*>)?.isNotEmpty() == true
                && ((model["textures"] as? Map<*, *>)?.size ?: 0) >= 2) {
                candidates.add(Candidate(file, text, model))
            }
        }
        var parents = 0
        var children = 0
        var bindings = 0
        val groups = candidates.groupBy {
            writer.toJson((it.model.getValue("textures") as Map<String, Any?>).toSortedMap())
        }
        for ((signature, group) in groups) {
            if (group.size < 4) continue
            val digest = MessageDigest.getInstance("SHA-256").digest(signature.toByteArray(Charsets.UTF_8))
            val name = digest.take(8).joinToString("") { "%02x".format(it.toInt() and 255) }
            val id = ID_PREFIX + name
            val textureMap = parser.parseText(signature)
            val parent = writer.toJson(mapOf("parent" to VANILLA_PARENT, "textures" to textureMap))
            val rewritten = group.map { candidate ->
                val model = candidate.model.toMutableMap().apply {
                    this["parent"] = id
                    remove("textures")
                }
                writer.toJson(model)
            }
            // Estimate the final level-nine ZIP saving, including both directory headers.
            val path = "assets/craftdistrict/models/$DIRECTORY/$name.json"
            val addedEntry = compressedSize(parent) + 76 + 2 * path.toByteArray(Charsets.UTF_8).size + 64
            val saved = group.indices.sumOf { compressedSize(group[it].text) - compressedSize(rewritten[it]) } - addedEntry
            if (saved < MIN_SAVING) continue
            directory.mkdirs()
            val output = directory.resolve("$name.json")
            require(!output.exists())
            output.writeText(parent, Charsets.UTF_8)
            group.indices.forEach { group[it].file.writeText(rewritten[it], Charsets.UTF_8) }
            parents++
            children += group.size
            bindings += (group.size - 1) * (textureMap as Map<*, *>).size
        }
        return intArrayOf(parents, children, bindings)
    }
}


plugins {
    id("dev.architectury.loom")
    id("architectury-plugin")
}

// Compact distribution copies only; keep editable source assets formatted.
class CompactJsonReader(reader: Reader) : FilterReader(
    StringReader(DistributionJson.writer.toJson(JsonSlurper().parse(reader)))
)

// Element names are editor metadata ignored by Minecraft; retain them in source.
@Suppress("UNCHECKED_CAST")
class CompactModelJsonReader(reader: Reader) : FilterReader(StringReader(
    DistributionJson.writer.toJson(DistributionJson.model(JsonSlurper().parse(reader)))
))

// Vanilla 1.21 renamed the ItemStack recipe-result key from item to id.
@Suppress("UNCHECKED_CAST")
class ModernRecipeJsonReader(reader: Reader) : FilterReader(StringReader(
    JsonOutput.toJson((JsonSlurper().parse(reader) as MutableMap<String, Any?>).apply {
        (get("result") as? MutableMap<String, Any?>)?.let { result ->
            result.remove("item")?.let { result["id"] = it }
        }
    })
))

val minecraftVersion = stonecutter.current.version
val modId = project.property("modId") as String
val modVersion = project.property("modVersion") as String
val javaVersion = project.property("javaVersion") as String
val fabricLoaderVersion = project.property("fabricLoaderVersion") as String
val architecturyApiVersion = project.property("architecturyApiVersion") as String
val resourcePackFormat = project.property("resourcePackFormat") as String

version = "$modVersion+$minecraftVersion"
base {
    archivesName.set("$modId-common")
}

architectury.common(stonecutter.tree.branches.mapNotNull { branch ->
    if (stonecutter.current.project !in branch) null
    else branch.project.findProperty("loom.platform") as String?
})

loom {
    silentMojangMappingsLicense()
    mixin {
        useLegacyMixinAp.set(true)
        defaultRefmapName.set("craftdistrict.refmap.json")
    }
}

dependencies {
    minecraft("com.mojang:minecraft:$minecraftVersion")
    mappings(loom.officialMojangMappings())
    modImplementation("net.fabricmc:fabric-loader:$fabricLoaderVersion")
    modImplementation("dev.architectury:architectury:$architecturyApiVersion")
}

java {
    withSourcesJar()
    toolchain.languageVersion.set(JavaLanguageVersion.of(javaVersion.toInt()))
    sourceCompatibility = JavaVersion.toVersion(javaVersion.toInt())
    targetCompatibility = JavaVersion.toVersion(javaVersion.toInt())
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.release.set(javaVersion.toInt())
}

tasks.processResources {
    filteringCharset = "UTF-8"
    // Legacy authoring models have no item, blockstate or parent references.
    // Keep the editable source files, but omit them from production bundles.
    exclude(
        // The Bar Door now uses its frame blockstate and animates quads from the item model.
        "assets/craftdistrict/models/block/bar_door_closed_forward.json",
        "assets/craftdistrict/models/block/bar_door_closed_reverse.json",
        "assets/craftdistrict/models/block/bar_door_open_forward.json",
        "assets/craftdistrict/models/block/bar_door_open_reverse.json",
        "assets/craftdistrict/models/block/bar_door_swing_*.json",
        "assets/craftdistrict/models/block/game/entertainment/arcade_prize_shelf_left_join.json",
        "assets/craftdistrict/models/block/game/entertainment/arcade_prize_shelf_right_join.json",
        "assets/craftdistrict/models/block/game/entertainment/arcade_prize_shelf_top_left.json",
        "assets/craftdistrict/models/block/game/entertainment/arcade_prize_shelf_top_right.json",
        "assets/craftdistrict/models/block/hotel/corridor_directional_sign_configured.json",
        "assets/craftdistrict/models/block/hotel/dryer.json",
        "assets/craftdistrict/models/block/hotel/elevator_floor_indicator_configured.json",
        "assets/craftdistrict/models/block/hotel/pool_overflow_drain_6.json",
        "assets/craftdistrict/models/block/hotel/pool_overflow_drain_9.json",
        "assets/craftdistrict/models/block/hotel/pool_overflow_drain_10.json",
        "assets/craftdistrict/models/block/hotel/pool_overflow_drain_11.json",
        "assets/craftdistrict/models/block/hotel/pool_overflow_drain_12.json",
        "assets/craftdistrict/models/block/hotel/pool_overflow_drain_13.json",
        "assets/craftdistrict/models/block/hotel/pool_overflow_drain_14.json",
        "assets/craftdistrict/models/block/hotel/washing_machine.json",
        "assets/craftdistrict/models/block/police/police_evidence_storage_shelf_join_1_0.json",
        "assets/craftdistrict/models/block/police/police_evidence_storage_shelf_join_1_1.json",
        "assets/craftdistrict/models/block/police/police_evidence_storage_shelf_join_2_0.json",
        "assets/craftdistrict/models/block/police/police_evidence_storage_shelf_join_2_1.json",
        "assets/craftdistrict/models/block/police/police_evidence_storage_shelf_join_3_0.json",
        "assets/craftdistrict/models/block/police/police_evidence_storage_shelf_join_3_1.json",
        "assets/craftdistrict/models/block/police/police_evidence_storage_shelf_lower.json",
        "assets/craftdistrict/models/block/police/police_evidence_storage_shelf_reverse_1_0.json",
        "assets/craftdistrict/models/block/police/police_evidence_storage_shelf_reverse_1_1.json",
        "assets/craftdistrict/models/block/police/police_evidence_storage_shelf_reverse_2_0.json",
        "assets/craftdistrict/models/block/police/police_evidence_storage_shelf_reverse_2_1.json",
        "assets/craftdistrict/models/block/police/police_evidence_storage_shelf_reverse_3_0.json",
        "assets/craftdistrict/models/block/police/police_evidence_storage_shelf_reverse_3_1.json",
        "assets/craftdistrict/models/block/police/police_evidence_storage_shelf_upper.json"
    )
    // Carry the unmodified project license into every platform's common bundle.
    from(rootProject.file("LICENSE"))
    inputs.property("resource_pack_format", resourcePackFormat)
    inputs.property("mixin_java_version", "JAVA_$javaVersion")
    inputs.property("distribution_json_format", "minecraft-float32-utf8")
    inputs.property("shared_model_materials", 1)
    inputs.property("lighting_effect_resources", 3)
    filesMatching("pack.mcmeta") {
        expand("resource_pack_format" to resourcePackFormat)
    }
    filesMatching("craftdistrict.mixins.json") {
        expand("mixin_java_version" to "JAVA_$javaVersion")
    }
    filesMatching("assets/craftdistrict/models/item/test_tube_rack.json") {
        expand("composite_loader" to if (minecraftVersion == "1.21.1") "neoforge:composite" else "forge:composite")
    }
    filesMatching(listOf("assets/**/*.json", "data/**/*.json")) {
        if (path.startsWith("assets/craftdistrict/models/")) {
            filter(CompactModelJsonReader::class.java)
        } else if (minecraftVersion == "1.21.1" && path.startsWith("data/craftdistrict/recipes/")) {
            filter(ModernRecipeJsonReader::class.java)
        } else {
            filter(CompactJsonReader::class.java)
        }
    }
    doLast {
        // Remove only the previous build-generated animations; models now use synchronized vanilla LIT states.
        val assets = destinationDir.resolve("assets/craftdistrict").canonicalFile
        for (path in listOf("models/block/lighting_effects", "textures/block/lighting_effects")) {
            val generated = assets.resolve(path).canonicalFile
            require(generated.toPath().startsWith(assets.toPath())
                && !rootProject.file("src/main/resources/assets/craftdistrict/" + path).exists())
            if (generated.exists()) check(generated.deleteRecursively())
        }
        val shared = DistributionMaterials.share(assets.resolve("models"),
            rootProject.file("src/main/resources/assets/craftdistrict/models"))
        logger.lifecycle("Shared textures: ${shared[1]} models, ${shared[0]} parents, ${shared[2]} fewer texture bindings")
    }
    if (minecraftVersion == "1.21.1") {
        eachFile {
            if (path.startsWith("data/craftdistrict/loot_tables/")) {
                path = path.replace("data/craftdistrict/loot_tables/", "data/craftdistrict/loot_table/")
            }
            if (path.startsWith("data/craftdistrict/recipes/")) {
                path = path.replace("data/craftdistrict/recipes/", "data/craftdistrict/recipe/")
            }
            if (path.startsWith("data/craftdistrict/advancements/")) {
                path = path.replace("data/craftdistrict/advancements/", "data/craftdistrict/advancement/")
            }
            if (path.startsWith("data/minecraft/tags/blocks/")) {
                path = path.replace("data/minecraft/tags/blocks/", "data/minecraft/tags/block/")
            }
        }
    }
}
