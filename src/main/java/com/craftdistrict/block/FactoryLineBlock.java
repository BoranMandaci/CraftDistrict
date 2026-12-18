package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Locale;

/** Four immediate connections with baked straight, curved and junction models. */
public class FactoryLineBlock extends RotatableDecorationBlock {
    private static final Direction[] SIDES = {Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST};
    private static final BooleanProperty[] CONNECTIONS = {
            connection(Direction.NORTH), connection(Direction.EAST), connection(Direction.SOUTH), connection(Direction.WEST)
    };
    private static final double CONVEYOR_BED_BOTTOM = 10.35;
    private static final double CONVEYOR_TOP = 14;

    public enum Design implements StringRepresentable {
        BELT(false), ROLLER(false), FENCE(true);

        private final boolean fence;
        Design(boolean fence) { this.fence = fence; }
        @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }
    }

    private static final VoxelShape[] CONVEYOR_SHAPES = conveyorShapes();
    private static final VoxelShape ROTATED_CROSS = RestaurantKitchenBlock.rotations(CONVEYOR_SHAPES[15])[1];
    private final Design design;

    private FactoryLineBlock(Design design, Properties properties) {
        super(properties);
        this.design = design;
        BlockState state = defaultBlockState();
        for (Direction side : SIDES) state = state.setValue(connection(side), false);
        registerDefaultState(state);
    }

    public static FactoryLineBlock create(Design design, Properties properties) {
        return design.fence ? new SafetyFence(properties) : new FactoryLineBlock(design, properties);
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        for (Direction side : SIDES) builder.add(connection(side));
    }

    private static BooleanProperty connection(Direction side) { return PipeBlock.PROPERTY_BY_DIRECTION.get(side); }

    static boolean isSafetyFence(BlockState state) {
        return state.getBlock() instanceof FactoryLineBlock other && other.design.fence;
    }

    private boolean connects(BlockState neighbor, Direction side) {
        // Belt and roller units share the same frame width and transfer height.
        if (neighbor.getBlock() instanceof FactoryLineBlock other) {
            return other.design.fence == design.fence
                    && (!(other instanceof SafetyFence) || !neighbor.getValue(SafetyFence.GATE_TOP)
                    || side.getAxis() == neighbor.getValue(FACING).getAxis());
        }
        return design.fence && MachineSafetyGateBlock.connects(neighbor, side);
    }

    @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
        var level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockState state = super.getStateForPlacement(context);
        if (design.fence) {
            BlockPos below = pos.below();
            Direction facing = state.getValue(FACING).getClockWise();
            if (isFenceSupport(level, below)) {
                BlockState support = level.getBlockState(below);
                facing = support.getValue(FACING);
                if (MachineSafetyGateBlock.supportsFence(support)) facing = facing.getClockWise();
            }
            state = state.setValue(FACING, facing);
        }
        if (!canSurvive(state, level, pos)) return null;
        for (Direction side : SIDES) {
            BlockPos adjacent = pos.relative(side);
            state = state.setValue(connection(side), level.hasChunkAt(adjacent) && connects(level.getBlockState(adjacent), side));
        }
        return state;
    }

    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos below = pos.below();
        return DecorationSupport.isPlaced(state, level, pos) || isFenceSupport(level, below)
                || GymEquipmentBlock.supported(level, below, Direction.UP);
    }

    final boolean isFenceSupport(LevelReader level, BlockPos below) {
        if (!design.fence || !level.hasChunkAt(below)) return false;
        BlockState support = level.getBlockState(below);
        return support.is(this) || MachineSafetyGateBlock.supportsFence(support);
    }

    @Override public BlockState updateShape(BlockState state, Direction side, BlockState neighbor, LevelAccessor level,
                                            BlockPos pos, BlockPos neighborPos) {
        return side.getAxis().isHorizontal() ? state.setValue(connection(side), connects(neighbor, side))
                : super.updateShape(state, side, neighbor, level, pos, neighborPos);
    }

    @Override public BlockState rotate(BlockState state, Rotation rotation) {
        BlockState result = super.rotate(state, rotation);
        for (Direction side : SIDES) result = result.setValue(connection(rotation.rotate(side)), state.getValue(connection(side)));
        return result;
    }

    @Override public BlockState mirror(BlockState state, Mirror mirror) {
        BlockState result = state.setValue(FACING, mirror.mirror(state.getValue(FACING)));
        for (Direction side : SIDES) result = result.setValue(connection(mirror.mirror(side)), state.getValue(connection(side)));
        return result;
    }

    private static VoxelShape[] conveyorShapes() {
        VoxelShape supports = Shapes.or(conveyorLeg(5.175, 5.175), conveyorLeg(10.825, 10.825));
        VoxelShape[] result = shapes(
                Shapes.or(supports, box(2.5, CONVEYOR_BED_BOTTOM, 2.5, 13.5, CONVEYOR_TOP, 13.5)),
                box(2.5, CONVEYOR_BED_BOTTOM, 0, 13.5, CONVEYOR_TOP, 2.5));
        result[10] = RestaurantKitchenBlock.rotations(result[5])[1];
        VoxelShape northEast = Shapes.or(conveyorLeg(5, 3.7), conveyorLeg(13.6, 9.3));
        // The north-to-east mesh follows the same quarter annulus centered on (16, 0).
        double[] edges = {0, 1, 2, 2.5, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 13.5};
        for (int row = 1; row < edges.length; row++) {
            double start = edges[row - 1];
            double end = edges[row];
            double z = (start + end) / 2;
            double outer = Math.round((16 - Math.sqrt(13.5 * 13.5 - z * z)) * 4) / 4.0;
            double inner = start == 0 ? 13.5
                    : Math.round((16 - Math.sqrt(Math.max(0, 2.5 * 2.5 - z * z))) * 4) / 4.0;
            northEast = Shapes.or(northEast, box(outer, CONVEYOR_BED_BOTTOM, start, inner, CONVEYOR_TOP, end));
        }
        VoxelShape[] elbows = RestaurantKitchenBlock.rotations(northEast);
        for (int turn = 0; turn < SIDES.length; turn++) {
            result[(1 << turn) | (1 << ((turn + 1) % SIDES.length))] = elbows[turn];
        }
        VoxelShape[] tees = RestaurantKitchenBlock.rotations(result[7]);
        result[14] = tees[1];
        result[13] = tees[2];
        result[11] = tees[3];
        return result;
    }

    private static VoxelShape conveyorLeg(double x, double z) {
        return Shapes.or(box(x - .92, 0, z - .92, x + .92, .65, z + .92),
                box(x - .65, .65, z - .65, x + .65, CONVEYOR_BED_BOTTOM, z + .65));
    }

    private static VoxelShape[] shapes(VoxelShape center, VoxelShape arm) {
        VoxelShape[] arms = RestaurantKitchenBlock.rotations(arm);
        VoxelShape[] result = new VoxelShape[16];
        for (int mask = 0; mask < result.length; mask++) {
            VoxelShape shape = center;
            for (int i = 0; i < SIDES.length; i++) {
                if ((mask & 1 << i) != 0) shape = Shapes.or(shape, arms[i]);
            }
            result[mask] = shape.optimize();
        }
        return result;
    }

    private static int connectionMask(BlockState state) {
        int mask = 0;
        for (int i = 0; i < SIDES.length; i++) {
            if (state.getValue(CONNECTIONS[i])) mask |= 1 << i;
        }
        return mask;
    }

    boolean hasConveyorEnd(BlockState state, Direction side) {
        if (design.fence || !side.getAxis().isHorizontal()) return false;
        int mask = connectionMask(state);
        return mask == 0 ? state.getValue(FACING).getAxis() == side.getAxis()
                : Integer.bitCount(mask) == 1 && state.getValue(connection(side.getOpposite()));
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        int mask = connectionMask(state);
        if (mask == 0) mask = state.getValue(FACING).getAxis() == Direction.Axis.Z ? 5 : 10;
        else if ((mask & (mask - 1)) == 0) mask |= (mask << 2 | mask >> 2) & 15;
        if (mask == 15 && state.getValue(FACING).getAxis() == Direction.Axis.X) return ROTATED_CROSS;
        return CONVEYOR_SHAPES[mask];
    }

    @Override public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return getShape(state, level, pos, context);
    }

    private static final class SafetyFence extends FactoryLineBlock {
        private static final BooleanProperty ABOVE = connection(Direction.UP);
        private static final BooleanProperty BELOW = connection(Direction.DOWN);
        private static final BooleanProperty GATE_TOP = BooleanProperty.create("gate_top");
        private static final VoxelShape[] FLOOR_SHAPES = fenceShapes(true);
        private static final VoxelShape[] STACKED_SHAPES = fenceShapes(false);
        private static final VoxelShape[] GATE_TOP_SHAPES = RestaurantKitchenBlock.rotations(Shapes.or(
                box(0, 0, 7.27, 1.44, 16, 8.73), box(14.56, 0, 7.27, 16, 16, 8.73),
                box(1.44, 0, 7.60, 14.56, 16, 8.40)));

        private SafetyFence(Properties properties) {
            super(Design.FENCE, properties);
            registerDefaultState(defaultBlockState().setValue(ABOVE, false).setValue(BELOW, false)
                    .setValue(GATE_TOP, false));
        }

        @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
            super.createBlockStateDefinition(builder);
            builder.add(ABOVE, BELOW, GATE_TOP);
        }

        @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
            BlockState state = super.getStateForPlacement(context);
            if (state == null) return null;
            BlockPos pos = context.getClickedPos();
            var level = context.getLevel();
            return state.setValue(ABOVE, level.hasChunkAt(pos.above()) && level.getBlockState(pos.above()).is(this))
                    .setValue(BELOW, isFenceSupport(level, pos.below()))
                    .setValue(GATE_TOP, level.hasChunkAt(pos.below())
                            && MachineSafetyGateBlock.supportsFence(level.getBlockState(pos.below())));
        }

        @Override public BlockState updateShape(BlockState state, Direction side, BlockState neighbor, LevelAccessor level,
                                                BlockPos pos, BlockPos neighborPos) {
            if (side == Direction.DOWN) {
                boolean overGate = MachineSafetyGateBlock.supportsFence(neighbor);
                BlockState updated = state.setValue(BELOW, neighbor.is(this) || overGate).setValue(GATE_TOP, overGate);
                return overGate ? updated.setValue(FACING, neighbor.getValue(FACING).getClockWise()) : updated;
            }
            return side == Direction.UP ? state.setValue(ABOVE, neighbor.is(this))
                    : super.updateShape(state, side, neighbor, level, pos, neighborPos);
        }

        @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
            if (state.getValue(GATE_TOP)) return GATE_TOP_SHAPES[state.getValue(FACING).getAxis() == Direction.Axis.X ? 0 : 1];
            int mask = connectionMask(state);
            if (mask == 0 && state.getValue(FACING).getAxis() == Direction.Axis.X) mask = 16;
            return (state.getValue(BELOW) ? STACKED_SHAPES : FLOOR_SHAPES)[mask];
        }

        private static VoxelShape[] fenceShapes(boolean floor) {
            VoxelShape post = box(7.28, 0, 7.28, 8.72, 16, 8.72);
            VoxelShape end = Shapes.or(box(7.60, 0, 1.36, 8.40, 16, 7.28),
                    box(7.28, 0, .18, 8.72, 16, 1.36));
            if (floor) {
                post = Shapes.or(post, box(6.57, 0, 6.77, 9.43, .45, 9.23));
                end = Shapes.or(end, box(6.57, 0, 0, 9.43, .45, 1.71));
            }
            VoxelShape[] arms = RestaurantKitchenBlock.rotations(box(7.60, 0, 0, 8.40, 16, 7.28));
            VoxelShape[] ends = RestaurantKitchenBlock.rotations(end);
            // Slots 0 and 16 represent the two axes of an isolated panel.
            VoxelShape[] result = new VoxelShape[17];
            for (int mask = 0; mask < result.length; mask++) {
                int connections = mask & 15;
                int span = connections == 0 ? mask == 0 ? 5 : 10 : connections;
                if (Integer.bitCount(connections) == 1) span |= (connections << 2 | connections >> 2) & 15;
                VoxelShape shape = post;
                for (int side = 0; side < SIDES.length; side++) {
                    int bit = 1 << side;
                    if ((span & bit) != 0) shape = Shapes.or(shape, (connections & bit) != 0 ? arms[side] : ends[side]);
                }
                result[mask] = shape.optimize();
            }
            return result;
        }
    }

    //? if >=1.21 {
    public static final MapCodec<FactoryLineBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            StringRepresentable.fromEnum(Design::values).fieldOf("design").forGetter((FactoryLineBlock block) -> block.design),
            propertiesCodec()).apply(instance, FactoryLineBlock::create));
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
