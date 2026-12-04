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
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import static com.craftdistrict.block.GymRackBlock.LEFT;
import static com.craftdistrict.block.GymRackBlock.RIGHT;

public final class LaboratorySinkBlock extends MultiBlockDecorationBlock {
    // Older sinks retain their basin and their connection states until they are re-placed.
    private static final BooleanProperty EXPANDED = BooleanProperty.create("expanded");
    private static final VoxelShape[][] BASIN = LaboratoryCounterBlock.counterShapes(Shapes.or(
            box(0, 14.5, 0, 16, 16, 2.8), box(0, 14.5, 12.45, 16, 16, 16),
            box(0, 14.5, 2.8, 2.75, 16, 12.45), box(13.25, 14.5, 2.8, 16, 16, 12.45),
            box(3.06, 9.8, 3.12, 12.94, 10.65, 12.24), box(7.16, 10.65, 6.77, 8.84, 10.73, 8.45),
            box(3.06, 10.65, 3.12, 12.94, 15.88, 3.8), box(3.06, 10.65, 11.56, 12.94, 15.88, 12.24),
            box(3.06, 10.65, 3.8, 3.74, 15.88, 11.56), box(12.26, 10.65, 3.8, 12.94, 15.88, 11.56),
            box(2.75, 14.2, 2.8, 13.25, 15.88, 3.12), box(2.75, 14.2, 12.24, 13.25, 15.88, 12.45),
            box(2.75, 14.2, 3.12, 3.06, 15.88, 12.24), box(12.94, 14.2, 3.12, 13.25, 15.88, 12.24)));
    private static final VoxelShape[] FAUCET = RestaurantKitchenBlock.rotations(Shapes.or(
            box(7.04, 0, 12.56, 8.96, .7, 14.58),
            box(7.54, .7, 12.48, 8.46, 6.37, 14.05),
            box(7.49, 4.95, 9.98, 8.51, 6.8, 13.41),
            box(7.44, 4.23, 9.46, 8.56, 6.57, 11.11),
            box(4.42, 0, 12.64, 6.38, 1.63, 14.16),
            box(9.62, 0, 12.64, 11.58, 1.63, 14.16)));

    public LaboratorySinkBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(LEFT, false).setValue(RIGHT, false).setValue(EXPANDED, false));
    }

    @Override protected void addPartProperties(StateDefinition.Builder<Block, BlockState> builder) {
        super.addPartProperties(builder);
        builder.add(LEFT, RIGHT, EXPANDED);
    }

    @Override protected int partCount(BlockState state) { return state.getValue(EXPANDED) ? 2 : 1; }
    @Override protected Direction getExtensionDirection(BlockState state) { return Direction.UP; }

    @Override protected BlockState stateForPart(BlockState state, int index) {
        BlockState part = super.stateForPart(state, index);
        return index == 0 ? part : part.setValue(LEFT, false).setValue(RIGHT, false);
    }

    @Override protected boolean matchesStructurePart(BlockState actual, BlockState expected) {
        // Horizontal joins can change on the basin without changing which faucet belongs to it.
        return actual.is(this) && actual.getValue(FACING) == expected.getValue(FACING)
                && actual.getValue(PRIMARY) == expected.getValue(PRIMARY)
                && actual.getValue(EXPANDED) == expected.getValue(EXPANDED);
    }

    @Override protected BlockState getPlacementState(BlockPlaceContext context) {
        BlockState state = super.getPlacementState(context);
        Direction facing = state.getValue(FACING);
        LevelReader level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockPos left = pos.relative(facing.getCounterClockWise());
        BlockPos right = pos.relative(facing.getClockWise());
        return state.setValue(EXPANDED, true)
                .setValue(LEFT, level.hasChunkAt(left) && LaboratoryCounterBlock.isCompatibleBase(level.getBlockState(left), facing))
                .setValue(RIGHT, level.hasChunkAt(right) && LaboratoryCounterBlock.isCompatibleBase(level.getBlockState(right), facing));
    }

    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return DecorationSupport.isPlaced(state, level, pos)
                || GymEquipmentBlock.supported(level, pos.below(partIndex(state) + 1), Direction.UP);
    }

    @Override public BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
                                            LevelAccessor level, BlockPos pos, BlockPos otherPos) {
        boolean basin = state.getValue(PRIMARY);
        Direction facing = state.getValue(FACING);
        if (side == (basin ? Direction.UP : Direction.DOWN) && state.getValue(EXPANDED)
                && !matchesStructurePart(neighbor, stateForPart(state, basin ? 1 : 0))
                && !isRemovingLinkedStructure(state, level, pos)) return Blocks.AIR.defaultBlockState();
        if (basin && side == facing.getCounterClockWise())
            return state.setValue(LEFT, LaboratoryCounterBlock.isCompatibleBase(neighbor, facing));
        if (basin && side == facing.getClockWise())
            return state.setValue(RIGHT, LaboratoryCounterBlock.isCompatibleBase(neighbor, facing));
        return super.updateShape(state, side, neighbor, level, pos, otherPos);
    }

    @Override public BlockState mirror(BlockState state, Mirror mirror) {
        BlockState mirrored = super.mirror(state, mirror);
        return mirror == Mirror.NONE ? mirrored : mirrored.setValue(LEFT, state.getValue(RIGHT)).setValue(RIGHT, state.getValue(LEFT));
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        int turn = RestaurantKitchenBlock.turn(state);
        if (!state.getValue(PRIMARY)) return FAUCET[turn];
        int joins = (state.getValue(LEFT) ? 1 : 0) | (state.getValue(RIGHT) ? 2 : 0);
        return BASIN[joins][turn];
    }

    //? if >=1.21 {
    public static final MapCodec<LaboratorySinkBlock> CODEC = simpleCodec(LaboratorySinkBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
