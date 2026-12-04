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
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Locale;

/** Wide posters and floor-standing displays use the same linked two-block lifecycle. */
public final class SchoolDisplayBlock extends MultiBlockDecorationBlock {
    public enum Design implements StringRepresentable {
        WALL_POSTER(true, box(.5, 1, 15.125, 16, 15, 16), box(0, 1, 15.125, 15.5, 15, 16)),
        SKELETON(false,
                Shapes.or(box(2.7, 0, 4, 13.3, 1.18, 13.5),
                        box(5.4, 1.18, 5.75, 7.6, 14.9, 9.25), box(8.4, 1.18, 5.75, 10.6, 14.9, 9.25),
                        box(4.85, 14.35, 6.5, 11.15, 16, 10.05), box(7.1, 1.18, 10.35, 8.9, 16, 12.25),
                        box(7.55, 15.28, 9.85, 8.45, 16, 10.96),
                        box(2.25, 12.55, 6.2, 4.8, 16, 9.8), box(11.2, 12.55, 6.2, 13.75, 16, 9.8)),
                Shapes.or(box(4.85, 0, 6.15, 11.15, 7.76, 10.5),
                        box(3.35, 5.75, 6.6, 12.65, 8.3, 10.2), box(7.1, 0, 9.85, 8.9, 8.7, 12.25),
                        box(7.59, 7.76, 9.15, 8.41, 8.7, 10.42),
                        box(2.25, 0, 6.2, 4.8, 7.65, 9.8), box(11.2, 0, 6.2, 13.75, 7.65, 9.8),
                        box(7, 7.65, 7, 9, 9.1, 10), box(5.6, 8.8, 5.7, 10.4, 14.25, 10.75))),
        BLANK_CANVAS(false, easelFeet(),
                Shapes.or(box(7, 0, 7.7, 9, 1.18, 9.75),
                        box(3.33, 0, 8.18, 4.25, 1.29, 9.08), box(11.75, 0, 8.18, 12.67, 1.29, 9.08),
                        box(2.04, .69, 7.16, 13.96, 2.72, 9.82),
                        // Stepped selection follows the tilted canvas and its backing.
                        box(1.32, 1.82, 7.64, 14.68, 3.85, 9.66),
                        box(1.32, 3.85, 8.28, 14.68, 5.88, 10.5),
                        box(1.32, 5.88, 9.12, 14.68, 7.91, 11.34),
                        box(1.32, 7.91, 9.96, 14.68, 9.94, 12.18),
                        box(1.32, 9.94, 10.8, 14.68, 11.97, 13.02),
                        box(1.32, 11.97, 11.64, 14.68, 14.57, 13.9),
                        box(7.28, .09, 8.27, 8.72, 3.23, 10.59),
                        box(7.28, 3.23, 9.39, 8.72, 6.39, 11.9),
                        box(7.28, 6.39, 10.7, 8.72, 9.55, 13.21),
                        box(7.28, 9.55, 12.01, 8.72, 12.7, 14.52),
                        box(7.28, 12.7, 13.32, 8.72, 15.8, 15.62),
                        box(6.6, 13.64, 12.60, 9.4, 15.33, 15.24),
                        box(7.18, 15.33, 14.51, 8.82, 16, 15.72)));

        private final boolean wallMounted;
        private final VoxelShape[][] shapes;

        Design(boolean wallMounted, VoxelShape primary, VoxelShape extension) {
            this.wallMounted = wallMounted;
            shapes = new VoxelShape[][]{RestaurantKitchenBlock.rotations(primary), RestaurantKitchenBlock.rotations(extension)};
        }

        private static VoxelShape easelFeet() {
            return Shapes.or(frontLeg(2.89, 4.23), frontLeg(11.77, 13.11),
                    box(2.69, 0, 1.31, 4.43, 1.26, 2.99), box(11.57, 0, 1.31, 13.31, 1.26, 2.99),
                    box(7.05, 0, 13.59, 8.95, 1.26, 15.4),
                    box(7.33, .68, 12.65, 8.67, 3.6, 15.15),
                    box(7.33, 3.6, 11.43, 8.67, 6.55, 14.16),
                    box(7.33, 6.55, 10.21, 8.67, 9.5, 12.94),
                    box(7.33, 9.5, 8.99, 8.67, 12.45, 11.71),
                    box(7.33, 12.45, 7.91, 8.67, 15.59, 10.49),
                    box(3.55, 7.8, 4.52, 12.45, 8.56, 5.58),
                    box(7.52, 7.94, 5.58, 8.48, 8.51, 11.52),
                    box(3.02, 14.72, 7.1, 12.98, 16, 9.22));
        }

        private static VoxelShape frontLeg(double minX, double maxX) {
            return Shapes.or(box(minX, .68, 1.4, maxX, 3.6, 3.9),
                    box(minX, 3.6, 2.39, maxX, 6.55, 5.12),
                    box(minX, 6.55, 3.61, maxX, 9.5, 6.34),
                    box(minX, 9.5, 4.84, maxX, 12.45, 7.56),
                    box(minX, 12.45, 6.06, maxX, 15.59, 8.64));
        }

        @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }
    }

    private final Design design;

    public SchoolDisplayBlock(Design design, Properties properties) {
        super(properties);
        this.design = design;
    }

    @Override protected Direction getPlacementFacing(BlockPlaceContext context) {
        if (!design.wallMounted) return super.getPlacementFacing(context);
        Direction face = context.getClickedFace();
        return face.getAxis().isHorizontal() ? face : null;
    }

    @Override protected Direction getExtensionDirection(BlockState state) {
        return design.wallMounted ? state.getValue(FACING).getClockWise() : Direction.UP;
    }

    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        if (DecorationSupport.isPlaced(state, level, pos)) return true;
        if (design.wallMounted) {
            Direction face = state.getValue(FACING);
            return GymEquipmentBlock.supported(level, pos.relative(face.getOpposite()), face);
        }
        return GymEquipmentBlock.supported(level, pos.below(partIndex(state) + 1), Direction.UP);
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return design.shapes[partIndex(state)][RestaurantKitchenBlock.turn(state)];
    }

    //? if >=1.21 {
    public static final MapCodec<SchoolDisplayBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            StringRepresentable.fromEnum(Design::values).fieldOf("design").forGetter((SchoolDisplayBlock block) -> block.design),
            propertiesCodec()).apply(instance, SchoolDisplayBlock::new));
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
