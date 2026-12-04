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

/** The wide posters and the floor-standing skeleton use the same linked two-block lifecycle. */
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
                        box(7, 7.65, 7, 9, 9.1, 10), box(5.6, 8.8, 5.7, 10.4, 14.25, 10.75)));

        private final boolean wallMounted;
        private final VoxelShape[][] shapes;

        Design(boolean wallMounted, VoxelShape primary, VoxelShape extension) {
            this.wallMounted = wallMounted;
            shapes = new VoxelShape[][]{RestaurantKitchenBlock.rotations(primary), RestaurantKitchenBlock.rotations(extension)};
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
