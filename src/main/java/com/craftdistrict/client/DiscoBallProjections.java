package com.craftdistrict.client;

import com.craftdistrict.block.DiscoBallBlock;
import com.craftdistrict.block.DiscoBallBlockEntity;
//? if >=1.21 {
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
//?} else {
/*import com.mojang.blaze3d.vertex.BufferBuilder;
*///?}
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.ParticleStatus;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;

/** Samples projection directions at game-tick intervals and draws cached spots in a single batch. */
public final class DiscoBallProjections {
    private static final double REACH = 8;
    private static final int VIEW_DISTANCE = 24;
    private static final int INTERVAL = 4;
    private static final int CACHE_AGE = 2 * INTERVAL;
    private static final double FADE_END = VIEW_DISTANCE + REACH;
    private static final double FADE_START = FADE_END - 9;
    private static final int MAX_SOURCES = 6;
    private static final int RAYS_PER_TICK = 12;
    private static final int REDUCED_RAYS = 4;
    private static final int BUFFER_SIZE = 8192;
    private static final Ray[] RAYS = {
            Ray.at(0, -24, 0xff4840), Ray.at(90, 16, 0x4c9cff),
            Ray.at(180, -42, 0x49ed9a), Ray.at(270, 30, 0xffcf55),
            Ray.at(45, 3, 0x55dfff), Ray.at(135, -12, 0xd87aff),
            Ray.at(225, -53, 0xff9550), Ray.at(315, -6, 0x97ee5c)
    };
    private static final ArrayList<Source> active = new ArrayList<>();
    private static final Source[] nearby = new Source[MAX_SOURCES];
    private static WeakReference<ClientLevel> currentLevel = new WeakReference<>(null);
    private static long budgetTick = Long.MIN_VALUE;
    private static int nearbyCount, remainingRays;
    private static boolean selectionDirty;

    private DiscoBallProjections() { }

    static void levelChanged(ClientLevel level) {
        if (level != null && currentLevel.get() == level) return;
        currentLevel = new WeakReference<>(level);
        active.clear();
        active.trimToSize();
        Arrays.fill(nearby, null);
        nearbyCount = 0;
        budgetTick = Long.MIN_VALUE;
        selectionDirty = true;
    }

    static void refresh(DiscoBallBlockEntity ball) {
        if (!(ball.getLevel() instanceof ClientLevel level) || level != Minecraft.getInstance().level) return;
        levelChanged(level);
        boolean projects = !ball.isRemoved() && ball.settings().projectsLight();
        for (int i = 0; i < active.size(); i++) {
            Source source = active.get(i);
            if (!source.pos.equals(ball.getBlockPos())) continue;
            if (!projects) {
                if (source.ball.get() != ball) return;
                source.releaseSpots();
                active.remove(i);
                if (active.isEmpty()) {
                    Arrays.fill(nearby, null);
                    nearbyCount = 0;
                }
            } else if (source.ball.get() == ball) {
                source.effect = ball.settings().effect();
            } else {
                source.releaseSpots();
                active.set(i, new Source(ball));
            }
            selectionDirty = true;
            return;
        }
        if (projects) {
            active.add(new Source(ball));
            selectionDirty = true;
        }
    }

    public static void render(PoseStack pose, Camera camera, Frustum frustum, float partial) {
        Minecraft client = Minecraft.getInstance();
        ClientLevel level = client.level;
        if (level == null || level != currentLevel.get() || pose == null || frustum == null || active.isEmpty()) return;
        ParticleStatus quality = client.options.particles().get();
        if (quality == ParticleStatus.MINIMAL) return;
        Vec3 eye = camera.getPosition();
        long tick = level.getGameTime();
        if (budgetTick != tick || selectionDirty) {
            if (budgetTick != tick) {
                budgetTick = tick;
                remainingRays = RAYS_PER_TICK;
            }
            select(eye, frustum, quality, Math.min(VIEW_DISTANCE, 16 * client.options.getEffectiveRenderDistance()), tick);
            sample(level, camera.getEntity(), tick);
            selectionDirty = false;
        }

        VertexConsumer vertices = null;
        var surfacePose = pose.last();
        for (int i = 0; i < nearbyCount; i++) {
            Source source = nearby[i];
            for (int index = 0; index < source.sampledDensity; index++) {
                Spot spot = source.spots[index];
                if (spot.hit == null || tick - spot.tick > CACHE_AGE || !spot.hit.faces(eye) || !frustum.isVisible(spot.bounds)
                        || !spot.hit.stillPresent(level)) continue;
                int color = source.effect == DiscoBallBlockEntity.Effect.WHITE ? 0xf1f6ff : RAYS[index].color;
                vertices = spot.draw(level, eye, surfacePose, vertices, tick, partial, color);
            }
        }
        if (vertices != null) SpotBatch.BUFFER.endBatch(SpotBatch.LAYER);
    }

    // The world pass owns this small buffer and never flushes another renderer's pending geometry.
    private static final class SpotBatch extends RenderStateShard {
        private SpotBatch() { super("craftdistrict_disco_spot", () -> { }, () -> { }); }

        // The vanilla eyes shader adds color without writing depth. Additive spots don't need sorting.
        private static final RenderType LAYER = RenderType.create("craftdistrict_disco_spot",
                DefaultVertexFormat.NEW_ENTITY, VertexFormat.Mode.QUADS, BUFFER_SIZE, false, false,
                RenderType.CompositeState.builder()
                        .setShaderState(RENDERTYPE_EYES_SHADER)
                        .setTextureState(new TextureStateShard(
                                ResourceLocation.tryParse("craftdistrict:textures/effect/disco_spot.png"), true, false))
                        .setTransparencyState(ADDITIVE_TRANSPARENCY)
                        .setDepthTestState(LEQUAL_DEPTH_TEST)
                        .setWriteMaskState(COLOR_WRITE)
                        .createCompositeState(false));
        private static final MultiBufferSource.BufferSource BUFFER = MultiBufferSource.immediate(
                //? if >=1.21 {
                new ByteBufferBuilder(BUFFER_SIZE)
                //?} else {
                /*new BufferBuilder(BUFFER_SIZE)
                *///?}
        );
        private static final DiscoBallRenderer.VertexWriter WRITER = new DiscoBallRenderer.VertexWriter();
    }

    private static void select(Vec3 eye, Frustum frustum, ParticleStatus quality, int viewDistance, long tick) {
        Arrays.fill(nearby, null);
        nearbyCount = 0;
        int viewDistanceSquared = viewDistance * viewDistance;
        for (int i = 0; i < active.size(); i++) {
            Source source = active.get(i);
            if (source.ball.get() == null) {
                active.remove(i--);
                continue;
            }
            if (source.spots != null && tick > source.nextSample - INTERVAL + CACHE_AGE) source.releaseSpots();
            source.distanceSquared = eye.distanceToSqr(source.center);
            if (source.distanceSquared > viewDistanceSquared || !frustum.isVisible(source.bounds)) continue;
            int rank = nearbyCount;
            while (rank > 0 && nearby[rank - 1].distanceSquared > source.distanceSquared) rank--;
            if (rank == MAX_SOURCES) continue;
            if (nearbyCount < MAX_SOURCES) nearbyCount++;
            for (int j = nearbyCount - 1; j > rank; j--) nearby[j] = nearby[j - 1];
            nearby[rank] = source;
        }
        for (int i = 0; i < nearbyCount; i++) {
            Source source = nearby[i];
            int density = quality == ParticleStatus.DECREASED || nearbyCount > 3 || source.distanceSquared > 18 * 18
                    ? REDUCED_RAYS : RAYS.length;
            if (density < source.sampledDensity) {
                for (int j = density; j < source.sampledDensity; j++) source.spots[j].clear();
                source.sampledDensity = density;
            }
            source.density = density;
        }
    }

    private static void sample(ClientLevel level, Entity viewer, long tick) {
        if (nearbyCount == 0 || viewer == null) return;
        int start = Math.floorMod(tick, nearbyCount);
        for (int i = 0; i < nearbyCount; i++) {
            Source source = nearby[(start + i) % nearbyCount];
            if (source.density > remainingRays || tick < source.nextSample) continue;
            DiscoBallBlockEntity ball = source.ball.get();
            if (ball == null || !level.hasChunk(source.pos.getX() >> 4, source.pos.getZ() >> 4)) continue;
            source.nextSample = tick + INTERVAL;
            remainingRays -= source.density;
            double rotation = -ball.projectionAngle(tick) * Mth.DEG_TO_RAD;
            var trace = new ProjectionRay(level, source.center, viewer, source.pos);
            if (source.spots == null) source.spots = new Spot[RAYS.length];
            for (int index = 0; index < source.density; index++) {
                Spot spot = source.spots[index];
                if (spot == null) source.spots[index] = spot = new Spot();
                var hit = trace.castTo(spot.endAt(source.center, rotation, RAYS[index]));
                ProjectionSurface surface = hit.getType() == HitResult.Type.BLOCK
                        ? ProjectionSurface.find(level, hit) : null;
                spot.sample(surface, level, tick, source.center);
            }
            source.sampledDensity = source.density;
        }
    }

    private record Ray(double yaw, double horizontal, double vertical, int color) {
        static Ray at(int heading, int elevation, int color) {
            double pitch = Math.toRadians(elevation);
            return new Ray(Math.toRadians(heading), REACH * Math.cos(pitch), REACH * Math.sin(pitch), color);
        }
    }

    private static final class ProjectionRay extends ClipContext {
        private final ClientLevel world;
        private final BlockPos origin;
        private Vec3 end;
        private int chunkX, chunkZ;
        private boolean loaded;

        ProjectionRay(ClientLevel world, Vec3 from, Entity viewer, BlockPos origin) {
            super(from, from, Block.COLLIDER, Fluid.NONE, viewer);
            this.world = world;
            this.origin = origin;
        }

        BlockHitResult castTo(Vec3 end) {
            this.end = end;
            chunkX = origin.getX() >> 4;
            chunkZ = origin.getZ() >> 4;
            loaded = true;
            return world.clip(this);
        }

        @Override public Vec3 getTo() { return end; }

        @Override public VoxelShape getBlockShape(BlockState state, BlockGetter level, BlockPos pos) {
            if (pos.equals(origin)) return Shapes.empty();
            int x = pos.getX() >> 4, z = pos.getZ() >> 4;
            if (x != chunkX || z != chunkZ) {
                chunkX = x;
                chunkZ = z;
                loaded = world.hasChunk(x, z);
            }
            return loaded ? state.getCollisionShape(level, pos) : Shapes.block();
        }
    }

    private static final class Source {
        final WeakReference<DiscoBallBlockEntity> ball;
        final BlockPos pos;
        final Vec3 center;
        final AABB bounds;
        Spot[] spots;
        long nextSample = Long.MIN_VALUE;
        double distanceSquared;
        int density, sampledDensity;
        DiscoBallBlockEntity.Effect effect;

        Source(DiscoBallBlockEntity ball) {
            this.ball = new WeakReference<>(ball);
            pos = ball.getBlockPos();
            center = new Vec3(pos.getX() + .5, pos.getY() + DiscoBallBlock.BALL_CENTER_Y, pos.getZ() + .5);
            // Use the volume of possible reflections, even when the sphere itself is out of view.
            double extent = REACH + .3;
            bounds = new AABB(center.x - extent, center.y - extent, center.z - extent,
                    center.x + extent, center.y + extent, center.z + extent);
            effect = ball.settings().effect();
        }

        void releaseSpots() {
            spots = null;
            sampledDensity = 0;
        }
    }

    private static final class Spot {
        private ProjectionSurface previous, hit;
        private ProjectionSurface.Window span;
        private AABB bounds;
        private Vec3 rayEnd;
        private double lastRotation = Double.NaN;
        private long tick;
        private double radius;
        private float intensity;
        private boolean arriving;

        Vec3 endAt(Vec3 origin, double rotation, Ray ray) {
            if (rotation != lastRotation) {
                double yaw = rotation + ray.yaw;
                rayEnd = origin.add(Math.cos(yaw) * ray.horizontal, ray.vertical, Math.sin(yaw) * ray.horizontal);
                lastRotation = rotation;
            }
            return rayEnd;
        }

        void clear() {
            hit = null;
            previous = null;
            span = null;
            bounds = null;
        }

        void sample(ProjectionSurface surface, ClientLevel level, long now, Vec3 origin) {
            if (surface == null) {
                clear();
                return;
            }
            span = hit != null && now - tick <= CACHE_AGE && hit.stillPresent(level) ? hit.pathTo(surface) : null;
            previous = span == null ? null : hit;
            hit = surface;
            tick = now;
            double distance = Math.sqrt(surface.distanceSquared(origin));
            radius = .13 + .016 * distance;
            intensity = (float) (.78 - .048 * distance);
            arriving = previous == null;
            bounds = hit.bounds(previous, radius);
        }

        VertexConsumer draw(ClientLevel level, Vec3 eye, PoseStack.Pose pose, VertexConsumer vertices, long now, float partial, int color) {
            float blend = Mth.clamp(((now - tick) + partial) / INTERVAL, 0, 1);
            boolean connected = previous != null && blend < 1
                    && ((previous.pos().equals(hit.pos()) && previous.state() == hit.state()) || previous.stillPresent(level));
            var window = connected ? span : hit.window();
            double u = connected ? Mth.lerp(blend, previous.u(), hit.u()) : hit.u();
            double v = connected ? Mth.lerp(blend, previous.v(), hit.v()) : hit.v();
            double viewerDistanceSquared = hit.distanceSquared(eye);
            float fade = viewerDistanceSquared <= FADE_START * FADE_START ? intensity
                    : intensity * Mth.clamp((float) (FADE_END - Math.sqrt(viewerDistanceSquared)) / 9, 0, 1);
            if (arriving) fade *= blend;
            double left = Math.max(u - radius, window.minU()), right = Math.min(u + radius, window.maxU());
            double bottom = Math.max(v - radius, window.minV()), top = Math.min(v + radius, window.maxV());
            if (left >= right || bottom >= top || fade <= .005F) return vertices;
            int tinted = 0xff000000 | (int) ((color >> 16 & 255) * fade) << 16
                    | (int) ((color >> 8 & 255) * fade) << 8 | (int) ((color & 255) * fade);
            if (hit.reverseWinding()) {
                double rightEdge = right;
                right = left;
                left = rightEdge;
            }
            if (vertices == null) vertices = SpotBatch.BUFFER.getBuffer(SpotBatch.LAYER);
            var face = hit.face();
            SpotBatch.WRITER.setNormal(pose, face.getStepX(), face.getStepY(), face.getStepZ(), false);
            vertex(vertices, pose, eye, hit, left, bottom, u, v, radius, tinted);
            vertex(vertices, pose, eye, hit, right, bottom, u, v, radius, tinted);
            vertex(vertices, pose, eye, hit, right, top, u, v, radius, tinted);
            vertex(vertices, pose, eye, hit, left, top, u, v, radius, tinted);
            return vertices;
        }
    }

    private static void vertex(VertexConsumer buffer, PoseStack.Pose pose, Vec3 eye, ProjectionSurface surface,
                               double u, double v, double centerU, double centerV, double radius, int color) {
        Direction face = surface.face();
        double plane = surface.plane() + .002 * face.getAxisDirection().getStep();
        float x = (float) (surface.x(plane, u) - eye.x);
        float y = (float) (surface.y(plane, v) - eye.y);
        float z = (float) (surface.z(plane, u, v) - eye.z);
        float s = (float) (.5 + (u - centerU) / (2 * radius));
        float t = (float) (.5 + (v - centerV) / (2 * radius));
        SpotBatch.WRITER.write(pose, buffer, x, y, z, color, s, t, OverlayTexture.NO_OVERLAY, LightTexture.FULL_BRIGHT);
    }
}
