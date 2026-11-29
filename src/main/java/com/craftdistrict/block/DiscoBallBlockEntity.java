package com.craftdistrict.block;

import com.craftdistrict.registry.CraftDistrictGame;
import net.minecraft.core.BlockPos;
//? if >=1.21 {
import net.minecraft.core.HolderLookup;
//?}
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.TickTask;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.AABB;
import org.joml.Quaternionf;

import java.util.function.Consumer;

/** Configuration and a time anchor are saved together. Nothing ticks on the server. */
public final class DiscoBallBlockEntity extends BlockEntity {
    public enum Speed {
        STATIC(0), SLOW(360F / 400), NORMAL(360F / 200), FAST(360F / 100);

        private final float degreesPerTick;
        Speed(float degreesPerTick) { this.degreesPerTick = degreesPerTick; }
    }

    public enum Effect { NONE, WHITE, MULTICOLOR }

    public record Settings(boolean powered, Speed speed, Effect effect) {
        private static final Speed[] SPEEDS = Speed.values();
        private static final Effect[] EFFECTS = Effect.values();
        public static final Settings DEFAULT = new Settings(true, Speed.SLOW, Effect.NONE);

        public int buttonId() { return (effect.ordinal() * SPEEDS.length + speed.ordinal()) * 2 + (powered ? 1 : 0); }

        public static Settings fromButton(int id) {
            if (id < 0 || id >= 2 * SPEEDS.length * EFFECTS.length) return null;
            return new Settings((id & 1) != 0, SPEEDS[id / 2 % SPEEDS.length], EFFECTS[id / (2 * SPEEDS.length)]);
        }

        private float targetSpeed() { return powered ? speed.degreesPerTick : 0; }
        public boolean projectsLight() { return powered && effect != Effect.NONE; }
    }

    private static final int RAMP_TICKS = 14;
    private static final int RECONCILE_TICKS = 8;
    private static Consumer<DiscoBallBlockEntity> projectionChanged = ball -> { };
    private Settings settings = Settings.DEFAULT;
    private Motion motion;
    private AABB bounds;
    private Quaternionf visualRotation;
    private float lastAngle = Float.NaN;
    private long lastRenderTick = Long.MIN_VALUE, correctionStart;
    private float lastRenderPartial, correctionPartial, correction;
    private boolean lightSyncQueued;

    private record Motion(long start, float angle, float initialSpeed, float targetSpeed, float stoppedAngle) {
        Motion(long start, float angle, float initialSpeed, float targetSpeed) {
            this(start, angle, initialSpeed, targetSpeed, targetSpeed == 0 && initialSpeed != 0
                    ? cycle(angle + RAMP_TICKS * initialSpeed * .5) : angle);
        }

        float speedAt(long tick) {
            if (initialSpeed == targetSpeed) return targetSpeed;
            return Mth.lerp(smooth((tick - start) / (float) RAMP_TICKS), initialSpeed, targetSpeed);
        }

        float angleAt(long tick, float partial) {
            if (initialSpeed == 0 && targetSpeed == 0) return angle;
            double elapsed = (double) (tick - start) + partial;
            if (elapsed <= 0 || initialSpeed == targetSpeed) return cycle(angle + elapsed * initialSpeed);
            if (elapsed >= RAMP_TICKS) {
                if (targetSpeed == 0) return stoppedAngle;
                double end = angle + RAMP_TICKS * (initialSpeed + targetSpeed) * .5;
                return cycle(end + (elapsed - RAMP_TICKS) * targetSpeed);
            }
            double t = elapsed / RAMP_TICKS;
            return cycle(angle + elapsed * (initialSpeed + (targetSpeed - initialSpeed) * t * t * (1 - .5 * t)));
        }
    }

    public DiscoBallBlockEntity(BlockPos pos, BlockState state) {
        super(CraftDistrictGame.DISCO_BALL.get(), pos, state);
        motion = defaultMotion();
    }

    public Settings settings() { return settings; }

    private Motion defaultMotion() {
        float speed = Settings.DEFAULT.targetSpeed();
        return new Motion(0, Math.floorMod(worldPosition.hashCode(), 360), speed, speed);
    }

    private static float smooth(float x) {
        float t = Mth.clamp(x, 0, 1);
        return t * t * (3 - 2 * t);
    }

    private static float cycle(double degrees) {
        double phase = degrees % 360;
        return (float) (phase < 0 ? phase + 360 : phase);
    }

    public boolean configure(ServerLevel server, Settings next) {
        if (settings.equals(next)) return false;
        boolean powerChanged = settings.powered() != next.powered();
        long tick = server.getGameTime();
        float targetSpeed = next.targetSpeed();
        if (powerChanged || motion.targetSpeed() != targetSpeed) {
            float phase = motion.angleAt(tick, 0);
            float startSpeed = next.powered() ? motion.speedAt(tick) : 0;
            motion = new Motion(tick, phase, startSpeed, targetSpeed);
        }
        settings = next;
        setChanged();
        // Vanilla's block update also sends this entity's update packet to chunk watchers.
        if (powerChanged && updateLight(server, getBlockState())) return true;
        var watchers = server.getChunkSource().chunkMap.getPlayers(new ChunkPos(worldPosition), false);
        if (!watchers.isEmpty()) {
            var packet = getUpdatePacket();
            for (var player : watchers) player.connection.send(packet);
        }
        return true;
    }

    private boolean updateLight(ServerLevel server, BlockState state) {
        return state.getBlock() instanceof DiscoBallBlock && state.getValue(DiscoBallBlock.LIT) != settings.powered()
                && server.setBlock(worldPosition, state.setValue(DiscoBallBlock.LIT, settings.powered()),
                        Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE);
    }

    private void reconcileSavedLight() {
        if (!(level instanceof ServerLevel server) || isRemoved() || lightSyncQueued
                || getBlockState().getValue(DiscoBallBlock.LIT) == settings.powered()) return;
        lightSyncQueued = true;
        // Defer until the chunk has installed the entity. Only mismatched saved states need this.
        var minecraft = server.getServer();
        minecraft.tell(new TickTask(minecraft.getTickCount(), () -> {
            lightSyncQueued = false;
            if (isRemoved() || level != server) return;
            var chunk = server.getChunkSource().getChunkNow(worldPosition.getX() >> 4, worldPosition.getZ() >> 4);
            if (chunk != null && chunk.getBlockEntity(worldPosition, LevelChunk.EntityCreationType.CHECK) == this) {
                updateLight(server, chunk.getBlockState(worldPosition));
            }
        }));
    }

    private float visualAngle(long tick, float partial) {
        float angle = motion.angleAt(tick, partial);
        if (correction == 0) return angle;
        if (tick - correctionStart > RECONCILE_TICKS) {
            correction = 0;
            return angle;
        }
        float progress = ((tick - correctionStart) + partial - correctionPartial) / RECONCILE_TICKS;
        return angle + correction * (1 - smooth(progress));
    }

    public Quaternionf renderRotation(long tick, float partial) {
        float angle = visualAngle(tick, partial);
        lastRenderTick = tick;
        lastRenderPartial = partial;
        if (visualRotation == null) visualRotation = new Quaternionf();
        if (lastAngle != angle) {
            visualRotation.rotationY(angle * Mth.DEG_TO_RAD);
            lastAngle = angle;
        }
        return visualRotation;
    }

    public float projectionAngle(long tick) { return visualAngle(tick, 0); }

    public static void receiveProjectionChanges(Consumer<DiscoBallBlockEntity> listener) { projectionChanged = listener; }

    @Override public void clearRemoved() {
        super.clearRemoved();
        if (level != null && level.isClientSide) {
            if (settings.projectsLight()) projectionChanged.accept(this);
        } else {
            reconcileSavedLight();
        }
    }

    @Override public void setRemoved() {
        super.setRemoved();
        if (level != null && level.isClientSide && settings.projectsLight()) projectionChanged.accept(this);
    }

    private void writeMotion(CompoundTag tag) {
        tag.putByte("Settings", (byte) settings.buttonId());
        tag.putLong("MotionStart", motion.start());
        tag.putFloat("MotionAngle", motion.angle());
        tag.putFloat("InitialSpeed", motion.initialSpeed());
    }

    private void readMotion(CompoundTag tag) {
        Settings next = tag.contains("Settings") ? Settings.fromButton(tag.getByte("Settings")) : null;
        if (next == null) next = Settings.DEFAULT;
        Settings previousSettings = settings;
        float angle = tag.getFloat("MotionAngle"), speed = tag.getFloat("InitialSpeed");
        Motion update = tag.contains("MotionStart") && Float.isFinite(angle) && Float.isFinite(speed)
                ? new Motion(tag.getLong("MotionStart"), cycle(angle),
                        next.powered() ? Mth.clamp(speed, 0, Speed.FAST.degreesPerTick) : 0, next.targetSpeed())
                : new Motion(0, defaultMotion().angle(), next.targetSpeed(), next.targetSpeed());
        if (level != null && level.isClientSide) {
            long now = level.getGameTime();
            if (!motion.equals(update)) {
                if (lastRenderTick != Long.MIN_VALUE && now >= lastRenderTick && now - lastRenderTick <= 2) {
                    float partial = lastRenderTick == now ? lastRenderPartial : 0;
                    float previous = visualAngle(now, partial);
                    correction = Mth.wrapDegrees(previous - update.angleAt(now, partial));
                    correctionStart = now;
                    correctionPartial = partial;
                } else {
                    correction = 0;
                }
            }
        }
        motion = update;
        settings = next;
        if (level != null && level.isClientSide) {
            if (previousSettings.projectsLight() != next.projectsLight()
                    || next.projectsLight() && previousSettings.effect() != next.effect()) projectionChanged.accept(this);
        } else {
            reconcileSavedLight();
        }
    }

    //? if >=1.21 {
    @Override protected void saveAdditional(CompoundTag tag, HolderLookup.Provider lookup) {
        super.saveAdditional(tag, lookup);
        writeMotion(tag);
    }
    @Override protected void loadAdditional(CompoundTag tag, HolderLookup.Provider lookup) {
        super.loadAdditional(tag, lookup);
        readMotion(tag);
    }
    //?} else {
    /*@Override protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        writeMotion(tag);
    }
    @Override public void load(CompoundTag tag) {
        super.load(tag);
        readMotion(tag);
    }
    *///?}

    @Override public CompoundTag getUpdateTag(
            //? if >=1.21 {
            HolderLookup.Provider lookup
            //?}
    ) {
        var tag = new CompoundTag();
        writeMotion(tag);
        return tag;
    }

    @Override public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    public AABB getRenderBoundingBox() {
        if (bounds == null) {
            double x = worldPosition.getX() + .5, y = worldPosition.getY() + DiscoBallBlock.BALL_CENTER_Y, z = worldPosition.getZ() + .5;
            double radius = DiscoBallBlock.BALL_RADIUS;
            bounds = new AABB(x - radius, y - radius, z - radius, x + radius, y + radius, z + radius);
        }
        return bounds;
    }
}
