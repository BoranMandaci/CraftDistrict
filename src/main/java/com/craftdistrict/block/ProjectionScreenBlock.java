package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Static 3-by-2 wall screen. The lower left is the structure's origin. */
public final class ProjectionScreenBlock extends MultiBlockDecorationBlock {
    private static final int WIDTH = 3;
    private static final int PARTS = WIDTH * 2;
    private static final IntegerProperty PART = IntegerProperty.create("part", 0, PARTS - 1);
    private static final VoxelShape[][] SHAPES = {
            rotations(box(1.43, 3.99, 14.02, 16, 16, 14.27), box(1.15, 2.93, 13.76, 16, 3.99, 14.71)),
            rotations(box(0, 3.99, 14.05, 16, 16, 14.24), box(0, 2.93, 13.76, 16, 3.99, 14.71),
                    box(6.55, 1.51, 13.91, 9.45, 2.93, 14.59)),
            rotations(box(0, 3.99, 14.02, 14.57, 16, 14.27), box(0, 2.93, 13.76, 14.85, 3.99, 14.71)),
            rotations(box(1.43, 0, 14.02, 16, 12.07, 14.27), box(.79, 11.96, 12.81, 16, 14.68, 15.52),
                    box(2.45, 11.65, 15.42, 5.45, 15.12, 16)),
            rotations(box(0, 0, 14.05, 16, 12.07, 14.58), box(0, 12.07, 12.81, 16, 14.68, 15.52)),
            rotations(box(0, 0, 14.02, 14.57, 12.07, 14.27), box(0, 11.96, 12.81, 15.21, 14.68, 15.52),
                    box(10.55, 11.65, 15.42, 13.55, 15.12, 16))
    };

    public ProjectionScreenBlock(Properties properties) { super(properties); }

    private static VoxelShape[] rotations(VoxelShape first, VoxelShape... rest) {
        return RestaurantKitchenBlock.rotations(Shapes.or(first, rest));
    }

    @Override protected void addPartProperties(StateDefinition.Builder<Block, BlockState> builder) { builder.add(PART); }
    @Override protected int partCount() { return PARTS; }
    @Override protected int partIndex(BlockState state) { return state.getValue(PART); }
    @Override protected BlockState stateForPart(BlockState state, int index) { return state.setValue(PART, index); }

    @Override protected Direction getPlacementFacing(BlockPlaceContext context) {
        Direction clicked = context.getClickedFace();
        return clicked.getAxis().isHorizontal() ? clicked : null;
    }

    @Override protected BlockPos partOffset(BlockState state, int index) {
        return BlockPos.ZERO.relative(state.getValue(FACING).getClockWise(), index % WIDTH).above(index / WIDTH);
    }

    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        Direction face = state.getValue(FACING);
        return DecorationSupport.isPlaced(state, level, pos)
                || GymEquipmentBlock.supported(level, pos.relative(face.getOpposite()), face);
    }

    @Override public BlockState mirror(BlockState state, Mirror mirror) {
        BlockState mirrored = super.mirror(state, mirror);
        int index = partIndex(state);
        return mirror == Mirror.NONE ? mirrored : stateForPart(mirrored, index / WIDTH * WIDTH + WIDTH - 1 - index % WIDTH);
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES[partIndex(state)][RestaurantKitchenBlock.turn(state)];
    }

    //? if >=1.21 {
    public static final MapCodec<ProjectionScreenBlock> CODEC = simpleCodec(ProjectionScreenBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
