package com.craftdistrict.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SupportType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Locale;
import java.util.function.UnaryOperator;

/** One optional bracket per section, baked into the pipe model toward its anchor. */
enum PipeMount implements StringRepresentable {
    NONE(null), OFF(null), DOWN(Direction.DOWN), UP(Direction.UP), NORTH(Direction.NORTH),
    EAST(Direction.EAST), SOUTH(Direction.SOUTH), WEST(Direction.WEST);

    static final EnumProperty<PipeMount> PROPERTY = EnumProperty.create("mount", PipeMount.class);
    private static final PipeMount[] ANCHORS = {DOWN, NORTH, EAST, SOUTH, WEST, UP};
    private final Direction side;

    PipeMount(Direction side) { this.side = side; }

    @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }

    static PipeMount choose(BlockState state, LevelReader level, BlockPos pos, int ports,
                            Direction changedSide, BlockState neighbor) {
        PipeMount current = state.getValue(PROPERTY);
        if (current == OFF) return OFF;
        if (current != NONE && current.hasAnchor(level, pos, ports, changedSide, neighbor)) return current;
        for (PipeMount anchor : ANCHORS) {
            if (anchor.hasAnchor(level, pos, ports, changedSide, neighbor)) return anchor;
        }
        return NONE;
    }

    static BlockState rotate(BlockState before, BlockState after, UnaryOperator<Direction> transform) {
        PipeMount mount = before.getValue(PROPERTY);
        return mount.side == null ? after : after.setValue(PROPERTY,
                PipeMount.valueOf(transform.apply(mount.side).name()));
    }

    private boolean hasAnchor(LevelReader level, BlockPos pos, int ports, Direction changedSide, BlockState neighbor) {
        if ((ports & 1 << side.ordinal()) != 0) return false;
        BlockPos anchor = pos.relative(side);
        if (side != changedSide && !level.hasChunkAt(anchor)) return false;
        BlockState support = side == changedSide ? neighbor : level.getBlockState(anchor);
        return !(support.getBlock() instanceof IndustrialPipeBlock || support.getBlock() instanceof IndustrialPipeBlock.Fitting)
                && support.isFaceSturdy(level, anchor, side.getOpposite(), SupportType.CENTER);
    }

    VoxelShape shape(Direction.Axis fittingAxis, Direction fittingFront) {
        if (side == null || side.getAxis() == fittingAxis) return Shapes.empty();
        if (side == fittingFront) {
            Direction.Axis lateral = side.getClockWise().getAxis();
            return Shapes.or(box(0, .72, 2.45), box(.72, 1.27, .75, lateral, 0, 4.82),
                    box(1.24, 8.55, .75, lateral, -4.22, .6), box(1.24, 8.55, .75, lateral, 4.22, .6),
                    box(7.65, 8.85, 1.1, lateral, 0, 4.82));
        }
        // The ceiling arm clears the handwheel and dial. Floor and wall mounts meet the center of the body.
        double offset = side == Direction.UP && fittingAxis != null ? 4.25 : 0;
        return Shapes.or(box(0, .72, 2.45, fittingAxis, offset, 2.45), box(.72, 5.7, 1.0, fittingAxis, offset, 1.0),
                box(5.05, 6.30, 1.52, fittingAxis, offset, 1.52));
    }

    private VoxelShape box(double start, double end, double halfWidth) {
        return box(start, end, halfWidth, null, 0, halfWidth);
    }

    private VoxelShape box(double start, double end, double halfWidth, Direction.Axis lateral, double offset, double halfLength) {
        double[] from = {8 - halfWidth, 8 - halfWidth, 8 - halfWidth};
        double[] to = {8 + halfWidth, 8 + halfWidth, 8 + halfWidth};
        int dim = side.getAxis().ordinal();
        boolean positive = side.getAxisDirection() == Direction.AxisDirection.POSITIVE;
        from[dim] = positive ? 16 - end : start;
        to[dim] = positive ? 16 - start : end;
        if (lateral != null) {
            from[lateral.ordinal()] = 8 + offset - halfLength;
            to[lateral.ordinal()] = 8 + offset + halfLength;
        }
        return Block.box(from[0], from[1], from[2], to[0], to[1], to[2]);
    }
}
