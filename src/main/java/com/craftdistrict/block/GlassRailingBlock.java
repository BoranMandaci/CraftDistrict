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
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Edge-to-edge glass balustrades with local straight, corner and junction layouts. */
public final class GlassRailingBlock extends RotatableDecorationBlock {
    private static final Direction[] SIDES = {Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST};
    private static final BooleanProperty[] JOINS = {BooleanProperty.create("north"), BooleanProperty.create("east"),
            BooleanProperty.create("south"), BooleanProperty.create("west")};
    private static final VoxelShape[] OUTLINE = shapes(16), COLLISION = shapes(24);

    public GlassRailingBlock(Properties properties) {
        super(properties);
        BlockState state = defaultBlockState();
        for (BooleanProperty join : JOINS) state = state.setValue(join, false);
        registerDefaultState(state);
    }
    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(JOINS);
    }
    private static int index(Direction side) {
        return switch (side) { case NORTH -> 0; case EAST -> 1; case SOUTH -> 2; case WEST -> 3; default -> -1; };
    }
    private static VoxelShape[] shapes(int height) {
        VoxelShape[] result = new VoxelShape[16];
        for (int mask = 0; mask < 16; mask++) {
            // Keep the same width all the way along a run; the mounting feet are visual only.
            VoxelShape shape = box(7.2, 0, 7.2, 8.8, height, 8.8);
            VoxelShape[] arms = RestaurantKitchenBlock.rotations(box(7.2, 0, 0, 8.8, height, 7.2));
            for (int i = 0; i < 4; i++) if ((mask & (1 << i)) != 0) shape = Shapes.or(shape, arms[i]);
            result[mask] = shape.optimize();
        }
        return result;
    }
    private static int mask(BlockState state) {
        int mask = 0;
        for (int i = 0; i < 4; i++) if (state.getValue(JOINS[i])) mask |= 1 << i;
        if (mask == 0) return state.getValue(FACING).getAxis() == Direction.Axis.Z ? 10 : 5;
        return Integer.bitCount(mask) == 1 ? mask | ((mask << 2 | mask >> 2) & 15) : mask;
    }
    @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        for (int i = 0; i < 4; i++) state = state.setValue(JOINS[i], context.getLevel().getBlockState(context.getClickedPos().relative(SIDES[i])).is(this));
        return state;
    }
    @Override public BlockState updateShape(BlockState state, Direction side, BlockState neighbor, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        int i = index(side);
        return i < 0 ? state : state.setValue(JOINS[i], neighbor.is(this));
    }
    @Override public BlockState rotate(BlockState state, Rotation rotation) {
        BlockState result = super.rotate(state, rotation);
        for (int i = 0; i < 4; i++) result = result.setValue(JOINS[index(rotation.rotate(SIDES[i]))], state.getValue(JOINS[i]));
        return result;
    }
    @Override public BlockState mirror(BlockState state, Mirror mirror) {
        BlockState result = super.rotate(state, mirror.getRotation(state.getValue(FACING)));
        for (int i = 0; i < 4; i++) result = result.setValue(JOINS[index(mirror.mirror(SIDES[i]))], state.getValue(JOINS[i]));
        return result;
    }
    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) { return OUTLINE[mask(state)]; }
    @Override public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) { return COLLISION[mask(state)]; }
    //? if >=1.21 {
    public static final MapCodec<GlassRailingBlock> CODEC = simpleCodec(GlassRailingBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
