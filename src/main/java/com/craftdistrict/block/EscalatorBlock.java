package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.Half;
import net.minecraft.world.level.block.state.properties.StairsShape;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;

/** A walkable stair cell with integrated balustrades and a reversible motor. */
public final class EscalatorBlock extends StairBlock {
    public static final BooleanProperty DESCENDING = BooleanProperty.create("descending");
    public static final BooleanProperty LEFT_OPEN = BooleanProperty.create("left_open");
    public static final BooleanProperty RIGHT_OPEN = BooleanProperty.create("right_open");
    private static final double SPEED = .085;
    private final VoxelShape[][][] outlined;
    private final AABB[][][] treadBoxes;

    public EscalatorBlock(Properties properties) {
        super(Blocks.IRON_BLOCK.defaultBlockState(), properties);
        registerDefaultState(defaultBlockState().setValue(DESCENDING, false)
                .setValue(LEFT_OPEN, false).setValue(RIGHT_OPEN, false));
        outlined = new VoxelShape[StairsShape.values().length][4][4];
        treadBoxes = new AABB[StairsShape.values().length][4][];
        for (StairsShape shape : StairsShape.values()) {
            VoxelShape[] body = RestaurantKitchenBlock.rotations(createBody(shape));
            VoxelShape[] leftRail = RestaurantKitchenBlock.rotations(createRail(shape, 0));
            VoxelShape[] rightRail = RestaurantKitchenBlock.rotations(createRail(shape, 1));
            for (Direction facing : Direction.Plane.HORIZONTAL) {
                BlockState state = defaultBlockState().setValue(SHAPE, shape).setValue(FACING, facing);
                int turn = RestaurantKitchenBlock.turn(state);
                treadBoxes[shape.ordinal()][turn] = body[turn].toAabbs().toArray(AABB[]::new);
                for (int openings = 0; openings < 4; openings++) {
                    VoxelShape outline = body[turn];
                    if ((openings & 1) == 0) outline = Shapes.or(outline, leftRail[turn]);
                    if ((openings & 2) == 0) outline = Shapes.or(outline, rightRail[turn]);
                    outlined[shape.ordinal()][turn][openings] = outline.optimize();
                }
            }
        }
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(DESCENDING, LEFT_OPEN, RIGHT_OPEN);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        if (state == null || state.getValue(HALF) != Half.BOTTOM) return null;
        return inheritDirection(withOpenings(state, context.getLevel(), context.getClickedPos()),
                context.getLevel(), context.getClickedPos());
    }

    public BlockState retrofit(BlockState stair, Level level, BlockPos pos) {
        BlockState state = defaultBlockState().setValue(FACING, stair.getValue(FACING))
                .setValue(SHAPE, stair.getValue(SHAPE)).setValue(WATERLOGGED, stair.getValue(WATERLOGGED));
        return inheritDirection(withOpenings(state, level, pos), level, pos);
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (!level.isClientSide) refreshAdjacentLandings(level, pos);
    }

    public static void refreshAdjacentLandings(Level level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        if (!(state.getBlock() instanceof EscalatorBlock)) return;
        Direction facing = state.getValue(FACING);
        for (BlockPos end : new BlockPos[]{pos.relative(facing.getOpposite()), pos.relative(facing).above()}) {
            if (!level.hasChunkAt(end)) continue;
            BlockState landingState = level.getBlockState(end);
            if (landingState.getBlock() instanceof EscalatorLandingBlock landing
                    && pos.equals(landing.attachedFlight(landingState, level, end))) {
                landing.syncDirection(level, end, state.getValue(DESCENDING));
            }
        }
    }

    @Override
    public BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
                                  LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        BlockState updated = super.updateShape(state, side, neighbor, level, pos, neighborPos);
        return side.getAxis().isHorizontal() ? withOpenings(updated, level, pos) : updated;
    }

    @Override
    public BlockState mirror(BlockState state, Mirror mirror) {
        BlockState mirrored = super.mirror(state, mirror);
        if (mirror == Mirror.NONE) return mirrored;
        return mirrored.setValue(LEFT_OPEN, state.getValue(RIGHT_OPEN)).setValue(RIGHT_OPEN, state.getValue(LEFT_OPEN));
    }

    private static BlockState withOpenings(BlockState state, LevelReader level, BlockPos pos) {
        Direction facing = state.getValue(FACING);
        return state.setValue(LEFT_OPEN, opensAt(level, pos, facing, facing.getCounterClockWise()))
                .setValue(RIGHT_OPEN, opensAt(level, pos, facing, facing.getClockWise()));
    }

    private static boolean opensAt(LevelReader level, BlockPos pos, Direction facing, Direction side) {
        BlockPos adjacent = pos.relative(side);
        if (!level.hasChunkAt(adjacent)) return false;
        BlockState other = level.getBlockState(adjacent);
        return other.getBlock() instanceof StairBlock && other.getValue(HALF) == Half.BOTTOM
                && (other.getValue(FACING).getAxis() == side.getAxis()
                    || other.getBlock() instanceof EscalatorBlock && other.getValue(FACING) == facing);
    }

    private static BlockPos widthNeighbor(Level level, BlockPos pos, BlockState state, Direction side) {
        BlockPos adjacent = pos.relative(side);
        if (!level.hasChunkAt(adjacent)) return null;
        BlockState other = level.getBlockState(adjacent);
        return other.is(state.getBlock()) && other.getValue(HALF) == Half.BOTTOM
                && other.getValue(FACING) == state.getValue(FACING) ? adjacent : null;
    }

    private BlockState inheritDirection(BlockState state, Level level, BlockPos pos) {
        Direction facing = state.getValue(FACING);
        for (Direction side : new Direction[]{facing.getCounterClockWise(), facing.getClockWise()}) {
            BlockPos neighbor = widthNeighbor(level, pos, state, side);
            if (neighbor != null) return state.setValue(DESCENDING, level.getBlockState(neighbor).getValue(DESCENDING));
        }
        for (boolean upper : new boolean[]{false, true}) {
            BlockPos neighbor = connectedNeighbor(level, pos, state, upper);
            if (neighbor != null) return state.setValue(DESCENDING, level.getBlockState(neighbor).getValue(DESCENDING));
        }
        return state;
    }

    private BlockPos connectedNeighbor(Level level, BlockPos pos, BlockState state, boolean upper) {
        Direction forward = state.getValue(FACING);
        Direction port = upper ? forward : forward.getOpposite();
        BlockPos adjacent = pos.relative(port);
        BlockPos nextStep = adjacent.above(upper ? 1 : -1);
        if (level.hasChunkAt(nextStep)) {
            BlockState other = level.getBlockState(nextStep);
            if (other.is(this) && other.getValue(HALF) == Half.BOTTOM && other.getValue(FACING) == forward)
                return nextStep;
        }
        if (level.hasChunkAt(adjacent)) {
            BlockState other = level.getBlockState(adjacent);
            if (other.is(this) && other.getValue(HALF) == Half.BOTTOM
                    && other.getValue(FACING) != forward.getOpposite()) return adjacent;
        }
        for (Direction side : new Direction[]{forward.getCounterClockWise(), forward.getClockWise()}) {
            BlockPos corner = pos.relative(side);
            if (!level.hasChunkAt(corner)) continue;
            BlockState other = level.getBlockState(corner);
            if (other.is(this) && other.getValue(HALF) == Half.BOTTOM
                    && other.getValue(FACING) == (upper ? side : side.getOpposite())) return corner;
        }
        return null;
    }

    public InteractionResult reverse(BlockState state, Level level, BlockPos pos, Player player) {
        if (player.isSpectator() || !player.mayBuild() || state.getValue(HALF) != Half.BOTTOM)
            return InteractionResult.FAIL;
        if (level.isClientSide) return InteractionResult.SUCCESS;
        Set<BlockPos> connected = new HashSet<>();
        ArrayDeque<BlockPos> pending = new ArrayDeque<>();
        connected.add(pos);
        pending.add(pos);
        while (!pending.isEmpty()) {
            BlockPos current = pending.removeFirst();
            if (!level.mayInteract(player, current)) return InteractionResult.FAIL;
            BlockState segment = level.getBlockState(current);
            for (boolean upper : new boolean[]{false, true}) {
                BlockPos neighbor = connectedNeighbor(level, current, segment, upper);
                if (neighbor != null && connected.add(neighbor)) pending.add(neighbor);
            }
            Direction facing = segment.getValue(FACING);
            for (Direction side : new Direction[]{facing.getCounterClockWise(), facing.getClockWise()}) {
                BlockPos neighbor = widthNeighbor(level, current, segment, side);
                if (neighbor != null && connected.add(neighbor)) pending.add(neighbor);
            }
        }
        boolean descending = !state.getValue(DESCENDING);
        for (BlockPos current : connected) {
            BlockState segment = level.getBlockState(current);
            if (segment.is(this)) {
                level.setBlock(current, withOpenings(segment, level, current)
                        .setValue(DESCENDING, descending), Block.UPDATE_ALL);
                refreshAdjacentLandings(level, current);
            }
        }
        player.displayClientMessage(Component.translatable(descending
                ? "message.craftdistrict.escalator.down" : "message.craftdistrict.escalator.up"), true);
        return InteractionResult.CONSUME;
    }

    /** Horizontal conveyance goes through normal player collision and stair stepping. */
    public static Vec3 convey(Player player, Vec3 movement) {
        if (movement.y > .01 || player.isShiftKeyDown() || player.isSpectator()
                || player.getAbilities().flying || player.isPassenger()) return movement;
        BlockPos pos = ridingBlock(player);
        if (pos == null) return movement;
        BlockState state = player.level().getBlockState(pos);
        if (state.getBlock() instanceof MovingWalkwayBlock) {
            Direction direction = MovingWalkwayBlock.travelDirection(state);
            return movement.add(direction.getStepX() * SPEED, 0, direction.getStepZ() * SPEED);
        }
        if (state.getBlock() instanceof EscalatorLandingBlock landing) {
            BlockPos stair = landing.attachedFlight(state, player.level(), pos);
            if (stair == null) return movement;
            BlockState flight = player.level().getBlockState(stair);
            Direction direction = flight.getValue(FACING);
            if (flight.getValue(DESCENDING)) direction = direction.getOpposite();
            return movement.add(direction.getStepX() * SPEED, 0, direction.getStepZ() * SPEED);
        }
        if (!(state.getBlock() instanceof EscalatorBlock escalator) || state.getValue(HALF) != Half.BOTTOM) return movement;
        Direction forward = state.getValue(FACING);
        boolean descending = state.getValue(DESCENDING);
        Direction upper = escalator.port(player.level(), pos, state, true, forward);
        Direction lower = escalator.port(player.level(), pos, state, false, forward.getOpposite());
        Direction entrance = descending ? upper : lower;
        Direction exit = descending ? lower : upper;
        Direction travel = exit;
        if (entrance.getAxis() != exit.getAxis()) {
            double x = player.getX() - pos.getX() - .5;
            double z = player.getZ() - pos.getZ() - .5;
            double along = x * entrance.getStepX() + z * entrance.getStepZ();
            if (along > .05) travel = entrance.getOpposite();
        }
        return movement.add(travel.getStepX() * SPEED, 0, travel.getStepZ() * SPEED);
    }

    /** A player can step onto the next cell with only the front of their feet. */
    private static BlockPos ridingBlock(Player player) {
        Level level = player.level();
        AABB feet = player.getBoundingBox();
        double maxGap = player.onGround() ? .08 : .56;
        BlockPos preferred = player.mainSupportingBlockPos.orElse(null);
        if (preferred != null && level.hasChunkAt(preferred)
                && ridingGap(level, preferred, feet, maxGap) < Double.POSITIVE_INFINITY) return preferred;
        int minX = Mth.floor(feet.minX + 1e-5), maxX = Mth.floor(feet.maxX - 1e-5);
        int minZ = Mth.floor(feet.minZ + 1e-5), maxZ = Mth.floor(feet.maxZ - 1e-5);
        int topY = Mth.floor(feet.minY - 1e-5), bottomY = Mth.floor(feet.minY - maxGap - 1e-5);
        BlockPos best = null;
        double bestGap = Double.POSITIVE_INFINITY;
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        for (int y = topY; y >= bottomY; y--) {
            for (int x = minX; x <= maxX; x++) for (int z = minZ; z <= maxZ; z++) {
                cursor.set(x, y, z);
                if (!level.hasChunkAt(cursor)) continue;
                double gap = ridingGap(level, cursor, feet, maxGap);
                if (gap < bestGap) { best = cursor.immutable(); bestGap = gap; }
            }
        }
        return best;
    }

    private static double ridingGap(Level level, BlockPos pos, AABB feet, double maxGap) {
        BlockState state = level.getBlockState(pos);
        AABB[] steps;
        if (state.getBlock() instanceof EscalatorBlock block && state.getValue(HALF) == Half.BOTTOM) {
            steps = block.treadBoxes[state.getValue(SHAPE).ordinal()][RestaurantKitchenBlock.turn(state)];
        } else if (state.getBlock() instanceof EscalatorLandingBlock landing && landing.attachedFlight(state, level, pos) != null) {
            steps = landing.movingSurfaces(state);
        } else if (state.getBlock() instanceof MovingWalkwayBlock) {
            steps = MovingWalkwayBlock.movingSurfaces(state);
        } else return Double.POSITIVE_INFINITY;
        double gap = Double.POSITIVE_INFINITY;
        for (AABB step : steps) {
            if (feet.maxX <= pos.getX() + step.minX || feet.minX >= pos.getX() + step.maxX
                    || feet.maxZ <= pos.getZ() + step.minZ || feet.minZ >= pos.getZ() + step.maxZ) continue;
            double distance = feet.minY - pos.getY() - step.maxY;
            if (distance >= -.035 && distance <= maxGap) gap = Math.min(gap, Math.abs(distance));
        }
        return gap;
    }

    private Direction port(Level level, BlockPos pos, BlockState state, boolean upper, Direction fallback) {
        BlockPos neighbor = connectedNeighbor(level, pos, state, upper);
        if (neighbor == null) return fallback;
        return Direction.fromDelta(neighbor.getX() - pos.getX(), 0, neighbor.getZ() - pos.getZ());
    }

    private static int stepHeight(StairsShape shape, int x, int z) {
        boolean high = switch (shape) {
            case STRAIGHT -> z == 0;
            case INNER_LEFT -> z == 0 || x == 0;
            case INNER_RIGHT -> z == 0 || x == 1;
            case OUTER_LEFT -> z == 0 && x == 0;
            case OUTER_RIGHT -> z == 0 && x == 1;
        };
        return high ? 16 : 8;
    }

    private static VoxelShape createBody(StairsShape shape) {
        VoxelShape body = Shapes.empty();
        for (int x = 0; x < 2; x++) {
            boolean slope = stepHeight(shape, x, 0) != stepHeight(shape, x, 1);
            for (int z = 0; z < 16; z += 4) {
                int top = slope ? 16 - z : stepHeight(shape, x, z / 8);
                double bottom = slope ? 5 - z - 2 : top - 12;
                body = Shapes.or(body, box(x * 8, bottom, z, (x + 1) * 8, top, z + 4));
            }
        }
        return body;
    }

    private static VoxelShape createRail(StairsShape shape, int side) {
        double x = side == 0 ? 0 : 14.55;
        boolean slope = stepHeight(shape, side, 0) != stepHeight(shape, side, 1);
        VoxelShape rail = Shapes.empty();
        for (int z = 0; z < 16; z += 4) {
            int top = stepHeight(shape, side, z / 8);
            double base = slope ? 5 - z - 2 : top - 12;
            double height = slope ? 38 - z - 2 : Math.min(32, top + 17);
            rail = Shapes.or(rail, box(x, base, z, x + 1.45, height, z + 4));
        }
        return rail;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        if (outlined == null || state.getValue(HALF) == Half.TOP)
            return super.getShape(state, level, pos, context);
        int openings = (state.getValue(LEFT_OPEN) ? 1 : 0) | (state.getValue(RIGHT_OPEN) ? 2 : 0);
        return outlined[state.getValue(SHAPE).ordinal()][RestaurantKitchenBlock.turn(state)][openings];
    }

    //? if >=1.21 {
    public static final MapCodec<EscalatorBlock> CODEC = simpleCodec(EscalatorBlock::new);
    @Override public MapCodec<? extends StairBlock> codec() { return CODEC; }
    //?}
}
