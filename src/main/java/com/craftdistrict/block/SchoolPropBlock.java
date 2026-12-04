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
        BELL(true, Shapes.or(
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
        MATHEMATICS_POSTER(true, box(1, 1, 15.125, 15, 15, 16)),
        HUMAN_ANATOMY(Shapes.or(
                box(2.8, 0, 3.2, 13.2, 1.25, 12.8),
                box(4.5, 1.25, 5.2, 11.5, 6.2, 11.4),
                box(3.15, 6.2, 5.1, 12.85, 10.9, 11.6),
                box(5.9, 10.9, 6, 10.1, 15.35, 10.6)));

        private final boolean wallMounted;
        private final VoxelShape[] shapes;
        Design(VoxelShape shape) { this(false, shape); }
        Design(boolean wallMounted, VoxelShape shape) {
            this.wallMounted = wallMounted;
            shapes = RestaurantKitchenBlock.rotations(shape);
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
        if (design.wallMounted) {
            Direction face = context.getClickedFace();
            if (!face.getAxis().isHorizontal()) return null;
            state = state.setValue(FACING, face);
        }
        return canSurvive(state, context.getLevel(), context.getClickedPos()) ? state : null;
    }

    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        if (DecorationSupport.isPlaced(state, level, pos)) return true;
        if (design.wallMounted) {
            Direction face = state.getValue(FACING);
            return GymEquipmentBlock.supported(level, pos.relative(face.getOpposite()), face);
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
