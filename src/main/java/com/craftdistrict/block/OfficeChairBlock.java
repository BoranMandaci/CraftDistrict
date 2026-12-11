package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Simple cached chair envelopes; solid-floor placement, shared sitting behavior. */
public final class OfficeChairBlock extends RestaurantSeatBlock {
    private static final VoxelShape[] SHAPES = rotations(Shapes.or(
            Block.box(0.98, 0, 0.98, 15.02, 2.16, 15.02),
            Block.box(7.055, 2.16, 7.055, 8.945, 7.83, 8.945),
            Block.box(2.6, 7.83, 2.6, 13.4, 9.45, 12.59),
            Block.box(2.6, 9.45, 11.4, 13.4, 12.25, 13.4),
            Block.box(2.6, 12.25, 12, 13.4, 14.75, 14.5),
            Block.box(2.6, 14.75, 13, 13.4, 17.11, 15.28),
            Block.box(1.925, 7.83, 4.49, 3.005, 12.285, 10.16),
            Block.box(12.995, 7.83, 4.49, 14.075, 12.285, 10.16)).optimize());
    //? if >=1.21 {
    public static final MapCodec<OfficeChairBlock> CODEC = simpleCodec(OfficeChairBlock::new);
    //?}

    public OfficeChairBlock(Properties properties) {
        super(Design.MODERN, properties);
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

    @Override public double seatHeight() { return 9.45 / 16; }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        int turn = switch (state.getValue(BlockStateProperties.HORIZONTAL_FACING)) {
            case EAST -> 1;
            case SOUTH -> 2;
            case WEST -> 3;
            default -> 0;
        };
        return SHAPES[turn];
    }

    //? if >=1.21 {
    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return CODEC;
    }
    //?}
}
