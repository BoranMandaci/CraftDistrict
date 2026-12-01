package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Office furniture uses the existing atomic placement/removal and one-drop lifecycle. */
public class OfficeFurnitureBlock extends MultiBlockDecorationBlock {
    public enum Design implements StringRepresentable {
        WORKSTATION(2, false), EXECUTIVE(3, false), RECEPTION(3, false),
        SCREEN(2, false), WHITEBOARD(2, true), SERVER_RACK(2, true), WATER_COOLER(2, true),
        TURNSTILE(2, false), MAIL_SORTER(2, true), VENDING(2, true), COAT_RACK(2, true),
        RECYCLING(2, false), SUPPLY_CABINET(2, true), CLASSIC_COLA_VENDING_MACHINE(2, true), SODA_VENDING_MACHINE(2, true);
        final int parts;
        final boolean vertical;
        Design(int parts, boolean vertical) { this.parts = parts; this.vertical = vertical; }
        @Override public String getSerializedName() { return name().toLowerCase(java.util.Locale.ROOT); }
    }

    public static final IntegerProperty PART = IntegerProperty.create("part", 0, 2);
    //? if >=1.21 {
    public static final MapCodec<OfficeFurnitureBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            StringRepresentable.fromEnum(Design::values).fieldOf("design").forGetter((OfficeFurnitureBlock b) -> b.design),
            propertiesCodec()).apply(instance, OfficeFurnitureBlock::new));
    //?}
    private static final VoxelShape[][][] SHAPES = buildShapes();
    protected final Design design;

    public OfficeFurnitureBlock(Design design, Properties properties) { super(properties); this.design = design; }

    @Override protected void addPartProperties(StateDefinition.Builder<Block, BlockState> builder) {
        super.addPartProperties(builder); builder.add(PART);
    }
    @Override protected int partCount() { return design.parts; }
    @Override protected int partIndex(BlockState state) { return state.getValue(PART); }
    @Override protected BlockState stateForPart(BlockState state, int index) {
        return state.setValue(PRIMARY, index == 0).setValue(PART, index);
    }
    @Override protected Direction getExtensionDirection(BlockState state) {
        return design.vertical ? Direction.UP : state.getValue(FACING).getClockWise();
    }
    @Override protected Direction getPlacementFacing(BlockPlaceContext context) {
        if (design != Design.SCREEN) return super.getPlacementFacing(context);
        Direction side = context.getClickedFace();
        return side.getAxis().isHorizontal() ? side : null;
    }
    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        if (state.getValue(PART) >= design.parts) return false;
        if (DecorationSupport.isPlaced(state, level, pos)) return true;
        if (design == Design.SCREEN) {
            Direction facing = state.getValue(FACING);
            BlockPos wall = pos.relative(facing.getOpposite());
            return level.getBlockState(wall).isFaceSturdy(level, wall, facing);
        }
        BlockPos floor = (design.vertical ? structureOrigin(state, pos) : pos).below();
        return level.getBlockState(floor).isFaceSturdy(level, floor, Direction.UP);
    }
    @Override public BlockState updateShape(BlockState state, Direction side, BlockState other,
                                            LevelAccessor level, BlockPos pos, BlockPos otherPos) {
        if (isRemovingLinkedStructure(state, level, pos)) return state;
        Direction support = design == Design.SCREEN ? state.getValue(FACING).getOpposite() : Direction.DOWN;
        if (side == support && !canSurvive(state, level, pos)) return Blocks.AIR.defaultBlockState();
        BlockPos origin = structureOrigin(state, pos);
        for (int i = 0; i < design.parts; i++) {
            if (i != partIndex(state) && otherPos.equals(origin.offset(partOffset(state, i)))
                    && other != stateForPart(state, i)) return Blocks.AIR.defaultBlockState();
        }
        return state;
    }
    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES[design.ordinal()][Math.min(state.getValue(PART), design.parts - 1)][RestaurantKitchenBlock.turn(state)];
    }
    @Override public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return getShape(state, level, pos, context);
    }
    @Override public VoxelShape getBlockSupportShape(BlockState state, BlockGetter level, BlockPos pos) {
        VoxelShape support = super.getBlockSupportShape(state, level, pos);
        return (design == Design.VENDING || design == Design.CLASSIC_COLA_VENDING_MACHINE || design == Design.SODA_VENDING_MACHINE)
                && partIndex(state) == partCount() - 1 ? DecorationSupport.withTop(support) : support;
    }

    private static VoxelShape[][][] buildShapes() {
        VoxelShape[][][] shapes = new VoxelShape[Design.values().length][][];
        for (Design d : Design.values()) {
            shapes[d.ordinal()] = new VoxelShape[d.parts][];
            for (int p = 0; p < d.parts; p++) {
                VoxelShape shape = switch (d) {
                    case WORKSTATION -> Shapes.or(box(0, 13.5, 1, 16, 14.5, 15),
                            box(p == 0 ? 1 : 13, 0, 2, p == 0 ? 3 : 15, 13.5, 14));
                    case EXECUTIVE -> Shapes.or(box(0, 13.5, 1, 16, 14.5, 15),
                            box(0, 4.5, 13.5, 16, 13.05, 14.5), p == 1 ? Shapes.empty()
                                    : box(p == 0 ? 1 : 8, 0, 4, p == 0 ? 10 : 15, 13.5, 14));
                    case RECEPTION -> receptionShape(p);
                    case SCREEN -> box(p == 0 ? .5 : 0, 2, 14, p == 0 ? 16 : 15.5, 15, 16);
                    case WHITEBOARD -> p == 0 ? Shapes.or(box(2, 0, 3, 14, 2, 13), box(1, 7, 7, 15, 16, 9))
                            : box(1, 0, 7, 15, 14, 9);
                    case SERVER_RACK -> box(0, 0, 0, 16, 16, 16);
                    case WATER_COOLER -> p == 0 ? box(3, 0, 2, 13, 16, 14)
                            : Shapes.or(box(3.25, 0, 2.5, 12.75, 4.5, 13.5),
                                    box(4.25, 4.5, 3.75, 11.75, 15.25, 11.25));
                    case TURNSTILE -> p == 0 ? Shapes.or(box(0, 0, 2.5, 4, 16, 13.5), box(4, 3, 3, 16, 11, 9))
                            : Shapes.or(box(12, 0, 2.5, 16, 16, 13.5), box(0, 9, 7.5, 10, 10.5, 8.5));
                    case MAIL_SORTER -> box(0, 0, 0, 16, 16, 16);
                    case VENDING -> box(.125, 0, 0, 15.875, 16, 15.875);
                    case CLASSIC_COLA_VENDING_MACHINE, SODA_VENDING_MACHINE -> drinkVendingShape(d == Design.SODA_VENDING_MACHINE, p);
                    case COAT_RACK -> p == 0 ? Shapes.or(box(3, 0, 3, 13, 1, 13), box(2.5, 1, 4.5, 10.875, 16, 9.25))
                            : box(.25, 0, 3, 15.5, 16, 13);
                    case RECYCLING -> box(.5, 0, 3.875, 15.5, 15, 16);
                    case SUPPLY_CABINET -> box(0, 0, 0, 16, 16, 16);
                };
                shapes[d.ordinal()][p] = RestaurantKitchenBlock.rotations(shape);
            }
        }
        return shapes;
    }

    private static VoxelShape drinkVendingShape(boolean blue, int part) {
        double base = blue ? .70 : .78;
        double shoulder = blue ? 1.10 : .95;
        double controlsLeft = blue ? 12.46 : 12.02, controlsRight = blue ? 14.8 : 14.65;
        VoxelShape cabinet = Shapes.or(
                vendingBox(.42, 0, .78, 15.58, base, 15.62),
                vendingBox(.125, base, shoulder, 15.875, 31.18, 15.875),
                vendingBox(blue ? 1.70 : 1.77, base, blue ? .59 : .64, controlsRight, 31.18, shoulder),
                vendingBox(blue ? 2.60 : 2.35, base, blue ? .27 : .31, controlsRight, 31.18, blue ? .59 : .64),
                vendingBox(.125, 31.18, blue ? .57 : .52, 15.875, 32, 15.875));
        VoxelShape recesses = Shapes.or(
                vendingBox(blue ? 4 : 3.3, blue ? 4.65 : 4.75, 0, blue ? 9.35 : 8.9, blue ? 7.95 : 8.2, 4.6),
                vendingBox(controlsLeft, blue ? 9.65 : 10.55, 0, controlsRight, blue ? 28.15 : 27.7, blue ? 1.36 : 2.05));
        VoxelShape outline = Shapes.joinUnoptimized(cabinet, recesses, BooleanOp.ONLY_FIRST);
        return Shapes.join(outline.move(0, -part, 0), Shapes.block(), BooleanOp.AND);
    }

    // The dimensions read left to right when looking at the north-facing machine.
    private static VoxelShape vendingBox(double left, double bottom, double front, double right, double top, double back) {
        return box(16 - right, bottom, front, 16 - left, top, back);
    }

    private static VoxelShape receptionShape(int part) {
        VoxelShape shape = Shapes.or(box(0, 1, 1, 16, 18, 3.5), box(0, 18, 1, 16, 19, 6),
                box(0, 15, 3.5, 16, 16, 15), box(0, 16, 3.5, 16, 18, 4.125),
                box(part == 0 ? 13 : 0, 3, 4, part == 2 ? 13 : 16, 13.75, 4.75),
                box(part == 0 ? 13 : 0, 13.75, 4, part == 2 ? 13 : 16, 15, 6));
        if (part == 0) shape = Shapes.or(shape, box(1, 1, 3.5, 13, 15, 14), box(0, 1, 3.5, 1, 15, 15));
        if (part == 2) shape = Shapes.or(shape, box(13, 0, 3.5, 15, 15, 14), box(15, .75, 3.5, 16, 15, 15));
        return shape.optimize();
    }
    //? if >=1.21 {
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
