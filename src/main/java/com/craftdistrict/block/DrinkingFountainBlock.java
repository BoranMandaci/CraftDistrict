package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class DrinkingFountainBlock extends MultiBlockDecorationBlock {
    private static final int LEGACY = 0;
    private static final int LOWER = 1;
    private static final int UPPER = 2;
    // Saves that only have a facing keep their original single-cell fountain.
    private static final IntegerProperty PART = IntegerProperty.create("part", LEGACY, UPPER);
    private static final VoxelShape[][] SHAPES = {
            RestaurantKitchenBlock.rotations(Shapes.or(
                    box(2.36, 3.47, 15.34, 13.64, 12.96, 16),
                    box(3.08, 3.69, 9.25, 12.92, 5.15, 15.34), box(2.65, 5.15, 7.56, 13.35, 8.98, 15.34),
                    box(2.1, 8.98, 5.53, 13.90, 10.87, 15.54), box(2.30, 10.87, 5.37, 13.70, 11.96, 6.36),
                    box(1.96, 10.28, 6.36, 3.51, 11.96, 14.69), box(12.49, 10.28, 6.36, 14.04, 11.96, 14.69),
                    box(2, 10.28, 14.69, 14, 13.1, 15.55), box(11.11, 11.96, 12.56, 13.5, 13.83, 14.65),
                    box(2.33, 9.67, 5.28, 13.67, 10.85, 5.53), box(6.93, 9.8, 5.05, 9.06, 10.66, 5.28))),
            RestaurantKitchenBlock.rotations(Shapes.or(
                    box(2.744, 1.305, 15.424, 13.256, 16, 16),
                    box(2.87, 2.601, 11.23, 13.13, 2.835, 11.89),
                    box(2.87, 2.835, 10.75, 13.13, 5.45, 15.586),
                    box(2.87, 5.45, 9.6, 13.13, 8.2, 15.586),
                    box(2.87, 8.2, 8.48, 13.13, 10.94, 15.586),
                    box(2.87, 10.94, 7.38, 13.13, 13.527, 15.586),
                    box(2.69, 13.527, 6.847, 13.31, 15.327, 15.685),
                    box(1.79, 15.327, 6.1, 14.21, 16, 15.685),
                    box(2.645, 15.57, 5.695, 13.355, 16, 6.1))),
            RestaurantKitchenBlock.rotations(Shapes.or(
                    box(2.744, 0, 15.424, 13.256, 3.215, 16),
                    box(1.79, 0, 6.1, 14.21, 1.586, 15.685),
                    box(2.645, 0, 5.695, 13.355, 3.485, 6.1),
                    box(5.885, .2, 5.524, 10.115, 1.28, 5.713),
                    box(1.79, 1.586, 6.1, 14.21, 3.485, 7.486),
                    box(1.79, 1.586, 7.486, 3.815, 3.485, 13.948),
                    box(12.185, 1.586, 7.486, 14.21, 3.485, 13.948),
                    box(1.79, 1.586, 13.948, 14.21, 3.485, 15.685),
                    box(11.312, 3.485, 6.415, 13.094, 5.384, 7.99),
                    box(11.58, 5.06, 6.359, 13.006, 6.383, 7.97),
                    box(10.626, 5.06, 7.36, 12.22, 6.383, 8.739)))
    };

    public DrinkingFountainBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(PART, LEGACY));
    }

    @Override protected void addPartProperties(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(PART);
    }

    @Override protected int partCount(BlockState state) { return state.getValue(PART) == LEGACY ? 1 : 2; }
    @Override protected int partIndex(BlockState state) { return state.getValue(PART) == UPPER ? 1 : 0; }
    @Override protected Direction getExtensionDirection(BlockState state) { return Direction.UP; }

    @Override protected BlockState stateForPart(BlockState state, int index) {
        return state.getValue(PART) == LEGACY ? state : state.setValue(PART, index == 0 ? LOWER : UPPER);
    }

    @Override protected BlockState getPlacementState(BlockPlaceContext context) {
        Direction face = context.getClickedFace();
        return face.getAxis().isHorizontal() ? defaultBlockState().setValue(FACING, face).setValue(PART, LOWER) : null;
    }

    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        Direction facing = state.getValue(FACING);
        return DecorationSupport.isPlaced(state, level, pos)
                || GymEquipmentBlock.supported(level, pos.relative(facing.getOpposite()), facing);
    }

    @Override public BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
                                            LevelAccessor level, BlockPos pos, BlockPos otherPos) {
        int part = state.getValue(PART);
        if (part != LEGACY && side == (part == LOWER ? Direction.UP : Direction.DOWN)
                && neighbor != stateForPart(state, part == LOWER ? 1 : 0)
                && !isRemovingLinkedStructure(state, level, pos)) return Blocks.AIR.defaultBlockState();
        return super.updateShape(state, side, neighbor, level, pos, otherPos);
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES[state.getValue(PART)][RestaurantKitchenBlock.turn(state)];
    }

    //? if >=1.21 {
    public static final MapCodec<DrinkingFountainBlock> CODEC = simpleCodec(DrinkingFountainBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
