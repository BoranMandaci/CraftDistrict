package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
//?}
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** The workbench and sink share the same frame geometry and connect at their bases. */
public final class LaboratoryCounterBlock extends GymRackBlock {
    private static final VoxelShape[][] SHAPES = counterShapes(box(0, 14.5, 0, 16, 16, 16));

    public LaboratoryCounterBlock(Properties properties) {
        super(properties, SHAPES);
    }

    @Override protected boolean connects(BlockState neighbor, Direction facing) {
        return isCompatibleBase(neighbor, facing);
    }

    static boolean isCompatibleBase(BlockState state, Direction facing) {
        return (state.getBlock() instanceof LaboratoryCounterBlock
                || state.getBlock() instanceof LaboratorySinkBlock && state.getValue(MultiBlockDecorationBlock.PRIMARY))
                && state.getValue(FACING) == facing;
    }

    static VoxelShape[][] counterShapes(VoxelShape top) {
        VoxelShape[][] shapes = new VoxelShape[4][];
        for (int joins = 0; joins < shapes.length; joins++) {
            boolean left = (joins & 1) != 0;
            boolean right = (joins & 2) != 0;
            double legX = left ? 0 : 1.125;
            VoxelShape shape = Shapes.or(top, endFrame(legX),
                    box(legX + 1.4, 12.65, 13.35, right ? 16 : 13.475, 14.5, 14.4));
            if (!right) shape = Shapes.or(shape, endFrame(13.475));
            shapes[joins] = RestaurantKitchenBlock.rotations(shape);
        }
        return shapes;
    }

    private static VoxelShape endFrame(double x) {
        return Shapes.or(box(x, 0, 1.4, x + 1.4, 14.5, 2.8),
                box(x, 0, 13.2, x + 1.4, 14.5, 14.6),
                box(x, 12.25, 2.8, x + 1.4, 14.5, 13.2));
    }

    //? if >=1.21 {
    public static final MapCodec<LaboratoryCounterBlock> CODEC = simpleCodec(LaboratoryCounterBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
