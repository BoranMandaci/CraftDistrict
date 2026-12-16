package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** A passive bumper bolted to the exposed end of either conveyor. */
public final class ConveyorEndStopBlock extends RotatableDecorationBlock {
    private static final VoxelShape[] SHAPES = RestaurantKitchenBlock.rotations(Shapes.or(
            box(2.5, 10.35, 0, 13.5, 13.94, .8),
            box(2.55, 10.35, 0, 4.35, 14.7, 2.45), box(11.65, 10.35, 0, 13.45, 14.7, 2.45),
            box(2.65, 13.94, 0, 13.35, 16, 1.96)));

    public ConveyorEndStopBlock(Properties properties) { super(properties); }

    @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = defaultBlockState();
        var level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Direction attached = context.getClickedFace().getOpposite();
        if (attached.getAxis().isHorizontal() && hasEnd(level, pos, attached)) return state.setValue(FACING, attached);
        for (Direction side : Direction.Plane.HORIZONTAL) {
            if (hasEnd(level, pos, side)) return state.setValue(FACING, side);
        }
        return null;
    }

    private static boolean hasEnd(LevelReader level, BlockPos pos, Direction attached) {
        BlockPos anchor = pos.relative(attached);
        return level.hasChunkAt(anchor) && hasEnd(level.getBlockState(anchor), attached);
    }

    private static boolean hasEnd(BlockState state, Direction attached) {
        return state.getBlock() instanceof FactoryLineBlock conveyor && conveyor.hasConveyorEnd(state, attached.getOpposite());
    }

    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return hasEnd(level, pos, state.getValue(FACING));
    }

    @Override public BlockState updateShape(BlockState state, Direction side, BlockState neighbor, LevelAccessor level,
                                            BlockPos pos, BlockPos otherPos) {
        return side == state.getValue(FACING) && !hasEnd(neighbor, side) ? Blocks.AIR.defaultBlockState() : state;
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES[RestaurantKitchenBlock.turn(state)];
    }

    @Override public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return getShape(state, level, pos, context);
    }

    //? if >=1.21 {
    private static final MapCodec<ConveyorEndStopBlock> CODEC = simpleCodec(ConveyorEndStopBlock::new);
    @Override protected MapCodec<? extends RotatableDecorationBlock> codec() { return CODEC; }
    //?}
}
