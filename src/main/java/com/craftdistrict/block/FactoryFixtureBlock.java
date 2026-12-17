package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Locale;

/** Static fixtures that use the shared linked placement and removal lifecycle. */
public class FactoryFixtureBlock extends MultiBlockDecorationBlock {
    private static final double BIN_RIM = 11.75;

    public enum Design implements StringRepresentable {
        PRESS(
                Shapes.or(box(.65, 0, .8, 15.35, 3.45, 15.2), box(.95, 3.45, 2.22, 3.95, 16, 13.6),
                        box(12.05, 3.45, 2.22, 15.05, 16, 13.6), box(3.95, 10, 2.66, 12.05, 12.35, 13.2),
                        box(5.25, 12.35, 5.4, 10.75, 13.12, 10.6)),
                Shapes.or(box(.95, 0, 2.22, 3.95, 7.35, 13.6), box(12.05, 0, 2.22, 15.05, 7.35, 13.6),
                        box(.85, 7.35, .88, 15.15, 13.24, 14.75), box(5, 13.24, 5, 11, 15.5, 11.6),
                        box(5.1, 3, 5.45, 10.9, 4, 10.55), box(5.55, 4, 5.65, 10.45, 7.35, 10.35))),
        ROBOT(
                Shapes.or(box(1.25, 0, 1.25, 14.75, 1.35, 14.75), box(3.05, 1.35, 3.45, 12.95, 5.8, 13.35),
                        box(3.58, 5.8, 5, 12.42, 10.45, 12.25), box(5.7, 10.45, 7.7, 10.3, 13.2, 13.8),
                        box(5.88, 13.2, 9.28, 10.12, 16, 13.8)),
                Shapes.or(box(5.88, 0, 9.28, 10.12, 6.75, 13.8), box(4.4, 5.95, 8.15, 11.6, 11.7, 13.8),
                        box(5.8, 5, 3.7, 10.2, 10.4, 9.3), box(5.8, 1.7, 1.7, 10.2, 7, 5.2))),
        CONSOLE(Shapes.or(box(3.5, 0, 4, 12.5, 1.15, 12), box(6, 1.15, 6.9, 10, 12.1, 11),
                box(2.8, 10, 3.7, 13.2, 13.2, 7.8), box(2.8, 11.65, 7.8, 13.2, 15.45, 12.5))),
        BIN(Shapes.or(box(1, 0, 1.3, 15, 3.2, 14.7), box(1, 3.2, 2.15, 2.72, BIN_RIM, 14.7),
                box(13.28, 3.2, 2.15, 15, BIN_RIM, 14.7), box(2.72, 3.2, 13.32, 13.28, BIN_RIM, 14.7),
                box(2.45, 3.2, 1.59, 13.55, 5.875, 3.25), box(3.1, 3.2, 7.75, 12.75, 7.95, 12.85))),
        PUMP(Shapes.or(box(1.5, 0, 2.2, 14.5, 2.25, 13.8), box(0, 5.7, 5.7, 16, 10.3, 10.3),
                box(3.05, 2.25, 3.1, 10.65, 12.65, 12.9), box(10.65, 3.25, 4.15, 14.2, 11.5, 11.85))),
        COMPRESSOR(Shapes.or(box(2.1, 0, 3.05, 13.9, 1.85, 12.95),
                box(1.35, 1.85, 3.7, 14.65, 8.9, 12.3), box(9.5, 5.7, 5.7, 16, 10.3, 10.3),
                box(3.2, 8.9, 4.8, 12.6, 13.75, 11.2))),
        TANK(
                Shapes.or(box(2.1, 0, 2.75, 13.9, 2.5, 13.25), box(2.2, 2.5, 2.2, 13.8, 16, 13.8),
                        box(5.7, 5.7, 0, 10.3, 10.3, 2.2)),
                Shapes.or(box(2.2, 0, 2.2, 13.8, 11.3, 13.8), box(3.25, 11.3, 3.25, 12.75, 13.25, 12.75),
                        box(5.7, 13.25, 5.7, 10.3, 16, 10.3))),
        ELECTRICAL_PANEL(Shapes.or(box(2.75, 0, 6.25, 13.25, 1.3, 15.25), box(3.15, 1.3, 7, 12.85, 14.85, 15),
                box(7.25, 5.1, 6.55, 12.05, 12.55, 7))),
        PALLET_JACK(Shapes.or(box(4.1, .2, 4.15, 11.9, 5.2, 12.1), box(6.1, 5.2, 9, 9.9, 14, 14.2))),
        FORKLIFT(Shapes.or(box(.85, 0, 1, 15.15, 7.7, 15.45), box(1.15, 7.7, 2, 14.85, 16, 13.6))),
        PACKING_STATION(Shapes.or(box(.8, 11.35, 2, 16, 13.2, 14.6), box(1.6, 0, 2.75, 3.05, 11.35, 4.2),
                box(1.6, 0, 12.15, 3.05, 11.35, 13.6))),
        MAINTENANCE_BENCH(box(.75, 0, 1.75, 16, 16, 14.25)),
        TOOL_CABINET(box(.55, 0, 2.15, 16, 16, 13.80));

        private final VoxelShape[][] sections;
        Design(VoxelShape... shapes) {
            sections = new VoxelShape[shapes.length][];
            for (int part = 0; part < shapes.length; part++) sections[part] = RestaurantKitchenBlock.rotations(shapes[part]);
        }

        @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }
    }

    private final Design design;

    public FactoryFixtureBlock(Design design, Properties properties) {
        super(properties);
        this.design = design;
    }

    public static FactoryFixtureBlock create(Design design, Properties properties) {
        return switch (design) {
            case BIN -> new PartsBin(properties);
            case PRESS, ROBOT, CONSOLE, ELECTRICAL_PANEL, MAINTENANCE_BENCH, TOOL_CABINET -> new Expanded(design, properties);
            case PALLET_JACK -> new Shipping(design, properties);
            case PACKING_STATION -> new TallPackingStation(properties);
            case FORKLIFT -> new ExtendedForklift(properties);
            default -> new FactoryFixtureBlock(design, properties);
        };
    }

    boolean hasPipePort(BlockState state, Direction port) {
        Direction front = state.getValue(FACING);
        return switch (design) {
            case PUMP -> port.getAxis() == front.getClockWise().getAxis();
            case COMPRESSOR -> port == front.getClockWise();
            case TANK -> port == (state.getValue(PRIMARY) ? front : Direction.UP);
            default -> false;
        };
    }

    @Override protected int partCount() { return design.sections.length; }
    @Override protected Direction getExtensionDirection(BlockState state) { return Direction.UP; }

    @Override protected Direction getPlacementFacing(BlockPlaceContext context) {
        return design == Design.CONSOLE ? context.getHorizontalDirection() : super.getPlacementFacing(context);
    }

    @Override public void setPlacedBy(Level level, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (design == Design.TANK && !level.isClientSide && partIndex(state) == 0 && isStructureComplete(state, level, pos)) {
            BlockPos top = pos.above();
            // The linked upper part is placed without notifying an existing pipe above it.
            level.getBlockState(top).updateNeighbourShapes(level, top, Block.UPDATE_CLIENTS);
        }
    }

    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        if (DecorationSupport.isPlaced(state, level, pos)) return true;
        BlockPos floor = pos.below(partIndex(state) + 1);
        return (design == Design.BIN && level.hasChunkAt(floor) && level.getBlockState(floor).is(this))
                || GymEquipmentBlock.supported(level, floor, Direction.UP);
    }

    @Override public BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
                                            LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        boolean primary = state.getValue(PRIMARY);
        if (partCount() == 2 && side == (primary ? Direction.UP : Direction.DOWN)
                && neighbor != stateForPart(state, 1 - partIndex(state))
                && !isRemovingLinkedStructure(state, level, pos)) return Blocks.AIR.defaultBlockState();
        return super.updateShape(state, side, neighbor, level, pos, neighborPos);
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return design.sections[partCount() == 1 ? 0 : partIndex(state)][RestaurantKitchenBlock.turn(state)];
    }

    @Override public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return getShape(state, level, pos, context);
    }

    @Override public VoxelShape getBlockSupportShape(BlockState state, BlockGetter level, BlockPos pos) {
        VoxelShape shape = super.getBlockSupportShape(state, level, pos);
        return design == Design.TOOL_CABINET ? DecorationSupport.withTop(shape) : shape;
    }

    private static final class PartsBin extends FactoryFixtureBlock {
        private static final BooleanProperty STACKED = BooleanProperty.create("stacked");
        private static final VoxelShape[] STACKING_SHAPES = RestaurantKitchenBlock.rotations(Shapes.or(
                Design.BIN.sections[0][0],
                box(1.15, BIN_RIM, 2.2, 2.65, 16, 3.7), box(13.2, BIN_RIM, 2.2, 14.7, 16, 3.7),
                box(1.15, BIN_RIM, 13.1, 2.65, 16, 14.6), box(13.2, BIN_RIM, 13.1, 14.7, 16, 14.6)));

        private PartsBin(Properties properties) {
            super(Design.BIN, properties);
            registerDefaultState(defaultBlockState().setValue(STACKED, false));
        }

        @Override protected void addPartProperties(StateDefinition.Builder<Block, BlockState> builder) {
            super.addPartProperties(builder);
            builder.add(STACKED);
        }

        @Override protected BlockState getPlacementState(BlockPlaceContext context) {
            return super.getPlacementState(context).setValue(STACKED,
                    context.getLevel().getBlockState(context.getClickedPos().above()).is(this));
        }

        @Override public BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
                                                LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
            return side == Direction.UP ? state.setValue(STACKED, neighbor.is(this))
                    : super.updateShape(state, side, neighbor, level, pos, neighborPos);
        }

        @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
            return state.getValue(STACKED) ? STACKING_SHAPES[RestaurantKitchenBlock.turn(state)]
                    : super.getShape(state, level, pos, context);
        }
    }

    private static class Expanded extends FactoryFixtureBlock {
        // Zero keeps the footprint and primary state of fixtures placed before the resize.
        private static final IntegerProperty PART = IntegerProperty.create("part", 0, 8);
        private static final BlockPos[] VERTICAL = {BlockPos.ZERO, new BlockPos(0, 1, 0)};
        private static final BlockPos[] OVER_CONVEYOR = {BlockPos.ZERO, new BlockPos(0, 1, 0), new BlockPos(0, 1, -1)};
        private static final BlockPos[] PRESS_CELLS = {
                BlockPos.ZERO, new BlockPos(1, 0, 0), new BlockPos(0, 0, 1), new BlockPos(1, 0, 1),
                new BlockPos(0, 1, 0), new BlockPos(1, 1, 0), new BlockPos(0, 1, 1), new BlockPos(1, 1, 1)
        };
        private static final BlockPos[] FORKS = {BlockPos.ZERO, new BlockPos(0, 0, -1)};
        private static final BlockPos[] LIFT = {BlockPos.ZERO, new BlockPos(0, 0, -1), new BlockPos(0, 1, 0)};
        private static final BlockPos[] WORKTOP = {BlockPos.ZERO, new BlockPos(1, 0, 0)};
        private static final BlockPos[] MAINTENANCE_CELLS = {
                BlockPos.ZERO, new BlockPos(1, 0, 0), new BlockPos(0, 1, 0), new BlockPos(1, 1, 0)};
        private static final BlockPos[] CABINET_CELLS = {BlockPos.ZERO, new BlockPos(1, 0, 0)};

        private static final VoxelShape[][] PRESS = sectionShapes(PRESS_CELLS, Shapes.or(
                box(3.8, 0, 3.8, 28.2, 2.8, 28.2),
                box(4.6, 2.8, 6.05, 8.25, 25.6, 10.05), box(23.75, 2.8, 6.05, 27.4, 25.6, 10.05),
                box(4.6, 2.8, 22.15, 27.4, 25.6, 26),
                box(4.6, 2.8, 10.05, 8.25, 5.75, 22.15), box(23.75, 2.8, 10.05, 27.4, 5.75, 22.15),
                box(4.6, 13.35, 10.05, 8.25, 15.1, 22.15), box(23.75, 13.35, 10.05, 27.4, 15.1, 22.15),
                box(8.25, 13.7, 5.8, 23.75, 16, 24),
                box(11.95, 16, 10.7, 20.05, 17, 20.3), box(11.2, 21.1, 10.65, 20.8, 25.6, 21.35),
                box(4.3, 25.6, 4.48, 27.7, 30.35, 27.7), box(11.7, 30.35, 11.3, 20.3, 32, 21.25)));
        private static final VoxelShape[][] ROBOT = sectionShapes(OVER_CONVEYOR, Shapes.or(
                box(.85, 0, 1, 15.15, 1.5, 15), box(2.37, 1.5, 2.67, 13.63, 5.75, 13.93),
                box(2.81, 5.22, 5.15, 13.19, 12.38, 12.40),
                box(5.64, 9.7, 5.3, 11.86, 16.35, 11.65), box(5.64, 16.35, 7.2, 11.86, 22.5, 13.5),
                box(5.15, 22.5, 9.2, 11.85, 27.5, 14.9), box(4.41, 24.35, 8.73, 11.59, 30.45, 14.83),
                box(6.24, 24.62, -4.6, 9.76, 28.14, 11.1),
                box(5.99, 23.4, -6.33, 10.01, 27.66, -2.83),
                box(5.99, 20.55, -9.3, 10.01, 24.62, -5.2), box(5.68, 16.35, -9.9, 10.32, 21.47, -6.1)));
        private static final VoxelShape[][] CONSOLE = sectionShapes(VERTICAL, Shapes.or(
                box(3.5, 0, 4, 12.5, 1.15, 12), box(6, 1.15, 6.9, 10, 16.55, 11),
                box(2.8, 14.3, 3.7, 13.2, 17.55, 7.8), box(2.8, 16.05, 7.8, 13.2, 20, 12.05)));
        private static final VoxelShape[][] ELECTRICAL_PANEL = sectionShapes(VERTICAL, Shapes.or(
                box(0, 0, 6.25, 16, 1.3, 15.25), box(0, 1.3, 7, 16, 28, 15),
                box(12.8, 11.7, 6.55, 14.15, 14.6, 7), box(3, 3.55, 6.91, 5.8, 5.8, 7),
                box(.2, 4.9, 6.78, .92, 6.1, 7), box(.2, 23.35, 6.78, .92, 24.55, 7),
                box(6.05, 19.7, 6.92, 9.95, 23.6, 7), box(2.35, 24.9, 6.96, 13.65, 26.69, 7)));
        private static final VoxelShape[][] PALLET_JACK = sectionShapes(FORKS, Shapes.or(
                box(3.85, 1.25, -11.25, 6, 2.85, 8.7), box(10, 1.25, -11.25, 12.15, 2.85, 8.7),
                box(4.1, .2, 4.15, 11.9, 5.2, 12.1), box(6.1, 5.2, 9, 9.9, 14, 14.2)));
        private static final VoxelShape[][] FORKLIFT = sectionShapes(LIFT, Shapes.or(
                box(.85, 0, 1, 15.15, 7.7, 15.45), box(3.05, 1.3, -12.8, 5.75, 3.1, 2.7),
                box(10.25, 1.3, -12.8, 12.95, 3.1, 2.7), box(2.6, 2.2, .6, 4.2, 21.85, 2.15),
                box(11.8, 2.2, .6, 13.4, 21.85, 2.15), box(1.7, 4.7, .6, 14.3, 8.35, 2.15),
                box(2.15, 7.5, 4.12, 3.65, 20.1, 5.62), box(12.35, 7.5, 4.12, 13.85, 20.1, 5.62),
                box(2.15, 7.5, 12.15, 3.65, 20.1, 13.65), box(12.35, 7.5, 12.15, 13.85, 20.1, 13.65),
                box(1.7, 19.7, 3.6, 14.3, 21.05, 14.15), box(4.3, 6.25, 6.8, 12.2, 13.45, 12.85)));
        private static final VoxelShape[][] PACKING_STATION = sectionShapes(WORKTOP, Shapes.or(
                box(.8, 11.35, 2, 31.2, 13.2, 14.6), box(1.6, 0, 2.75, 3.05, 11.35, 4.2),
                box(1.6, 0, 12.15, 3.05, 11.35, 13.6), box(28.95, 0, 2.75, 30.4, 11.35, 4.2),
                box(28.95, 0, 12.15, 30.4, 11.35, 13.6), box(2, 3.05, 3.7, 30, 4.15, 12.9),
                box(3.1, 13.2, 6.3, 10.45, 15.9, 12.5), box(19, 13.2, 4.2, 29.8, 16, 12.7)));
        private static final VoxelShape[][] MAINTENANCE_BENCH = sectionShapes(MAINTENANCE_CELLS, Shapes.or(
                box(.75, 14.55, 1.75, 31.25, 16, 14.25),
                box(1.5, 0, 2.65, 3.40, 14.55, 4.60), box(28.60, 0, 2.65, 30.5, 14.55, 4.60),
                box(1.5, 0, 12.05, 3.40, 26.5, 14), box(28.6, 0, 12.05, 30.5, 26.5, 14),
                box(3.35, 4.4, 6.20, 28.65, 5.45, 13.20), box(2.8, 17.35, 11.28, 29.20, 26.2, 14),
                box(4.1, 16, 2.75, 11.2, 20.15, 8.42), box(13.1, 16, 5.18, 19.96, 17.53, 9.44),
                box(20.40, 16, 5.89, 27.68, 16.76, 10.74), box(9.79, 16, 9.57, 13.48, 18.12, 10.92)));
        private static final VoxelShape[][] TOOL_CABINET = sectionShapes(CABINET_CELLS, Shapes.or(
                box(.55, 14.20, 2.15, 31.45, 16, 13.80), box(1.73, 2.95, 2.52, 30.95, 14.20, 13.44),
                box(1.22, 0, 3.12, 5.55, 2.95, 12.91), box(26.45, 0, 3.12, 30.78, 2.95, 12.91),
                box(.05, 11.96, 3.19, 1.76, 13.38, 12.23)));

        private final BlockPos[] cells;
        private final VoxelShape[][] shapes;

        private Expanded(Design design, Properties properties) {
            super(design, properties);
            cells = switch (design) {
                case PRESS -> PRESS_CELLS;
                case ROBOT -> OVER_CONVEYOR;
                case PALLET_JACK -> FORKS;
                case FORKLIFT -> LIFT;
                case PACKING_STATION -> WORKTOP;
                case MAINTENANCE_BENCH -> MAINTENANCE_CELLS;
                case TOOL_CABINET -> CABINET_CELLS;
                default -> VERTICAL;
            };
            shapes = switch (design) {
                case PRESS -> PRESS;
                case ROBOT -> ROBOT;
                case ELECTRICAL_PANEL -> ELECTRICAL_PANEL;
                case PALLET_JACK -> PALLET_JACK;
                case FORKLIFT -> FORKLIFT;
                case PACKING_STATION -> PACKING_STATION;
                case MAINTENANCE_BENCH -> MAINTENANCE_BENCH;
                case TOOL_CABINET -> TOOL_CABINET;
                default -> CONSOLE;
            };
        }

        @Override protected void addPartProperties(StateDefinition.Builder<Block, BlockState> builder) {
            super.addPartProperties(builder);
            builder.add(partProperty());
        }

        protected IntegerProperty partProperty() { return PART; }

        protected final boolean expanded(BlockState state) {
            int value = state.getValue(partProperty());
            return value != 0 && value <= cells(state).length;
        }

        protected BlockPos[] cells(BlockState state) { return cells; }
        protected VoxelShape[][] shapes(BlockState state) { return shapes; }

        @Override protected int partCount(BlockState state) {
            return expanded(state) ? cells(state).length : super.partCount(state);
        }

        @Override protected int partIndex(BlockState state) {
            return expanded(state) ? state.getValue(partProperty()) - 1 : super.partIndex(state);
        }

        @Override protected BlockState stateForPart(BlockState state, int index) {
            BlockState part = super.stateForPart(state, index);
            // Called by the base constructor while the layout is still being initialized.
            return state.getValue(partProperty()) == 0 || !expanded(state) ? part : part.setValue(partProperty(), index + 1);
        }

        @Override protected BlockState getPlacementState(BlockPlaceContext context) {
            return super.getPlacementState(context).setValue(partProperty(), 1);
        }

        @Override protected BlockPos partOffset(BlockState state, int index) {
            if (!expanded(state)) return super.partOffset(state, index);
            BlockPos cell = cells(state)[index];
            Direction front = state.getValue(FACING);
            return BlockPos.ZERO.relative(front.getClockWise(), cell.getX())
                    .relative(front.getOpposite(), cell.getZ()).above(cell.getY());
        }

        @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
            if (!expanded(state)) return super.canSurvive(state, level, pos);
            BlockPos[] cells = cells(state);
            BlockPos floor = cells == OVER_CONVEYOR ? structureOrigin(state, pos).below()
                    : pos.below(cells[partIndex(state)].getY() + 1);
            return DecorationSupport.isPlaced(state, level, pos) || GymEquipmentBlock.supported(level, floor, Direction.UP);
        }

        @Override public BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
                                                LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
            if (!expanded(state)) return super.updateShape(state, side, neighbor, level, pos, neighborPos);
            BlockPos offset = neighborPos.subtract(structureOrigin(state, pos));
            for (int index = 0; index < cells(state).length; index++) {
                if (offset.equals(partOffset(state, index)) && neighbor != stateForPart(state, index)) {
                    return isRemovingLinkedStructure(state, level, pos) ? state : Blocks.AIR.defaultBlockState();
                }
            }
            return state;
        }

        @Override public BlockState mirror(BlockState state, Mirror mirror) {
            BlockState mirrored = super.mirror(state, mirror);
            return (cells == PRESS_CELLS || cells == MAINTENANCE_CELLS || cells == CABINET_CELLS)
                    && expanded(state) && mirror != Mirror.NONE
                    ? stateForPart(mirrored, partIndex(state) ^ 1) : mirrored;
        }

        @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
            return expanded(state) ? shapes(state)[partIndex(state)][RestaurantKitchenBlock.turn(state)]
                    : super.getShape(state, level, pos, context);
        }

        static VoxelShape[][] sectionShapes(BlockPos[] cells, VoxelShape geometry) {
            VoxelShape[][] sections = new VoxelShape[cells.length][];
            for (int index = 0; index < cells.length; index++) {
                BlockPos cell = cells[index];
                VoxelShape section = Shapes.join(geometry.move(-cell.getX(), -cell.getY(), -cell.getZ()),
                        Shapes.block(), BooleanOp.AND);
                sections[index] = RestaurantKitchenBlock.rotations(section);
            }
            return sections;
        }
    }

    private static class Shipping extends Expanded {
        // Previously placed fixtures retain their saved footprints until picked up and placed again.
        private static final BooleanProperty RESIZED = BooleanProperty.create("resized");
        private static final BlockPos[] JACK_CELLS = {BlockPos.ZERO, new BlockPos(0, 0, -1), new BlockPos(0, 1, 0)};
        private static final BlockPos[] LIFT_CELLS = {BlockPos.ZERO, new BlockPos(1, 0, 0), new BlockPos(0, 0, 1),
                new BlockPos(1, 0, 1), new BlockPos(0, 0, -1), new BlockPos(1, 0, -1),
                new BlockPos(0, 1, 0), new BlockPos(1, 1, 0)};
        private static final BlockPos[] BENCH_CELLS = {BlockPos.ZERO, new BlockPos(1, 0, 0), new BlockPos(0, 1, 0), new BlockPos(1, 1, 0)};

        private static final VoxelShape[][] JACK = sectionShapes(JACK_CELLS, Shapes.or(
                box(2.6, 1.08, -15.4, 5.85, 2.62, 8.85), box(10.15, 1.08, -15.4, 13.4, 2.62, 8.85),
                box(2.75, 0, -13.95, 5.7, 1.48, -10.55), box(10.3, 0, -13.95, 13.25, 1.48, -10.55),
                box(2.73, 1.1, 6.05, 13.27, 6.57, 10.94), box(5.1, 0, 10.39, 10.9, 6.9, 14.43),
                box(7.54, 6.48, 11.53, 8.46, 21.85, 12.51), box(5.62, 17.78, 11.46, 10.38, 22.04, 12.65)));
        private static final VoxelShape[][] LIFT = sectionShapes(LIFT_CELLS, Shapes.or(
                box(2.1, 0, 2.6, 29.9, 11.6, 31.1), box(1.05, 0, 1.8, 30.95, 8.3, 10.4),
                box(1.9, 0, 21.1, 30.1, 6.4, 27.9), box(5.7, 1.75, -15.25, 9.4, 4, 3.4),
                box(22.6, 1.75, -15.25, 26.3, 4, 3.4), box(4.6, 2.8, .62, 6.85, 31.85, 3.05),
                box(25.15, 2.8, .62, 27.4, 31.85, 3.05), box(3.8, 5.5, .38, 28.2, 10.3, 3.05),
                box(6.85, 30.08, .7, 25.15, 31.85, 3.05),
                box(3.05, 11.25, 5, 5.1, 29.14, 7.05), box(26.9, 11.25, 5, 28.95, 29.14, 7.05),
                box(3.05, 11.25, 13.3, 5.1, 29.14, 15.35), box(26.9, 11.25, 13.3, 28.95, 29.14, 15.35),
                box(2.6, 28.45, 4.5, 29.4, 30, 15.78), box(10.4, 10.7, 8.2, 22.95, 20.75, 14.5),
                box(24.65, 30, 10.8, 27.4, 31.65, 13.45)));
        private static final VoxelShape[][] BENCH = sectionShapes(BENCH_CELLS, Shapes.or(
                box(.65, 14.55, 1.15, 31.35, 16, 15.25), box(1.45, 0, 1.95, 3, 14.55, 3.5),
                box(29, 0, 1.95, 30.55, 14.55, 3.5), box(1.45, 0, 13.25, 3, 28.15, 14.8),
                box(29, 0, 13.25, 30.55, 28.15, 14.8), box(2.35, 3.58, 3.05, 29.65, 10.9, 14.16),
                box(1.57, 3.58, 3.35, 3.05, 10.9, 13.38), box(28.95, 3.58, 3.35, 30.43, 10.9, 13.38),
                box(3, 17.25, 8.05, 29, 22.05, 13.65), box(2.6, 22.15, 13.4, 29.4, 27, 14.82),
                box(2, 27.65, 6.4, 30, 28.35, 14.85), box(3.1, 28.35, 7.4, 28.9, 31.9, 11.6)));

        private final BlockPos[] revisedCells;
        private final VoxelShape[][] revisedShapes;

        private Shipping(Design design, Properties properties) {
            super(design, properties);
            registerDefaultState(defaultBlockState().setValue(RESIZED, false));
            revisedCells = switch (design) {
                case PALLET_JACK -> JACK_CELLS;
                case FORKLIFT -> LIFT_CELLS;
                case PACKING_STATION -> BENCH_CELLS;
                default -> throw new IllegalArgumentException("Unsupported shipping fixture " + design);
            };
            revisedShapes = switch (design) {
                case PALLET_JACK -> JACK;
                case FORKLIFT -> LIFT;
                case PACKING_STATION -> BENCH;
                default -> throw new IllegalArgumentException("Unsupported shipping fixture " + design);
            };
        }

        @Override protected void addPartProperties(StateDefinition.Builder<Block, BlockState> builder) {
            super.addPartProperties(builder);
            builder.add(RESIZED);
        }

        @Override protected BlockState getPlacementState(BlockPlaceContext context) {
            return super.getPlacementState(context).setValue(RESIZED, true);
        }

        @Override protected BlockPos[] cells(BlockState state) { return state.getValue(RESIZED) ? revisedCells : super.cells(state); }
        @Override protected VoxelShape[][] shapes(BlockState state) { return state.getValue(RESIZED) ? revisedShapes : super.shapes(state); }

        @Override public BlockState mirror(BlockState state, Mirror mirror) {
            BlockState mirrored = super.mirror(state, mirror);
            return mirror != Mirror.NONE && cells(state) != JACK_CELLS && usesWideLayout(state) && expanded(state)
                    ? stateForPart(mirrored, partIndex(state) ^ 1) : mirrored;
        }

        protected boolean usesWideLayout(BlockState state) { return state.getValue(RESIZED); }
    }

    private static final class ExtendedForklift extends Shipping {
        private static final IntegerProperty LIFT_PART = IntegerProperty.create("part", 0, 12);
        private static final BooleanProperty EXTENDED = BooleanProperty.create("extended");
        private static final BlockPos[] CELLS = {BlockPos.ZERO, new BlockPos(1, 0, 0), new BlockPos(0, 0, 1),
                new BlockPos(1, 0, 1), new BlockPos(0, 0, -1), new BlockPos(1, 0, -1),
                new BlockPos(0, 1, 0), new BlockPos(1, 1, 0), new BlockPos(0, 0, -2), new BlockPos(1, 0, -2),
                new BlockPos(0, 1, 1), new BlockPos(1, 1, 1)};
        private static final VoxelShape[][] SHAPES = sectionShapes(CELLS, Shapes.or(
                box(2.08, 3.42, 2.5, 29.92, 9.41, 31.29), box(1.02, 0, 1.26, 30.98, 9.65, 11.94),
                box(1.55, 0, 20.97, 30.49, 7.42, 29.69), box(3.81, 7.6, 14.3, 28.19, 14.32, 30.88),
                box(5.7, 1.75, -23.25, 9.4, 3.38, 1.60), box(22.6, 1.75, -23.25, 26.3, 3.38, 1.60),
                box(3.89, 3.19, .73, 6.82, 31.85, 3.35), box(25.18, 3.19, .73, 28.11, 31.85, 3.35),
                box(3.37, 3.92, .07, 4.40, 19.43, .91), box(27.6, 3.92, .07, 28.63, 19.43, .91),
                box(4.07, 9.27, .09, 27.93, 10.83, 1.23), box(4.4, 18.47, .11, 27.6, 19.43, .88),
                box(6.82, 30.08, 1.04, 25.18, 31.24, 3.09),
                box(3.36, 9.38, 6.19, 5.61, 28.95, 9.53), box(26.39, 9.38, 6.19, 28.64, 28.95, 9.53),
                box(3.36, 12.9, 22.17, 5.61, 29.54, 23.94), box(26.39, 12.9, 22.17, 28.64, 29.54, 23.94),
                box(3.09, 28.95, 8.72, 28.91, 30.23, 24.4), box(10.5, 9.41, 7.26, 22.28, 18.52, 13.55),
                box(10.3, 14.32, 16.65, 21.7, 21.8, 23.81), box(26.49, 30.21, 21.17, 28.77, 31.67, 23.22)));

        private ExtendedForklift(Properties properties) {
            super(Design.FORKLIFT, properties);
            registerDefaultState(defaultBlockState().setValue(EXTENDED, false));
        }

        @Override protected IntegerProperty partProperty() { return LIFT_PART; }

        @Override protected void addPartProperties(StateDefinition.Builder<Block, BlockState> builder) {
            super.addPartProperties(builder);
            builder.add(EXTENDED);
        }

        @Override protected BlockState getPlacementState(BlockPlaceContext context) {
            return super.getPlacementState(context).setValue(EXTENDED, true);
        }

        @Override protected BlockPos[] cells(BlockState state) { return state.getValue(EXTENDED) ? CELLS : super.cells(state); }
        @Override protected VoxelShape[][] shapes(BlockState state) { return state.getValue(EXTENDED) ? SHAPES : super.shapes(state); }
        @Override protected boolean usesWideLayout(BlockState state) {
            return state.getValue(EXTENDED) || super.usesWideLayout(state);
        }
    }

    private static final class TallPackingStation extends Shipping {
        private static final BooleanProperty TALL = BooleanProperty.create("tall");
        private static final BlockPos[] CELLS = {BlockPos.ZERO, new BlockPos(1, 0, 0),
                new BlockPos(0, 1, 0), new BlockPos(1, 1, 0), new BlockPos(0, 2, 0), new BlockPos(1, 2, 0)};
        private static final VoxelShape[][] SHAPES = sectionShapes(CELLS, Shapes.or(
                box(.65, 14.43, 1.12, 31.35, 16, 15.25), box(1.28, 0, 1.77, 3.17, 14.55, 3.68),
                box(28.83, 0, 1.77, 30.72, 14.55, 3.68), box(1.28, 0, 13.07, 3.17, 34.74, 14.98),
                box(28.83, 0, 13.07, 30.72, 34.74, 14.98), box(1.71, 3.58, 3.05, 30.29, 10.91, 14.16),
                box(5.1, 16, 6.93, 26.9, 18.35, 10.6), box(2.17, 17.71, 9.54, 29.83, 21.27, 13.67),
                box(2.35, 25.72, 10.38, 29.65, 28.72, 14.8), box(1.96, 34.33, 5.18, 30.04, 35.38, 14.87),
                box(2.61, 34.89, 5.5, 29.69, 39.14, 11.39)));

        private TallPackingStation(Properties properties) {
            super(Design.PACKING_STATION, properties);
            registerDefaultState(defaultBlockState().setValue(TALL, false));
        }

        @Override protected void addPartProperties(StateDefinition.Builder<Block, BlockState> builder) {
            super.addPartProperties(builder);
            builder.add(TALL);
        }

        @Override protected BlockState getPlacementState(BlockPlaceContext context) {
            return super.getPlacementState(context).setValue(TALL, true);
        }

        @Override protected BlockPos[] cells(BlockState state) { return state.getValue(TALL) ? CELLS : super.cells(state); }
        @Override protected VoxelShape[][] shapes(BlockState state) { return state.getValue(TALL) ? SHAPES : super.shapes(state); }
        @Override protected boolean usesWideLayout(BlockState state) {
            return state.getValue(TALL) || super.usesWideLayout(state);
        }
    }

    //? if >=1.21 {
    public static final MapCodec<FactoryFixtureBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            StringRepresentable.fromEnum(Design::values).fieldOf("design").forGetter((FactoryFixtureBlock block) -> block.design),
            propertiesCodec()).apply(instance, FactoryFixtureBlock::create));
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
