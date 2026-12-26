package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/** One-block-wide pitch-side panels that connect into seamless horizontal runs. */
public final class StadiumAdvertisingBoardBlock extends RotatableDecorationBlock {
    public static final IntegerProperty STYLE = IntegerProperty.create("style", 0, 2);
    public static final BooleanProperty LEFT = BooleanProperty.create("left"), RIGHT = BooleanProperty.create("right");
    private static final VoxelShape[] SHAPES = RestaurantKitchenBlock.rotations(box(0,0,0,16,16,2.65));

    public StadiumAdvertisingBoardBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(STYLE, 0).setValue(LEFT, false).setValue(RIGHT, false));
    }
    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(STYLE, LEFT, RIGHT);
    }
    private boolean matches(BlockState neighbor, Direction facing) {
        return neighbor.is(this) && neighbor.getValue(FACING) == facing;
    }
    @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        if (state == null) return null;
        BlockPos pos = context.getClickedPos();
        Direction clicked = context.getClickedFace();
        BlockState anchor = context.getLevel().getBlockState(pos.relative(clicked.getOpposite()));
        if (clicked.getAxis().isHorizontal() && anchor.is(this) && anchor.getValue(FACING).getAxis() != clicked.getAxis())
            state = state.setValue(FACING, anchor.getValue(FACING));
        Direction facing = state.getValue(FACING);
        return state.setValue(STYLE, Math.floorMod(pos.hashCode(), 3))
                .setValue(LEFT, matches(context.getLevel().getBlockState(pos.relative(facing.getCounterClockWise())), facing))
                .setValue(RIGHT, matches(context.getLevel().getBlockState(pos.relative(facing.getClockWise())), facing));
    }
    @Override public BlockState updateShape(BlockState state, Direction side, BlockState neighbor, LevelAccessor level,
                                            BlockPos pos, BlockPos neighborPos) {
        Direction facing = state.getValue(FACING);
        if (side == facing.getCounterClockWise()) return state.setValue(LEFT, matches(neighbor, facing));
        if (side == facing.getClockWise()) return state.setValue(RIGHT, matches(neighbor, facing));
        return state;
    }
    @Override public BlockState mirror(BlockState state, Mirror mirror) {
        return mirror == Mirror.NONE ? state : super.mirror(state, mirror)
                .setValue(LEFT, state.getValue(RIGHT)).setValue(RIGHT, state.getValue(LEFT));
    }
    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES[RestaurantKitchenBlock.turn(state)];
    }
    //? if >=1.21 {
    public static final MapCodec<StadiumAdvertisingBoardBlock> CODEC = simpleCodec(StadiumAdvertisingBoardBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
