package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Locale;

/** Static two-block storage furniture with the standard linked placement and drop behavior. */
public final class SchoolStorageBlock extends MultiBlockDecorationBlock {
    public enum Design implements StringRepresentable {
        CABINET(Shapes.or(
                        box(1.35, 0, 3.4, 14.65, 1.65, 15.35),
                        box(.25, 1.65, 2.05, 15.75, 2.55, 16),
                        box(.25, 2.55, 2.15, 15.75, 14.7, 16),
                        box(6.28, 8.55, 1.84, 7.03, 10.9, 2.38), box(8.97, 8.55, 1.84, 9.72, 10.9, 2.38),
                        box(6.3, 12.94, 1.85, 9.7, 13.45, 2.25),
                        box(0, 14.7, 1.5, 16, 16, 16)),
                Shapes.or(
                        box(0, 0, 1.5, 16, .14, 16),
                        box(.65, .14, 4.3, 1.72, 14.55, 16), box(14.28, .14, 4.3, 15.35, 14.55, 16),
                        box(1.72, .14, 14.78, 14.28, 14.55, 16),
                        box(1.72, 7, 4.55, 14.28, 7.78, 14.78),
                        box(2.35, .14, 7.7, 6.97, 5.96, 13.65), box(9, .14, 7.75, 13.8, 4.22, 14),
                        box(2.45, 7.78, 7.45, 8.65, 10.1, 13.75), box(10.02, 7.78, 8.05, 13.35, 10.65, 13.8),
                        box(.47, 14.55, 3.6, 15.53, 15.05, 16), box(0, 15.05, 3, 16, 16, 16))),
        LOCKER(Shapes.or(
                        box(0, 0, 2.125, 16, 16, 16), box(10.65, 12, 1.15, 12.48, 16, 2.125),
                        box(1.25, 5.9, 2.05, 1.71, 7.05, 2.125)),
                Shapes.or(
                        box(0, 0, 2.125, 16, 16, 16), box(10.65, 0, 1.15, 12.48, .15, 2.125),
                        box(10.65, .15, 1.4, 12.48, 1.25, 2.125), box(1.25, 9.65, 2.05, 1.71, 10.8, 2.125)));

        private final VoxelShape[][] shapes;
        Design(VoxelShape lower, VoxelShape upper) {
            shapes = new VoxelShape[][]{RestaurantKitchenBlock.rotations(lower), RestaurantKitchenBlock.rotations(upper)};
        }
        @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }
    }

    private final Design design;
    public SchoolStorageBlock(Design design, Properties properties) {
        super(properties);
        this.design = design;
    }

    @Override protected Direction getExtensionDirection(BlockState state) { return Direction.UP; }

    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return DecorationSupport.isPlaced(state, level, pos)
                || GymEquipmentBlock.supported(level, pos.below(partIndex(state) + 1), Direction.UP);
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return design.shapes[partIndex(state)][RestaurantKitchenBlock.turn(state)];
    }

    @Override public VoxelShape getBlockSupportShape(BlockState state, BlockGetter level, BlockPos pos) {
        VoxelShape shape = super.getBlockSupportShape(state, level, pos);
        return design == Design.CABINET && partIndex(state) == 1 ? DecorationSupport.withTop(shape) : shape;
    }

    //? if >=1.21 {
    public static final MapCodec<SchoolStorageBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            StringRepresentable.fromEnum(Design::values).fieldOf("design").forGetter((SchoolStorageBlock block) -> block.design),
            propertiesCodec()).apply(instance, SchoolStorageBlock::new));
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
