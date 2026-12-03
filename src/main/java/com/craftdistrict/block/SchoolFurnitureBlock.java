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
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Locale;

public final class SchoolFurnitureBlock extends RotatableDecorationBlock {
    public enum Design implements StringRepresentable {
        // Stepped collision follows the slope of the angled reading surface.
        TEACHER_LECTERN(Shapes.or(
                box(2.75, 0, 3.25, 13.25, .75, 12.75),
                box(3, .75, 3.5, 13, 1.25, 12.5),
                box(5.125, 1.25, 5.125, 10.875, 11.625, 11.125),
                box(5.875, 2.5, 5, 10.125, 10.75, 5.125),
                box(4.25, 11.625, 5.5, 11.75, 12.25, 10.625),
                box(2, 13.75, 3.15625, 14, 15.75, 5),
                box(2, 12.9375, 5, 14, 15.3125, 7),
                box(2, 12.125, 7, 14, 14.46875, 9),
                box(2, 11.28125, 9, 14, 13.65625, 11),
                box(2, 10.8125, 11, 14, 12.875, 12.78125)));

        private final VoxelShape[] shapes;

        Design(VoxelShape northShape) {
            shapes = RestaurantKitchenBlock.rotations(northShape);
        }

        @Override
        public String getSerializedName() {
            return name().toLowerCase(Locale.ROOT);
        }
    }

    //? if >=1.21 {
    public static final MapCodec<SchoolFurnitureBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            StringRepresentable.fromEnum(Design::values).fieldOf("design")
                    .forGetter((SchoolFurnitureBlock block) -> block.design),
            propertiesCodec()).apply(instance, SchoolFurnitureBlock::new));
    //?}

    private final Design design;

    public SchoolFurnitureBlock(Design design, Properties properties) {
        super(properties);
        this.design = design;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        // The sloped top is read from the low edge, opposite the lectern's front panel.
        state = state.setValue(FACING, context.getHorizontalDirection());
        return state.canSurvive(context.getLevel(), context.getClickedPos()) ? state : null;
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        if (DecorationSupport.isPlaced(state, level, pos)) return true;
        BlockPos floor = pos.below();
        return level.getBlockState(floor).isFaceSturdy(level, floor, Direction.UP);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return design.shapes[RestaurantKitchenBlock.turn(state)];
    }

    //? if >=1.21 {
    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return CODEC;
    }
    //?}
}
