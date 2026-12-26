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
import net.minecraft.world.phys.shapes.Shapes;

/** Double-sided equipment counter with continuous modular shelves and worktop. */
public final class LockerRoomIslandBlock extends RotatableDecorationBlock {
    public static final IntegerProperty STYLE = IntegerProperty.create("style", 0, 2);
    public static final BooleanProperty LEFT = BooleanProperty.create("left"), RIGHT = BooleanProperty.create("right");
    public static final BooleanProperty FRONT = BooleanProperty.create("front"), BACK = BooleanProperty.create("back");
    // Only the front/back joins change the cabinet outline. Cache the shapes for
    // each depth combination, accessory style, and facing.
    private static final VoxelShape[][][] SHAPES = new VoxelShape[4][3][];
    static {
        for (int mask = 0; mask < 4; mask++) {
            boolean front = (mask & 1) != 0, back = (mask & 2) != 0;
            VoxelShape body = Shapes.or(box(0,0,front ? 0 : 1.3,16,1.05,back ? 16 : 14.7),
                    box(0,1.05,front ? 0 : .9,16,13.25,back ? 16 : 15.1),
                    box(0,13.25,front ? 0 : .2,16,13.8,back ? 16 : 15.8),
                    box(0,13.8,0,16,14.4,16)).optimize();
            SHAPES[mask][0] = RestaurantKitchenBlock.rotations(Shapes.or(body, box(4.4,14.4,4.5,11.6,14.58,10)));
            SHAPES[mask][1] = RestaurantKitchenBlock.rotations(Shapes.or(body, box(3.6,14.4,4,12.4,15.7,11.7)));
            SHAPES[mask][2] = RestaurantKitchenBlock.rotations(Shapes.or(body, box(4.45,14.4,4,11.55,18.17,8.8)));
        }
    }

    public LockerRoomIslandBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(STYLE, 0).setValue(LEFT, false).setValue(RIGHT, false)
                .setValue(FRONT, false).setValue(BACK, false));
    }
    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(STYLE, LEFT, RIGHT, FRONT, BACK);
    }
    private boolean matches(BlockState neighbor) {
        // The square worktop and cabinet footprint can connect to any island
        // module, even if its equipment shelves face the opposite direction.
        return neighbor.is(this);
    }
    @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        if (state == null) return null;
        BlockPos pos = context.getClickedPos();
        Direction clicked = context.getClickedFace();
        BlockState anchor = context.getLevel().getBlockState(pos.relative(clicked.getOpposite()));
        if (clicked.getAxis().isHorizontal() && anchor.is(this) && state.getValue(FACING).getAxis() != anchor.getValue(FACING).getAxis())
            state = state.setValue(FACING, anchor.getValue(FACING));
        Direction facing = state.getValue(FACING);
        return state.setValue(STYLE, Math.floorMod(pos.hashCode(), 3))
                .setValue(LEFT, matches(context.getLevel().getBlockState(pos.relative(facing.getCounterClockWise()))))
                .setValue(RIGHT, matches(context.getLevel().getBlockState(pos.relative(facing.getClockWise()))))
                .setValue(FRONT, matches(context.getLevel().getBlockState(pos.relative(facing))))
                .setValue(BACK, matches(context.getLevel().getBlockState(pos.relative(facing.getOpposite()))));
    }
    @Override public BlockState updateShape(BlockState state, Direction side, BlockState neighbor, LevelAccessor level,
                                            BlockPos pos, BlockPos neighborPos) {
        Direction facing = state.getValue(FACING);
        if (side == facing.getCounterClockWise()) return state.setValue(LEFT, matches(neighbor));
        if (side == facing.getClockWise()) return state.setValue(RIGHT, matches(neighbor));
        if (side == facing) return state.setValue(FRONT, matches(neighbor));
        if (side == facing.getOpposite()) return state.setValue(BACK, matches(neighbor));
        return state;
    }
    @Override public BlockState mirror(BlockState state, Mirror mirror) {
        return mirror == Mirror.NONE ? state : super.mirror(state, mirror)
                .setValue(LEFT, state.getValue(RIGHT)).setValue(RIGHT, state.getValue(LEFT));
    }
    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        int mask = (state.getValue(FRONT) ? 1 : 0) | (state.getValue(BACK) ? 2 : 0);
        return SHAPES[mask][state.getValue(STYLE)][RestaurantKitchenBlock.turn(state)];
    }
    //? if >=1.21 {
    public static final MapCodec<LockerRoomIslandBlock> CODEC = simpleCodec(LockerRoomIslandBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
