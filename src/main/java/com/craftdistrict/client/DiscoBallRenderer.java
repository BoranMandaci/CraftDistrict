package com.craftdistrict.client;

import com.craftdistrict.block.DiscoBallBlock;
import com.craftdistrict.block.DiscoBallBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.architectury.platform.Platform;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;
//? if <1.21 {
/*import org.joml.Vector4f;
*///?}

/** The ceiling mount is baked normally. Every visible ball shares one mirror mesh. */
public final class DiscoBallRenderer implements BlockEntityRenderer<DiscoBallBlockEntity> {
    private static final ResourceLocation MIRRORS = ResourceLocation.tryParse("craftdistrict:block/game/disco_mirrors");
    private static final int LONGITUDES = 16, LATITUDES = 10;
    private final VertexWriter writer = new VertexWriter();
    private final boolean bakedNormals = !Platform.isFabric();
    private BakedModel modelCacheMarker;
    private MirrorQuad[] quads;

    public DiscoBallRenderer(BlockEntityRendererProvider.Context context) { }

    @Override public boolean shouldRender(DiscoBallBlockEntity ball, Vec3 camera) {
        var bounds = ball.getRenderBoundingBox();
        int distance = getViewDistance();
        return bounds.distanceToSqr(camera) < (double) distance * distance && DoorRenderSupport.inFrustum(bounds);
    }

    @Override public void render(DiscoBallBlockEntity ball, float partial, PoseStack pose,
                                 MultiBufferSource buffers, int light, int overlay) {
        var level = ball.getLevel();
        if (level == null) return;
        var client = Minecraft.getInstance();
        var marker = client.getModelManager().getMissingModel();
        if (quads == null || modelCacheMarker != marker) {
            var sprite = client.getTextureAtlas(InventoryMenu.BLOCK_ATLAS).apply(MIRRORS);
            quads = buildMesh(sprite, bakedNormals);
            modelCacheMarker = marker;
        }
        long tick = level.getGameTime();
        var rotation = ball.renderRotation(tick, partial);
        pose.pushPose();
        pose.rotateAround(rotation, .5F, DiscoBallBlock.BALL_CENTER_Y, .5F);
        emitMesh(quads, writer, pose.last(), buffers.getBuffer(Sheets.solidBlockSheet()), light, overlay, bakedNormals);
        pose.popPose();
    }

    private record Vertex(float x, float y, float z, float u, float v) { }
    private record MirrorQuad(Vertex a, Vertex b, Vertex c, Vertex d, float nx, float ny, float nz) { }

    private static MirrorQuad[] buildMesh(TextureAtlasSprite sprite, boolean bakedNormals) {
        Vertex[][] grid = new Vertex[LATITUDES + 1][LONGITUDES + 1];
        for (int row = 0; row <= LATITUDES; row++) {
            double theta = Math.PI * row / LATITUDES;
            double radial = row == 0 || row == LATITUDES ? 0 : DiscoBallBlock.BALL_RADIUS * Math.sin(theta);
            float y = DiscoBallBlock.BALL_CENTER_Y + DiscoBallBlock.BALL_RADIUS * (float) Math.cos(theta);
            float v = Mth.lerp(row / (float) LATITUDES, sprite.getV0(), sprite.getV1());
            for (int col = 0; col <= LONGITUDES; col++) {
                double phi = 2 * Math.PI * (col % LONGITUDES) / LONGITUDES;
                float u = Mth.lerp(col / (float) LONGITUDES, sprite.getU0(), sprite.getU1());
                grid[row][col] = new Vertex(.5F + (float) (radial * Math.cos(phi)), y, .5F + (float) (radial * Math.sin(phi)), u, v);
            }
        }
        var result = new MirrorQuad[LONGITUDES * LATITUDES];
        int[] facingVertices = bakedNormals ? null : new int[4 * FaceBakery.VERTEX_INT_SIZE];
        for (int row = 0; row < LATITUDES; row++) {
            for (int col = 0; col < LONGITUDES; col++) {
                Vertex a = grid[row][col], b = grid[row][col + 1], c = grid[row + 1][col + 1], d = grid[row + 1][col];
                // Keep three distinct leading vertices where each top quad closes at the pole.
                result[row * LONGITUDES + col] = row == 0 ? quad(b, c, d, a, facingVertices)
                        : quad(a, b, c, d, facingVertices);
            }
        }
        return result;
    }

    private static MirrorQuad quad(Vertex a, Vertex b, Vertex c, Vertex d, int[] facingVertices) {
        // Fabric's vanilla bulk path uses the face direction. Forge and NeoForge consume the packed normals.
        if (facingVertices != null) {
            writePosition(facingVertices, 0, a);
            writePosition(facingVertices, 1, b);
            writePosition(facingVertices, 2, c);
            writePosition(facingVertices, 3, d);
            var face = FaceBakery.calculateFacing(facingVertices);
            return new MirrorQuad(a, b, c, d, face.getStepX(), face.getStepY(), face.getStepZ());
        }
        float abX = b.x - a.x, abY = b.y - a.y, abZ = b.z - a.z;
        float acX = c.x - a.x, acY = c.y - a.y, acZ = c.z - a.z;
        float x = abY * acZ - abZ * acY, y = abZ * acX - abX * acZ, z = abX * acY - abY * acX;
        float scale = 127 / (float) Math.sqrt(x * x + y * y + z * z);
        return new MirrorQuad(a, b, c, d, (byte) Math.round(x * scale) / 127F,
                (byte) Math.round(y * scale) / 127F, (byte) Math.round(z * scale) / 127F);
    }

    private static void writePosition(int[] target, int index, Vertex vertex) {
        int offset = index * FaceBakery.VERTEX_INT_SIZE;
        target[offset] = Float.floatToRawIntBits(vertex.x);
        target[offset + 1] = Float.floatToRawIntBits(vertex.y);
        target[offset + 2] = Float.floatToRawIntBits(vertex.z);
    }

    private static void emitMesh(MirrorQuad[] quads, VertexWriter writer, PoseStack.Pose pose, VertexConsumer buffer,
                                 int light, int overlay, boolean bakedNormals) {
        for (MirrorQuad quad : quads) {
            writer.setNormal(pose, quad.nx, quad.ny, quad.nz, bakedNormals);
            writer.writeMirror(pose, buffer, quad.a, light, overlay);
            writer.writeMirror(pose, buffer, quad.b, light, overlay);
            writer.writeMirror(pose, buffer, quad.c, light, overlay);
            writer.writeMirror(pose, buffer, quad.d, light, overlay);
        }
    }

    /** Reuses transform inputs instead of decoding a baked vertex through a scratch buffer on every draw. */
    static final class VertexWriter {
        private final Vector3f normal = new Vector3f();
        //? if >=1.21 {
        private final Vector3f position = new Vector3f();
        //?} else {
        /*private final Vector4f position = new Vector4f();
        *///?}

        void setNormal(PoseStack.Pose pose, float nx, float ny, float nz, boolean bakedNormal) {
            //? if >=1.21 {
            if (!bakedNormal) {
                pose.transformNormal(nx, ny, nz, normal);
                return;
            }
            //?}
            normal.set(nx, ny, nz).mul(pose.normal());
        }

        private void writeMirror(PoseStack.Pose pose, VertexConsumer buffer, Vertex vertex, int light, int overlay) {
            //? if >=1.21 {
            write(pose, buffer, vertex.x, vertex.y, vertex.z, -1, vertex.u, vertex.v, overlay, light);
            //?} else {
            /*pose.pose().transform(position.set(vertex.x, vertex.y, vertex.z, 1));
            buffer.vertex(position.x, position.y, position.z, 1, 1, 1, 1, vertex.u, vertex.v,
                    overlay, light, normal.x, normal.y, normal.z);
            *///?}
        }

        void write(PoseStack.Pose pose, VertexConsumer buffer, float x, float y, float z,
                   int color, float u, float v, int overlay, int light) {
            //? if >=1.21 {
            pose.pose().transformPosition(x, y, z, position);
            buffer.addVertex(position.x, position.y, position.z, color, u, v, overlay, light, normal.x, normal.y, normal.z);
            //?} else {
            /*pose.pose().transform(position.set(x, y, z, 1));
            buffer.vertex(position.x, position.y, position.z).color(color).uv(u, v).overlayCoords(overlay)
                    .uv2(light).normal(normal.x, normal.y, normal.z).endVertex();
            *///?}
        }
    }
}
