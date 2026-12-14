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
                box(7.25, 5.1, 6.55, 12.05, 12.55, 7)));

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
            case PRESS, ROBOT, CONSOLE, ELECTRICAL_PANEL -> new Expanded(design, properties);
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

    private static final class Expanded extends FactoryFixtureBlock {
        // Zero keeps the footprint and primary state of fixtures placed before the resize.
        private static final IntegerProperty PART = IntegerProperty.create("part", 0, 8);
        private static final BlockPos[] VERTICAL = {BlockPos.ZERO, new BlockPos(0, 1, 0)};
        private static final BlockPos[] OVER_CONVEYOR = {BlockPos.ZERO, new BlockPos(0, 1, 0), new BlockPos(0, 1, -1)};
        private static final BlockPos[] PRESS_CELLS = {
                BlockPos.ZERO, new BlockPos(1, 0, 0), new BlockPos(0, 0, 1), new BlockPos(1, 0, 1),
                new BlockPos(0, 1, 0), new BlockPos(1, 1, 0), new BlockPos(0, 1, 1), new BlockPos(1, 1, 1)
        };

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

        private final BlockPos[] cells;
        private final VoxelShape[][] shapes;

        private Expanded(Design design, Properties properties) {
            super(design, properties);
            cells = switch (design) {
                case PRESS -> PRESS_CELLS;
                case ROBOT -> OVER_CONVEYOR;
                default -> VERTICAL;
            };
            shapes = switch (design) {
                case PRESS -> PRESS;
                case ROBOT -> ROBOT;
                case ELECTRICAL_PANEL -> ELECTRICAL_PANEL;
                default -> CONSOLE;
            };
        }

        @Override protected void addPartProperties(StateDefinition.Builder<Block, BlockState> builder) {
            super.addPartProperties(builder);
            builder.add(PART);
        }

        private boolean expanded(BlockState state) {
            int value = state.getValue(PART);
            return value != 0 && value <= cells.length;
        }

        @Override protected int partCount(BlockState state) {
            return expanded(state) ? cells.length : super.partCount(state);
        }

        @Override protected int partIndex(BlockState state) {
            return expanded(state) ? state.getValue(PART) - 1 : super.partIndex(state);
        }

        @Override protected BlockState stateForPart(BlockState state, int index) {
            BlockState part = super.stateForPart(state, index);
            // Called by the base constructor while the layout is still being initialized.
            return state.getValue(PART) == 0 || !expanded(state) ? part : part.setValue(PART, index + 1);
        }

        @Override protected BlockState getPlacementState(BlockPlaceContext context) {
            return super.getPlacementState(context).setValue(PART, 1);
        }

        @Override protected BlockPos partOffset(BlockState state, int index) {
            if (!expanded(state)) return super.partOffset(state, index);
            BlockPos cell = cells[index];
            Direction front = state.getValue(FACING);
            return BlockPos.ZERO.relative(front.getClockWise(), cell.getX())
                    .relative(front.getOpposite(), cell.getZ()).above(cell.getY());
        }

        @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
            if (!expanded(state)) return super.canSurvive(state, level, pos);
            BlockPos floor = cells == OVER_CONVEYOR ? structureOrigin(state, pos).below()
                    : pos.below(cells[partIndex(state)].getY() + 1);
            return DecorationSupport.isPlaced(state, level, pos) || GymEquipmentBlock.supported(level, floor, Direction.UP);
        }

        @Override public BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
                                                LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
            if (!expanded(state)) return super.updateShape(state, side, neighbor, level, pos, neighborPos);
            BlockPos offset = neighborPos.subtract(structureOrigin(state, pos));
            for (int index = 0; index < cells.length; index++) {
                if (offset.equals(partOffset(state, index)) && neighbor != stateForPart(state, index)) {
                    return isRemovingLinkedStructure(state, level, pos) ? state : Blocks.AIR.defaultBlockState();
                }
            }
            return state;
        }

        @Override public BlockState mirror(BlockState state, Mirror mirror) {
            BlockState mirrored = super.mirror(state, mirror);
            return cells == PRESS_CELLS && expanded(state) && mirror != Mirror.NONE
                    ? stateForPart(mirrored, partIndex(state) ^ 1) : mirrored;
        }

        @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
            return expanded(state) ? shapes[partIndex(state)][RestaurantKitchenBlock.turn(state)]
                    : super.getShape(state, level, pos, context);
        }

        private static VoxelShape[][] sectionShapes(BlockPos[] cells, VoxelShape geometry) {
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

    //? if >=1.21 {
    public static final MapCodec<FactoryFixtureBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            StringRepresentable.fromEnum(Design::values).fieldOf("design").forGetter((FactoryFixtureBlock block) -> block.design),
            propertiesCodec()).apply(instance, FactoryFixtureBlock::create));
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
