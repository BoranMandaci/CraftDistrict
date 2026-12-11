package com.craftdistrict.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Cached furniture envelopes; cell bars and door panels have continuous targeting. */
final class PolicePackage2Shapes {
    private static final VoxelShape[][][] SHAPES = {
        {
            rotations(Shapes.or(
                Block.box(0, 1, 14.0625, 16, 15, 16)).optimize()),
            rotations(Shapes.or(
                Block.box(0, 1, 14.0625, 16, 15, 16)).optimize())
        },
        {
            rotations(Shapes.or(
                Block.box(1.5, 13.5, 1, 14.5, 14.5, 16),
                Block.box(2.5, 0, 2.5, 3.75, 13.5, 4),
                Block.box(12.25, 0, 2.5, 13.5, 13.5, 4)).optimize()),
            rotations(Shapes.or(
                Block.box(1.5, 13.5, 0, 14.5, 14.5, 16)).optimize()),
            rotations(Shapes.or(
                Block.box(1.5, 13.5, 0, 14.5, 14.5, 15),
                Block.box(2.5, 0, 11.5, 3.75, 13.5, 13),
                Block.box(12.25, 0, 11.5, 13.5, 13.5, 13)).optimize())
        },
        {
            rotations(Shapes.or(
                Block.box(2, 0, 2.5, 14, 2, 13),
                Block.box(3, 2, 7, 12.5, 5.125, 12.75)).optimize())
        },
        {
            rotations(Shapes.or(
                Block.box(2.5, 8.1125, 2.225, 13.5, 9.35, 12.675),
                Block.box(2.5, 9.35, 11.4375, 13.5, 17.325, 13.0875),
                Block.box(2.775, 0, 2.775, 3.875, 8.1125, 3.875),
                Block.box(2.775, 0, 11.3, 3.875, 8.1125, 12.4),
                Block.box(12.125, 0, 2.775, 13.225, 8.1125, 3.875),
                Block.box(12.125, 0, 11.3, 13.225, 8.1125, 12.4)).optimize())
        },
        {
            rotations(Shapes.or(
                Block.box(0, 0, 13, 16, 16, 16)).optimize())
        },
        {
            rotations(Shapes.or(
                Block.box(0, 0, 13, 16, 16, 16),
                Block.box(12, 10.25, 12.5, 15, 14, 16.75)).optimize()),
            rotations(Shapes.or(
                Block.box(0, 0, 13, 16, 16, 16)).optimize())
        },
        {
            rotations(Shapes.or(
                Block.box(4.75, 8.25, 2, 11.25, 13, 12.75),
                Block.box(7.25, 4, 10.5, 8.75, 10.5, 16)).optimize())
        },
        {
            rotations(Shapes.or(
                Block.box(0, 0, 0, 16, 16, 16)).optimize())
        },
        {
            rotations(Shapes.or(
                Block.box(4.75, 8.375, 2, 11.25, 13, 12.75),
                Block.box(7.25, 12, 9, 8.75, 16, 12.75)).optimize())
        }
    };

    private PolicePackage2Shapes() {
    }

    static VoxelShape get(int decoration, int part, BlockState state) {
        int turn = switch (state.getValue(BlockStateProperties.HORIZONTAL_FACING)) {
            case EAST -> 1;
            case SOUTH -> 2;
            case WEST -> 3;
            default -> 0;
        };
        return SHAPES[decoration][part][turn];
    }

    private static VoxelShape[] rotations(VoxelShape north) {
        VoxelShape[] result = new VoxelShape[4];
        result[0] = north;
        for (int turn = 1; turn < 4; turn++) {
            VoxelShape rotated = Shapes.empty();
            for (AABB box : result[turn - 1].toAabbs()) {
                rotated = Shapes.or(rotated, Shapes.box(1 - box.maxZ, box.minY, box.minX,
                        1 - box.minZ, box.maxY, box.maxX));
            }
            result[turn] = rotated.optimize();
        }
        return result;
    }
}
