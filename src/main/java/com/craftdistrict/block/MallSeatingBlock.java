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
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Modular mall bench, using the existing sitting interaction. */
public final class MallSeatingBlock extends RestaurantSeatBlock {
    public static final BooleanProperty LEFT = BooleanProperty.create("left"), RIGHT = BooleanProperty.create("right");
    public static final BooleanProperty SUPPORT = BooleanProperty.create("support");
    private static final VoxelShape[][] SHAPES = new VoxelShape[8][];
    static {
        for (int mask = 0; mask < 8; mask++) {
            double x = (mask & 1) != 0 ? 0 : .5, X = (mask & 2) != 0 ? 16 : 15.5;
            VoxelShape shape = Shapes.or(box(x,5.7,1.1,X,9,16), box(x,9,12.25,X,15.5,16));
            if (mask == 7) shape = Shapes.or(shape, box(7,0,2,9,5.7,15));
            if ((mask & 1) == 0) shape = Shapes.or(shape, box(.5,0,2,2.25,5.7,15), box(.5,9,3,3,12.6,12.25));
            if ((mask & 2) == 0) shape = Shapes.or(shape, box(13.75,0,2,15.5,5.7,15), box(13,9,3,15.5,12.6,12.25));
            SHAPES[mask] = RestaurantKitchenBlock.rotations(shape.optimize());
        }
    }
    public MallSeatingBlock(Properties properties) {
        super(Design.BENCH, properties);
        registerDefaultState(defaultBlockState().setValue(LEFT, false).setValue(RIGHT, false).setValue(SUPPORT, false));
    }
    @Override public double forwardOffset() { return 1.0 / 16; }
    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder); builder.add(LEFT, RIGHT, SUPPORT);
    }
    private boolean matches(BlockState neighbor, Direction facing) { return neighbor.is(this) && neighbor.getValue(FACING) == facing; }
    private static BlockState support(BlockState state, BlockPos pos) {
        // End modules already have legs. On long runs only every third inner module needs a leg.
        int along = state.getValue(FACING).getAxis() == Direction.Axis.Z ? pos.getX() : pos.getZ();
        return state.setValue(SUPPORT, state.getValue(LEFT) && state.getValue(RIGHT) && Math.floorMod(along, 3) == 0);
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
        return support(state.setValue(LEFT, matches(context.getLevel().getBlockState(pos.relative(facing.getCounterClockWise())), facing))
                .setValue(RIGHT, matches(context.getLevel().getBlockState(pos.relative(facing.getClockWise())), facing)), pos);
    }
    @Override public BlockState updateShape(BlockState state, Direction side, BlockState neighbor, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        state = super.updateShape(state, side, neighbor, level, pos, neighborPos);
        if (!state.is(this)) return state;
        Direction facing = state.getValue(FACING);
        if (side == facing.getCounterClockWise()) state = state.setValue(LEFT, matches(neighbor, facing));
        if (side == facing.getClockWise()) state = state.setValue(RIGHT, matches(neighbor, facing));
        return support(state, pos);
    }
    @Override public BlockState mirror(BlockState state, Mirror mirror) {
        return mirror == Mirror.NONE ? state : super.mirror(state, mirror).setValue(LEFT, state.getValue(RIGHT)).setValue(RIGHT, state.getValue(LEFT));
    }
    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES[(state.getValue(LEFT) ? 1 : 0) | (state.getValue(RIGHT) ? 2 : 0) | (state.getValue(SUPPORT) ? 4 : 0)][RestaurantKitchenBlock.turn(state)];
    }
    @Override public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) { return getShape(state, level, pos, context); }
    //? if >=1.21 {
    public static final MapCodec<MallSeatingBlock> CODEC = simpleCodec(MallSeatingBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
