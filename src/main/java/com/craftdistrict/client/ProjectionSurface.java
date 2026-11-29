package com.craftdistrict.client;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

record ProjectionSurface(BlockPos pos, BlockState state, Direction face, double plane, double u, double v, Window window) {
    private static final double EPSILON = 1e-5;
    private static final AABB UNIT_BOX = new AABB(0, 0, 0, 1, 1, 1);

    static ProjectionSurface find(BlockGetter level, BlockHitResult hit) {
        if (hit.isInside()) return null;
        BlockPos pos = hit.getBlockPos();
        BlockState state = level.getBlockState(pos);
        if (!state.canOcclude()) return null;
        var shape = state.getOcclusionShape(level, pos);
        if (Block.isShapeFullBlock(shape)) return onFace(hit, state, UNIT_BOX);
        for (AABB box : shape.toAabbs()) {
            ProjectionSurface surface = onFace(hit, state, box);
            if (surface != null) return surface;
        }
        return null;
    }

    private static ProjectionSurface onFace(BlockHitResult hit, BlockState state, AABB box) {
        BlockPos pos = hit.getBlockPos();
        Direction face = hit.getDirection();
        Direction.Axis axis = face.getAxis();
        Direction.Axis alongU = axis == Direction.Axis.X ? Direction.Axis.Z : Direction.Axis.X;
        Direction.Axis alongV = axis == Direction.Axis.Y ? Direction.Axis.Z : Direction.Axis.Y;
        double plane = axis.choose(pos.getX(), pos.getY(), pos.getZ())
                + (face.getAxisDirection().getStep() > 0 ? box.max(axis) : box.min(axis));
        Vec3 point = hit.getLocation();
        if (!near(plane, axis.choose(point.x, point.y, point.z))) return null;
        double u = alongU.choose(point.x, point.y, point.z), v = alongV.choose(point.x, point.y, point.z);
        double offsetU = alongU.choose(pos.getX(), pos.getY(), pos.getZ());
        double offsetV = alongV.choose(pos.getX(), pos.getY(), pos.getZ());
        double minU = offsetU + box.min(alongU), maxU = offsetU + box.max(alongU);
        double minV = offsetV + box.min(alongV), maxV = offsetV + box.max(alongV);
        if (u < minU - EPSILON || u > maxU + EPSILON || v < minV - EPSILON || v > maxV + EPSILON) return null;
        return new ProjectionSurface(pos.immutable(), state, face, plane, u, v, new Window(minU, minV, maxU, maxV));
    }

    boolean stillPresent(BlockGetter level) { return level.getBlockState(pos) == state; }

    boolean faces(Vec3 camera) {
        return (face.getAxis().choose(camera.x, camera.y, camera.z) - plane)
                * face.getAxisDirection().getStep() > 0;
    }

    Window pathTo(ProjectionSurface next) {
        double du = next.u - u, dv = next.v - v;
        if (face != next.face || !near(plane, next.plane) || du * du + dv * dv > 1) return null;
        return window.join(next.window);
    }

    double distanceSquared(Vec3 point) {
        return point.distanceToSqr(x(plane, u), y(plane, v), z(plane, u, v));
    }

    AABB bounds(ProjectionSurface previous, double radius) {
        double fromU = previous == null ? u : previous.u;
        double fromV = previous == null ? v : previous.v;
        double minU = Math.min(u, fromU) - radius, maxU = Math.max(u, fromU) + radius;
        double minV = Math.min(v, fromV) - radius, maxV = Math.max(v, fromV) + radius;
        return new AABB(x(plane - .005, minU), y(plane - .005, minV), z(plane - .005, minU, minV),
                x(plane + .005, maxU), y(plane + .005, maxV), z(plane + .005, maxU, maxV));
    }

    boolean reverseWinding() {
        return face.getAxisDirection().getStep() != (face.getAxis() == Direction.Axis.Z ? 1 : -1);
    }

    double x(double plane, double u) { return face.getAxis() == Direction.Axis.X ? plane : u; }
    double y(double plane, double v) { return face.getAxis() == Direction.Axis.Y ? plane : v; }
    double z(double plane, double u, double v) { return face.getAxis().choose(u, v, plane); }

    private static boolean near(double a, double b) { return Math.abs(a - b) < EPSILON; }

    record Window(double minU, double minV, double maxU, double maxV) {
        Window join(Window next) {
            if (equals(next)) return this;
            if (near(minV, next.minV) && near(maxV, next.maxV)
                    && (near(maxU, next.minU) || near(minU, next.maxU))) {
                return new Window(Math.min(minU, next.minU), minV, Math.max(maxU, next.maxU), maxV);
            }
            if (near(minU, next.minU) && near(maxU, next.maxU)
                    && (near(maxV, next.minV) || near(minV, next.maxV))) {
                return new Window(minU, Math.min(minV, next.minV), maxU, Math.max(maxV, next.maxV));
            }
            return null;
        }
    }
}
