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
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** A wall-mounted showroom bay. Adjacent bays share their outer trim. */
public final class WallTelevisionDisplayBlock extends RotatableDecorationBlock {
    private static final BooleanProperty LEFT = BooleanProperty.create("left");
    private static final BooleanProperty RIGHT = BooleanProperty.create("right");
    private static final BooleanProperty ABOVE = BooleanProperty.create("above");
    private static final BooleanProperty BELOW = BooleanProperty.create("below");
    private static final VoxelShape[] SHAPES = RestaurantKitchenBlock.rotations(Shapes.or(
            box(0, 0, 14, 16, 16, 16), box(.5, 4, 11.5, 15.5, 13, 14),
            box(0, 1, 10.5, 16, 2, 14)));

    public WallTelevisionDisplayBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(LEFT, false).setValue(RIGHT, false)
                .setValue(ABOVE, false).setValue(BELOW, false));
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(LEFT, RIGHT, ABOVE, BELOW);
    }

    private BlockState connect(BlockState state, Direction side, BlockState neighbor) {
        Direction facing = state.getValue(FACING);
        if (side.getAxis() == facing.getAxis()) return state;
        BooleanProperty edge = side == Direction.UP ? ABOVE : side == Direction.DOWN ? BELOW
                : side == facing.getClockWise() ? RIGHT : LEFT;
        return state.setValue(edge, neighbor.is(this) && neighbor.getValue(FACING) == facing);
    }

    @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
        Direction face = context.getClickedFace();
        BlockPos pos = context.getClickedPos();
        LevelReader level = context.getLevel();
        BlockState anchor = level.getBlockState(pos.relative(face.getOpposite()));
        if (anchor.is(this)) face = anchor.getValue(FACING);
        if (!face.getAxis().isHorizontal()) return null;
        BlockState state = defaultBlockState().setValue(FACING, face);
        if (!canSurvive(state, level, pos)) return null;
        for (Direction side : Direction.values()) {
            if (side.getAxis() == face.getAxis()) continue;
            BlockPos neighbor = pos.relative(side);
            if (level.hasChunkAt(neighbor)) state = connect(state, side, level.getBlockState(neighbor));
        }
        return state;
    }

    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        if (DecorationSupport.isPlaced(state, level, pos)) return true;
        Direction facing = state.getValue(FACING);
        BlockPos wall = pos.relative(facing.getOpposite());
        return level.getBlockState(wall).isFaceSturdy(level, wall, facing);
    }

    @Override public BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
                                            LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        return connect(state, side, neighbor);
    }

    @Override public BlockState mirror(BlockState state, Mirror mirror) {
        if (mirror == Mirror.NONE) return state;
        return super.mirror(state, mirror).setValue(LEFT, state.getValue(RIGHT)).setValue(RIGHT, state.getValue(LEFT));
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES[RestaurantKitchenBlock.turn(state)];
    }

    //? if >=1.21 {
    public static final MapCodec<WallTelevisionDisplayBlock> CODEC = simpleCodec(WallTelevisionDisplayBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
