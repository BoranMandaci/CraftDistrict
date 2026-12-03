package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
//?}
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** A continuous desktop and book compartment with one leg frame per join. */
public final class StudentDeskBlock extends GymRackBlock {
    private static final VoxelShape[][] SHAPES = buildShapes();

    public StudentDeskBlock(Properties properties) {
        super(properties, SHAPES);
    }

    @Override protected BlockState placementState(BlockPlaceContext context) {
        // The compartment opens opposite the stored furniture facing.
        return defaultBlockState().setValue(FACING, context.getHorizontalDirection());
    }

    private static VoxelShape[][] buildShapes() {
        VoxelShape[][] shapes = new VoxelShape[4][];
        for (int joins = 0; joins < shapes.length; joins++) {
            boolean left = (joins & 1) != 0, right = (joins & 2) != 0;
            double shelfLeft = left ? 0 : 1.125, shelfRight = right ? 16 : 14.875;
            VoxelShape shape = Shapes.or(
                    box(0, 14.125, 0, 16, 16, 16),
                    frame(left ? 0 : 1.125),
                    box(left ? 1.5 : 2.625, 11.5, 1.75, right ? 16 : 13.375, 12.25, 3),
                    box(shelfLeft, 11, 3.25, shelfRight, 11.5, 12.25),
                    box(shelfLeft, 11.5, 3.25, shelfRight, 13.125, 3.625));
            if (!left) shape = Shapes.or(shape, box(shelfLeft, 11.5, 3.625, shelfLeft + .5, 13.125, 12.25));
            if (!right) shape = Shapes.or(shape, box(shelfRight - .5, 11.5, 3.625, shelfRight, 13.125, 12.25));
            if (!right) shape = Shapes.or(shape, frame(13.375));
            shapes[joins] = RestaurantKitchenBlock.rotations(shape);
        }
        return shapes;
    }

    private static VoxelShape frame(double x) {
        return Shapes.or(box(x, 0, 1.75, x + 1.5, 14.125, 3.25),
                box(x, 0, 12.75, x + 1.5, 14.125, 14.25),
                box(x, 9.375, 3.25, x + 1.5, 10.5, 12.75),
                box(x + .25, 10.5, 4, x + 1.25, 11, 9.25));
    }

    //? if >=1.21 {
    public static final MapCodec<StudentDeskBlock> CODEC = simpleCodec(StudentDeskBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
