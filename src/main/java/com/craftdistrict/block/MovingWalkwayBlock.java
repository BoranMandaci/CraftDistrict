package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;

/** Straight travelator cells with automatic end plates and shared drives across joined lanes. */
public final class MovingWalkwayBlock extends RotatableDecorationBlock {
    public static final BooleanProperty FRONT_CONNECTED = BooleanProperty.create("front_connected");
    public static final BooleanProperty BACK_CONNECTED = BooleanProperty.create("back_connected");
    public static final BooleanProperty REVERSED = BooleanProperty.create("reversed");
    public static final BooleanProperty LEFT_OPEN = EscalatorBlock.LEFT_OPEN;
    public static final BooleanProperty RIGHT_OPEN = EscalatorBlock.RIGHT_OPEN;
    private static final int MAX_SEGMENTS = 1024;
    // Keep the deck practically flush with the floor, while separating its top from the floor face.
    private static final double DECK_HEIGHT = .125;
    private static final double RAIL_DROP = 2 - DECK_HEIGHT;
    private static final VoxelShape[][] SHAPES = new VoxelShape[16][];
    private static final AABB[][][] MOVING = new AABB[16][4][];

    static {
        for (int mask = 0; mask < SHAPES.length; mask++) {
            boolean front = (mask & 1) != 0, back = (mask & 2) != 0;
            boolean leftOpen = (mask & 4) != 0, rightOpen = (mask & 8) != 0;
            VoxelShape rail = Shapes.or(box(0, DECK_HEIGHT, 0, 1.45, 3 - RAIL_DROP, 16),
                    box(0, DECK_HEIGHT, front ? 0 : 2, 1.45, 16 - RAIL_DROP, back ? 16 : 14));
            if (!front) rail = Shapes.or(rail, box(0, 3 - RAIL_DROP, .25, 1.45, 14.5 - RAIL_DROP, 2));
            if (!back) rail = Shapes.or(rail, box(0, 3 - RAIL_DROP, 14, 1.45, 14.5 - RAIL_DROP, 15.75));
            VoxelShape shape = box(0, 0, 0, 16, DECK_HEIGHT, 16);
            if (!leftOpen) shape = Shapes.or(shape, rail);
            if (!rightOpen) shape = Shapes.or(shape, rail.move(14.55 / 16, 0, 0));
            SHAPES[mask] = RestaurantKitchenBlock.rotations(shape.optimize());
            VoxelShape[] moving = RestaurantKitchenBlock.rotations(box(leftOpen ? 0 : 1.45, 0, front ? 0 : 3,
                    rightOpen ? 16 : 14.55, DECK_HEIGHT, back ? 16 : 13));
            for (int turn = 0; turn < 4; turn++) MOVING[mask][turn] = moving[turn].toAabbs().toArray(AABB[]::new);
        }
    }

    public MovingWalkwayBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(FRONT_CONNECTED, false)
                .setValue(BACK_CONNECTED, false).setValue(REVERSED, false)
                .setValue(LEFT_OPEN, false).setValue(RIGHT_OPEN, false));
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FRONT_CONNECTED, BACK_CONNECTED, REVERSED, LEFT_OPEN, RIGHT_OPEN);
    }

    private boolean connects(BlockState state, BlockState neighbor) {
        return neighbor.is(this) && neighbor.getValue(FACING) == state.getValue(FACING);
    }

    private static BooleanProperty connection(Direction facing, Direction side) {
        if (side == facing) return FRONT_CONNECTED;
        if (side == facing.getOpposite()) return BACK_CONNECTED;
        return side == facing.getCounterClockWise() ? LEFT_OPEN : RIGHT_OPEN;
    }

    @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Direction facing = context.getHorizontalDirection();
        Direction clicked = context.getClickedFace();
        BlockPos anchor = pos.relative(clicked.getOpposite());
        if (clicked.getAxis().isHorizontal() && level.hasChunkAt(anchor)) {
            BlockState neighbor = level.getBlockState(anchor);
            if (neighbor.is(this)) facing = neighbor.getValue(FACING);
        }
        BlockState state = defaultBlockState().setValue(FACING, facing);
        Boolean reversed = null;
        for (Direction side : Direction.Plane.HORIZONTAL) {
            BlockPos next = pos.relative(side);
            if (!level.hasChunkAt(next)) continue;
            BlockState neighbor = level.getBlockState(next);
            if (!connects(state, neighbor)) continue;
            boolean motor = neighbor.getValue(REVERSED);
            if (reversed != null && reversed != motor) return null;
            reversed = motor;
            state = state.setValue(connection(facing, side), true);
        }
        return state.setValue(REVERSED, Boolean.TRUE.equals(reversed));
    }

    @Override public BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
                                            LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (!side.getAxis().isHorizontal()) return state;
        return state.setValue(connection(state.getValue(FACING), side), connects(state, neighbor));
    }

    @Override public BlockState mirror(BlockState state, Mirror mirror) {
        if (mirror == Mirror.NONE) return state;
        return super.mirror(state, mirror).setValue(LEFT_OPEN, state.getValue(RIGHT_OPEN))
                .setValue(RIGHT_OPEN, state.getValue(LEFT_OPEN));
    }

    public InteractionResult reverse(BlockState state, Level level, BlockPos pos, Player player) {
        if (!player.mayBuild() || player.isSpectator() || !level.mayInteract(player, pos)) return InteractionResult.FAIL;
        if (level.isClientSide) return InteractionResult.SUCCESS;
        // Validate the entire loaded lane before modifying any cells; never load chunks.
        Set<BlockPos> lane = new HashSet<>();
        ArrayDeque<BlockPos> pending = new ArrayDeque<>();
        lane.add(pos);
        pending.add(pos);
        while (!pending.isEmpty()) {
            BlockPos cursor = pending.removeFirst();
            BlockState current = level.getBlockState(cursor);
            for (Direction side : Direction.Plane.HORIZONTAL) {
                BlockPos next = cursor.relative(side);
                if (lane.contains(next)) continue;
                if (!level.hasChunkAt(next)) {
                    if (current.getValue(connection(current.getValue(FACING), side))) return InteractionResult.FAIL;
                    continue;
                }
                if (!connects(state, level.getBlockState(next))) continue;
                if (lane.size() >= MAX_SEGMENTS || !level.mayInteract(player, next)) return InteractionResult.FAIL;
                lane.add(next);
                pending.add(next);
            }
        }
        boolean reversed = !state.getValue(REVERSED);
        for (BlockPos cell : lane) {
            BlockState current = level.getBlockState(cell);
            level.setBlock(cell, current.setValue(REVERSED, reversed), Block.UPDATE_CLIENTS);
        }
        player.displayClientMessage(Component.translatable("message.craftdistrict.moving_walkway.reversed"), true);
        return InteractionResult.CONSUME;
    }

    private static int mask(BlockState state) {
        return (state.getValue(FRONT_CONNECTED) ? 1 : 0) | (state.getValue(BACK_CONNECTED) ? 2 : 0)
                | (state.getValue(LEFT_OPEN) ? 4 : 0) | (state.getValue(RIGHT_OPEN) ? 8 : 0);
    }

    public static Direction travelDirection(BlockState state) {
        Direction facing = state.getValue(FACING);
        return state.getValue(REVERSED) ? facing.getOpposite() : facing;
    }

    static AABB[] movingSurfaces(BlockState state) {
        return MOVING[mask(state)][RestaurantKitchenBlock.turn(state)];
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES[mask(state)][RestaurantKitchenBlock.turn(state)];
    }

    @Override public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return getShape(state, level, pos, context);
    }

    //? if >=1.21 {
    public static final MapCodec<MovingWalkwayBlock> CODEC = simpleCodec(MovingWalkwayBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
