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
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.SupportType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Locale;

/** School props use the shared horizontal rotations and placement-only support checks. */
public final class SchoolPropBlock extends RotatableDecorationBlock {
    private enum Mount { TABLETOP, WALL, CEILING }

    public enum Design implements StringRepresentable {
        BACKPACK(Shapes.or(
                box(4, 0, 4.5, 12, .6, 11.5),
                box(4, .6, 4.25, 12, 1.35, 11.625),
                box(3.125, 1.35, 4.125, 12.875, 9.15, 11.875),
                box(3.65, 9.15, 4.625, 12.35, 10.45, 11.4),
                box(4.55, 10.45, 5.125, 11.45, 11.55, 10.925),
                box(4.125, .95, 2.375, 11.875, 6.65, 4.35),
                box(5.18, 4.9, 2.025, 5.75, 5.72, 2.77),
                box(2.62, 1.7, 6.25, 3.125, 5.45, 10.625),
                box(4.45, 1.65, 10.9, 6.1, 10.15, 12.81),
                box(9.9, 1.65, 10.9, 11.55, 10.15, 12.81),
                box(6.125, 11.55, 7.875, 9.875, 12.8, 9.05))),
        BOOK_STACK(Shapes.or(
                box(3.55, 0, 4.32, 12.45, 2.17, 11.57),
                box(3.63, 2.17, 4.46, 12.42, 4.27, 11.53),
                box(3.63, 4.27, 4.47, 12.37, 6.395, 11.51))),
        GLOBE(Shapes.or(
                box(3.5, 0, 5.04, 12.5, .85, 10.96), box(5.04, 0, 3.5, 10.96, .85, 12.5),
                box(5.5, .85, 5.5, 10.5, 1.25, 10.5),
                box(6.69, 1.25, 6.81, 9.31, 3.28, 9.19),
                // Stepped sphere and a thin, separate selection region along the meridian.
                box(5.3437, 4.6687, 5.3437, 10.6563, 5.7313, 10.6563),
                box(4.2812, 5.7312, 4.2812, 11.7188, 6.7938, 11.7188),
                box(3.2187, 6.7937, 3.2187, 12.7813, 12.1063, 12.7813),
                box(4.2812, 12.1062, 4.2812, 11.7188, 13.1688, 11.7188),
                box(5.3437, 13.1687, 5.3437, 10.6563, 14.2313, 10.6563),
                box(5.38, 3.20, 7.16, 9.28, 4.39, 8.25),
                box(5.38, 3.73, 7.56, 6.57, 5.4, 8.26),
                box(8.96, 3.20, 7.21, 11.57, 4.79, 8.26),
                box(11.04, 4.14, 7.23, 13.32, 6.42, 8.28),
                box(12.66, 5.88, 7.25, 14.26, 8.50, 8.31),
                box(13.57, 8.17, 7.28, 14.25, 10.73, 8.33),
                box(12.66, 10.41, 7.30, 14.26, 13.02, 8.35),
                box(11.04, 12.49, 7.32, 13.32, 14.77, 8.38),
                box(9.42, 13.50, 7.35, 11.57, 15.32, 8.40))),
        BELL(Mount.WALL, Shapes.or(
                box(4, 3.25, 15.25, 12, 13.5, 16),
                box(5.25, 13.5, 15.45, 10.75, 13.85, 16),
                box(4.85, 4.1, 14.1, 11.15, 11.95, 15.25),
                box(7.1, 2.8, 12.8, 8.9, 4.1, 15.25),
                box(5.192, 3.15, 12.15, 10.808, 13.05, 14.1),
                box(3.684, 4.4865, 13, 12.316, 11.7135, 14.1),
                box(2.8, 6.219, 13, 13.2, 9.981, 14.1),
                box(4.2, 4.54, 11.45, 11.8, 11.66, 13),
                box(3.43, 6.4356, 12.15, 12.57, 9.7644, 13),
                box(6.87, 6.97, 10.7, 9.13, 9.23, 11.45))),
        MATHEMATICS_POSTER(Mount.WALL, box(1, 1, 15.125, 15, 15, 16)),
        HUMAN_ANATOMY(Shapes.or(
                box(2.8, 0, 3.2, 13.2, 1.25, 12.8),
                box(4.5, 1.25, 5.2, 11.5, 6.2, 11.4),
                box(3.15, 6.2, 5.1, 12.85, 10.9, 11.6),
                box(5.9, 10.9, 6, 10.1, 15.35, 10.6))),
        TEST_TUBE_RACK(tubeRack()),
        LABORATORY_GLASSWARE(Shapes.or(
                box(2.83, 0, 4.38, 6.97, 2.47, 8.52),
                box(3.44, 2.47, 4.99, 6.36, 3.59, 7.91),
                box(3.89, 3.59, 5.44, 5.91, 4.75, 7.46),
                box(4.08, 4.75, 5.63, 5.72, 7.79, 7.27),
                box(8.19, 0, 3.44, 11.51, 4.92, 6.76),
                box(9.42, 4.61, 3.14, 10.28, 4.76, 3.45),
                box(8.32, 0, 8.25, 12.57, 3.35, 12.5),
                box(8.63, 3.35, 8.56, 12.26, 4.48, 12.19),
                box(9.24, 4.48, 9.17, 11.65, 5.33, 11.58),
                box(9.65, 5.33, 9.58, 11.24, 9.46, 11.17),
                box(4.62, 0, 10.13, 7.25, .49, 12.75),
                box(5.08, .49, 10.59, 6.79, 10.45, 12.3))),
        BUNSEN_BURNER(Shapes.or(
                box(4.8875, 0, 6.245, 9.7925, .87, 9.77),
                box(5.5775, 0, 5.555, 9.1025, .87, 10.46),
                box(6.35, .87, 7.0175, 8.33, 3.015, 8.9975),
                box(6.6575, 3.015, 7.325, 8.0225, 6.7725, 8.69),
                box(8.2625, 1.05, 7.6775, 10.8275, 1.7925, 8.3375),
                box(8.6375, .87, 7.1825, 9.6575, 2.16, 8.5025),
                box(8.6525, 1.1325, 6.4175, 9.5975, 2.0175, 7.1825))),
        PROJECTOR(Mount.CEILING, Shapes.or(
                box(2.35, 7.28, 3.17, 13.65, 11.88, 13.15), box(2.99, 6.75, 3.85, 13.01, 7.28, 12.72),
                box(3.69, 7.9, 2.74, 7.69, 10.88, 3.28), box(4.19, 8.18, 1.99, 7.19, 10.57, 2.74),
                box(6.05, 8, 13.15, 10.86, 9.99, 13.35),
                box(6.08, 11.88, 7.35, 9.92, 12.67, 10.48), box(7.28, 12.67, 8.28, 8.72, 15.25, 9.72),
                box(5.28, 15.25, 6.42, 10.72, 16, 11.58))),
        PAINT_SET(Shapes.or(
                box(2.35, 0, 4.28, 8.55, .82, 9.69),
                box(10.44, 0, 4.51, 12.94, 2.21, 7.01), box(9.60, 0, 8, 11.66, 2.21, 10.06),
                box(3.36, 0, 9.90, 9.60, .4, 10.56), box(4.03, 0, 11.95, 9.69, .4, 12.61),
                box(10.13, 0, 11.15, 13, .73, 12.07)));

        private final Mount mount;
        private final VoxelShape[] shapes;
        Design(VoxelShape shape) { this(Mount.TABLETOP, shape); }
        Design(Mount mount, VoxelShape shape) {
            this.mount = mount;
            shapes = RestaurantKitchenBlock.rotations(shape);
        }

        private static VoxelShape tubeRack() {
            VoxelShape rack = Shapes.or(
                    box(3.12, 0, 5.72, 4.56, .28, 10.28), box(11.44, 0, 5.72, 12.88, .28, 10.28),
                    box(1.57, .28, 5.74, 14.43, .57, 10.26), box(1.37, .57, 5.61, 14.63, .82, 10.39),
                    tubeRackEnd(1.54, 2.08), tubeRackEnd(13.92, 14.46),
                    box(1.34, 5.72, 6.25, 14.66, 6.28, 9.75));
            for (double x : new double[]{2.86, 4.916, 6.972, 9.028, 11.084, 13.14}) {
                rack = Shapes.or(rack, box(x - .77, .82, 7.23, x + .77, 9.77, 8.77));
            }
            return rack;
        }

        private static VoxelShape tubeRackEnd(double minX, double maxX) {
            return Shapes.or(box(minX, .82, 6.26, maxX, 1.18, 9.74),
                    box(minX, 1.18, 6.33, maxX, 5.72, 6.99),
                    box(minX, 1.18, 9.01, maxX, 5.72, 9.67));
        }

        @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }
    }

    private final Design design;

    public SchoolPropBlock(Design design, Properties properties) {
        super(properties);
        this.design = design;
    }

    @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        if (design.mount == Mount.WALL) {
            Direction face = context.getClickedFace();
            if (!face.getAxis().isHorizontal()) return null;
            state = state.setValue(FACING, face);
        } else if (design.mount == Mount.CEILING && context.getClickedFace() != Direction.DOWN) {
            return null;
        }
        return canSurvive(state, context.getLevel(), context.getClickedPos()) ? state : null;
    }

    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        if (DecorationSupport.isPlaced(state, level, pos)) return true;
        if (design.mount == Mount.WALL) {
            Direction face = state.getValue(FACING);
            return GymEquipmentBlock.supported(level, pos.relative(face.getOpposite()), face);
        }
        if (design.mount == Mount.CEILING) {
            return GymEquipmentBlock.supported(level, pos.above(), Direction.DOWN);
        }
        BlockPos surface = pos.below();
        return level.hasChunkAt(surface)
                && level.getBlockState(surface).isFaceSturdy(level, surface, Direction.UP, SupportType.CENTER);
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return design.shapes[RestaurantKitchenBlock.turn(state)];
    }

    //? if >=1.21 {
    public static final MapCodec<SchoolPropBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            StringRepresentable.fromEnum(Design::values).fieldOf("design").forGetter((SchoolPropBlock block) -> block.design),
            propertiesCodec()).apply(instance, SchoolPropBlock::new));
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
