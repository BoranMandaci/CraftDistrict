package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.function.UnaryOperator;

import static net.minecraft.world.level.block.PipeBlock.PROPERTY_BY_DIRECTION;

/** Static pipework with six-way decorative connections and no fluid simulation. */
public final class IndustrialPipeBlock extends Block {
    private static final Direction[] SIDES = Direction.values();
    private static final EnumProperty<Direction.Axis> AXIS = BlockStateProperties.AXIS;
    private static final BooleanProperty[] PORT_PROPERTIES = new BooleanProperty[SIDES.length];
    private static final int[] AXIS_PORTS = new int[Direction.Axis.values().length];
    static {
        for (Direction side : SIDES) PORT_PROPERTIES[side.ordinal()] = PROPERTY_BY_DIRECTION.get(side);
        for (Direction.Axis axis : Direction.Axis.values()) {
            Direction side = Direction.fromAxisAndDirection(axis, Direction.AxisDirection.POSITIVE);
            AXIS_PORTS[axis.ordinal()] = 1 << side.ordinal() | 1 << side.getOpposite().ordinal();
        }
    }
    private static final VoxelShape[][] SHAPES = buildShapes();

    public IndustrialPipeBlock(Properties properties) {
        super(properties);
        BlockState state = defaultBlockState().setValue(AXIS, Direction.Axis.Y).setValue(PipeMount.PROPERTY, PipeMount.NONE);
        for (var property : PROPERTY_BY_DIRECTION.values()) state = state.setValue(property, false);
        registerDefaultState(state);
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(AXIS, PipeMount.PROPERTY);
        for (Direction side : SIDES) builder.add(PROPERTY_BY_DIRECTION.get(side));
    }

    @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
        var level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockState state = defaultBlockState().setValue(AXIS, context.getClickedFace().getAxis());
        for (Direction side : SIDES) {
            BlockPos other = pos.relative(side);
            state = state.setValue(PROPERTY_BY_DIRECTION.get(side),
                    level.hasChunkAt(other) && connects(level.getBlockState(other), side.getOpposite()));
        }
        return withMount(state, level, pos, null, null);
    }

    @Override public BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
                                            LevelAccessor level, BlockPos pos, BlockPos otherPos) {
        return withMount(state.setValue(PROPERTY_BY_DIRECTION.get(side), connects(neighbor, side.getOpposite())),
                level, pos, side, neighbor);
    }

    private boolean connects(BlockState neighbor, Direction port) {
        return neighbor.is(this)
                || neighbor.getBlock() instanceof Fitting && neighbor.getValue(AXIS) == port.getAxis()
                || neighbor.getBlock() instanceof FactoryFixtureBlock fixture && fixture.hasPipePort(neighbor, port);
    }

    @Override public BlockState rotate(BlockState state, Rotation rotation) {
        return transform(state, rotation::rotate);
    }

    @Override public BlockState mirror(BlockState state, Mirror mirror) {
        return transform(state, mirror::mirror);
    }

    private static BlockState transform(BlockState state, UnaryOperator<Direction> transform) {
        Direction axis = Direction.fromAxisAndDirection(state.getValue(AXIS), Direction.AxisDirection.POSITIVE);
        BlockState result = state.setValue(AXIS, transform.apply(axis).getAxis());
        for (Direction side : SIDES) {
            result = result.setValue(PROPERTY_BY_DIRECTION.get(transform.apply(side)),
                    state.getValue(PROPERTY_BY_DIRECTION.get(side)));
        }
        return PipeMount.rotate(state, result, transform);
    }

    private static int ports(Direction.Axis axis) {
        return AXIS_PORTS[axis.ordinal()];
    }

    private static int pipePorts(BlockState state) {
        int mask = 0;
        for (int i = 0; i < PORT_PROPERTIES.length; i++) {
            if (state.getValue(PORT_PROPERTIES[i])) mask |= 1 << i;
        }
        if (mask == 0) {
            return ports(state.getValue(AXIS));
        } else if (Integer.bitCount(mask) == 1) {
            mask |= 1 << SIDES[Integer.numberOfTrailingZeros(mask)].getOpposite().ordinal();
        }
        return mask;
    }

    private static BlockState withMount(BlockState state, LevelReader level, BlockPos pos,
                                        Direction changed, BlockState neighbor) {
        int ports = state.getBlock() instanceof IndustrialPipeBlock ? pipePorts(state) : ports(state.getValue(AXIS));
        return state.setValue(PipeMount.PROPERTY, PipeMount.choose(state, level, pos, ports, changed, neighbor));
    }

    public static InteractionResult toggleSupport(BlockState state, Level level, BlockPos pos, Player player) {
        if (!player.mayBuild() || player.isSpectator()) return InteractionResult.PASS;
        BlockState changed = toggledSupport(state, level, pos);
        if (changed == state) return InteractionResult.PASS;
        if (!level.isClientSide && !level.setBlock(pos, changed, Block.UPDATE_CLIENTS)) return InteractionResult.PASS;
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    static BlockState toggledSupport(BlockState state, LevelReader level, BlockPos pos) {
        PipeMount current = state.getValue(PipeMount.PROPERTY);
        if (current != PipeMount.NONE && current != PipeMount.OFF) return state.setValue(PipeMount.PROPERTY, PipeMount.OFF);
        BlockState mounted = withMount(state.setValue(PipeMount.PROPERTY, PipeMount.NONE), level, pos, null, null);
        return mounted.getValue(PipeMount.PROPERTY) == PipeMount.NONE ? state : mounted;
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES[pipePorts(state)][state.getValue(PipeMount.PROPERTY).ordinal()];
    }

    @Override public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return getShape(state, level, pos, context);
    }

    private static VoxelShape[][] buildShapes() {
        VoxelShape[] arms = {
                Shapes.or(box(6, 0, 6, 10, 6, 10), box(5.7, 0, 5.7, 10.3, 1.35, 10.3)),
                Shapes.or(box(6, 10, 6, 10, 16, 10), box(5.7, 14.65, 5.7, 10.3, 16, 10.3)),
                Shapes.or(box(6, 6, 0, 10, 10, 6), box(5.7, 5.7, 0, 10.3, 10.3, 1.35)),
                Shapes.or(box(6, 6, 10, 10, 10, 16), box(5.7, 5.7, 14.65, 10.3, 10.3, 16)),
                Shapes.or(box(0, 6, 6, 6, 10, 10), box(0, 5.7, 5.7, 1.35, 10.3, 10.3)),
                Shapes.or(box(10, 6, 6, 16, 10, 10), box(14.65, 5.7, 5.7, 16, 10.3, 10.3))
        };
        PipeMount[] mounts = PipeMount.values();
        VoxelShape[] bracketShapes = new VoxelShape[mounts.length];
        for (PipeMount mount : mounts) bracketShapes[mount.ordinal()] = mount.shape(null, null);
        VoxelShape[][] shapes = new VoxelShape[1 << SIDES.length][];
        for (int mask = 0; mask < shapes.length; mask++) {
            // Isolated sections and one-neighbor ends resolve to two ports in pipePorts.
            if (Integer.bitCount(mask) < 2) continue;
            shapes[mask] = new VoxelShape[mounts.length];
            VoxelShape shape = box(5.7, 5.7, 5.7, 10.3, 10.3, 10.3);
            for (Direction side : SIDES) {
                if ((mask & (1 << side.ordinal())) != 0) shape = Shapes.or(shape, arms[side.ordinal()]);
            }
            VoxelShape unmounted = shape.optimize();
            for (PipeMount mount : mounts) {
                int index = mount.ordinal();
                VoxelShape bracket = bracketShapes[index];
                shapes[mask][index] = bracket.isEmpty() ? unmounted : Shapes.or(shape, bracket).optimize();
            }
        }
        return shapes;
    }

    //? if >=1.21 {
    private static final MapCodec<IndustrialPipeBlock> CODEC = simpleCodec(IndustrialPipeBlock::new);
    @Override protected MapCodec<IndustrialPipeBlock> codec() { return CODEC; }
    //?}

    public static class Fitting extends RotatedPillarBlock {
        private static final VoxelShape HORIZONTAL_TUBE = box(0, 5.7, 5.7, 16, 10.3, 10.3);
        private static final VoxelShape VERTICAL_TUBE = box(5.7, 0, 5.7, 10.3, 16, 10.3);
        private static final VoxelShape[] HORIZONTAL_VALVE = RestaurantKitchenBlock.rotations(Shapes.or(
                HORIZONTAL_TUBE, box(4.15, 4.75, 4.75, 11.85, 11.25, 11.25),
                box(6.4, 11.25, 6.4, 9.6, 13.35, 9.6), box(4.23, 13.35, 4.23, 11.77, 14.45, 11.77)));
        private static final VoxelShape VERTICAL_VALVE = Shapes.or(VERTICAL_TUBE,
                box(4.75, 4.15, 4.75, 11.25, 11.85, 11.25), box(6.4, 6.4, 2.65, 9.6, 9.6, 4.75),
                box(4.23, 4.23, 1.53, 11.77, 11.77, 2.65)).optimize();
        private static final VoxelShape[][] VALVE_SHAPES = {
                mountShapes(Direction.Axis.X, HORIZONTAL_VALVE[0], null),
                mountShapes(Direction.Axis.Y, VERTICAL_VALVE, Direction.NORTH),
                mountShapes(Direction.Axis.Z, HORIZONTAL_VALVE[1], null)
        };

        public Fitting(Properties properties) {
            super(properties);
            registerDefaultState(defaultBlockState().setValue(AXIS, Direction.Axis.X).setValue(PipeMount.PROPERTY, PipeMount.NONE));
        }

        @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
            super.createBlockStateDefinition(builder);
            builder.add(PipeMount.PROPERTY);
        }

        @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
            return withMount(super.getStateForPlacement(context), context.getLevel(), context.getClickedPos(), null, null);
        }

        @Override public BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
                                                LevelAccessor level, BlockPos pos, BlockPos otherPos) {
            return withMount(state, level, pos, side, neighbor);
        }

        @Override public BlockState rotate(BlockState state, Rotation rotation) {
            return PipeMount.rotate(state, super.rotate(state, rotation), rotation::rotate);
        }

        @Override public BlockState mirror(BlockState state, Mirror mirror) {
            return PipeMount.rotate(state, state, mirror::mirror);
        }

        static VoxelShape[] mountShapes(Direction.Axis axis, VoxelShape base, Direction fittingFront) {
            PipeMount[] mounts = PipeMount.values();
            VoxelShape[] shapes = new VoxelShape[mounts.length];
            VoxelShape unmounted = base.optimize();
            for (PipeMount mount : mounts) {
                VoxelShape bracket = mount.shape(axis, fittingFront);
                shapes[mount.ordinal()] = bracket.isEmpty() ? unmounted : Shapes.or(base, bracket).optimize();
            }
            return shapes;
        }

        @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
            return VALVE_SHAPES[state.getValue(AXIS).ordinal()][state.getValue(PipeMount.PROPERTY).ordinal()];
        }

        @Override public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
            return getShape(state, level, pos, context);
        }

        //? if >=1.21 {
        private static final MapCodec<Fitting> CODEC = simpleCodec(Fitting::new);
        @Override public MapCodec<? extends Fitting> codec() { return CODEC; }
        //?}
    }

    public static final class Gauge extends Fitting {
        private static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;
        private static final VoxelShape[] HORIZONTAL_GAUGE = RestaurantKitchenBlock.rotations(Shapes.or(
                box(7.02, 9.56, 7.02, 8.98, 10.25, 8.98),
                box(4.85, 9.47, 6.7, 11.15, 15.77, 9.3)));
        private static final VoxelShape[] VERTICAL_GAUGE = RestaurantKitchenBlock.rotations(Shapes.or(
                box(6.57, 6.57, 4.38, 9.43, 9.43, 6.55),
                box(4.85, 4.85, 3.2, 11.15, 11.15, 5.83)));
        private static final VoxelShape[][][] GAUGE_SHAPES = gaugeShapes();

        public Gauge(Properties properties) {
            super(properties);
            registerDefaultState(defaultBlockState().setValue(FACING, Direction.NORTH));
        }

        @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
            super.createBlockStateDefinition(builder);
            builder.add(FACING);
        }

        @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
            var level = context.getLevel();
            BlockPos pos = context.getClickedPos();
            Direction clicked = context.getClickedFace();
            BlockPos attached = pos.relative(clicked.getOpposite());
            BlockState neighbor = level.getBlockState(attached);
            Direction.Axis axis = clicked.getAxis();
            if (neighbor.getBlock() instanceof IndustrialPipeBlock || neighbor.getBlock() instanceof Fitting) {
                if (!inlinePort(neighbor, clicked)) return null;
            } else if (!adjacentPort(level, pos, axis)) {
                for (Direction.Axis candidate : Direction.Axis.values()) {
                    if (adjacentPort(level, pos, candidate)) {
                        axis = candidate;
                        break;
                    }
                }
            }
            Direction facing = axis == Direction.Axis.Y ? Direction.NORTH
                    : parallelFacing(axis, context.getHorizontalDirection().getOpposite());
            return withMount(defaultBlockState().setValue(AXIS, axis).setValue(FACING, facing), level, pos, null, null);
        }

        private static boolean adjacentPort(LevelReader level, BlockPos pos, Direction.Axis axis) {
            Direction end = Direction.fromAxisAndDirection(axis, Direction.AxisDirection.POSITIVE);
            return portAt(level, pos, end) || portAt(level, pos, end.getOpposite());
        }

        private static boolean portAt(LevelReader level, BlockPos pos, Direction end) {
            BlockPos adjacent = pos.relative(end);
            return level.hasChunkAt(adjacent) && inlinePort(level.getBlockState(adjacent), end.getOpposite());
        }

        private static boolean inlinePort(BlockState state, Direction port) {
            if (state.getBlock() instanceof IndustrialPipeBlock) return (pipePorts(state) & 1 << port.ordinal()) != 0;
            if (state.getBlock() instanceof Fitting) return state.getValue(AXIS) == port.getAxis();
            return state.getBlock() instanceof FactoryFixtureBlock fixture && fixture.hasPipePort(state, port);
        }

        private static Direction parallelFacing(Direction.Axis axis, Direction facing) {
            if (facing.getAxis() != axis) return facing;
            return axis == Direction.Axis.X ? Direction.NORTH : Direction.EAST;
        }

        private static VoxelShape[][][] gaugeShapes() {
            VoxelShape[][][] shapes = new VoxelShape[Direction.Axis.values().length][4][];
            VoxelShape crossTube = RestaurantKitchenBlock.rotations(Fitting.HORIZONTAL_TUBE)[1];
            for (int turn = 0; turn < 4; turn++) {
                Direction face = Direction.from2DDataValue((turn + 2) & 3);
                // Horizontal gauges normalize parallel facings before selecting a cached shape.
                if (face.getAxis() != Direction.Axis.X)
                    shapes[Direction.Axis.X.ordinal()][turn] = mountShapes(Direction.Axis.X, Shapes.or(Fitting.HORIZONTAL_TUBE, HORIZONTAL_GAUGE[turn]), null);
                shapes[Direction.Axis.Y.ordinal()][turn] = mountShapes(Direction.Axis.Y, Shapes.or(Fitting.VERTICAL_TUBE, VERTICAL_GAUGE[turn]), face);
                if (face.getAxis() != Direction.Axis.Z)
                    shapes[Direction.Axis.Z.ordinal()][turn] = mountShapes(Direction.Axis.Z, Shapes.or(crossTube, HORIZONTAL_GAUGE[turn]), null);
            }
            return shapes;
        }

        @Override public BlockState rotate(BlockState state, Rotation rotation) {
            return super.rotate(state, rotation).setValue(FACING, rotation.rotate(parallelFacing(state.getValue(AXIS), state.getValue(FACING))));
        }

        @Override public BlockState mirror(BlockState state, Mirror mirror) {
            return super.mirror(state, mirror).setValue(FACING, mirror.mirror(parallelFacing(state.getValue(AXIS), state.getValue(FACING))));
        }

        @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
            Direction.Axis axis = state.getValue(AXIS);
            int turn = (parallelFacing(axis, state.getValue(FACING)).get2DDataValue() + 2) & 3;
            return GAUGE_SHAPES[axis.ordinal()][turn][state.getValue(PipeMount.PROPERTY).ordinal()];
        }

        //? if >=1.21 {
        private static final MapCodec<Gauge> CODEC = simpleCodec(Gauge::new);
        @Override public MapCodec<Gauge> codec() { return CODEC; }
        //?}
    }
}
