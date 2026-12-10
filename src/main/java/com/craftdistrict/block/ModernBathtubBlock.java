package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class ModernBathtubBlock extends HotelBathtubBlock {
    private static final VoxelShape[][] SHAPES = shapes();

    public ModernBathtubBlock(Properties properties) { super(properties); }

    private static VoxelShape[][] shapes() {
        // The client enumerates these edges while the outline is visible. Approximate
        // the ceramic with broad bands instead of sampling every bevel in the model.
        VoxelShape base = Shapes.or(box(4.25, 0, 2.68, 11.75, 2.72, 5.05),
                box(2.30, 0, 5.05, 13.70, 2.72, 16));
        VoxelShape walls = Shapes.or(box(3.85, 2.72, 1.14, 12.15, 10.28, 3.32),
                box(1.86, 2.72, 3.32, 14.14, 10.28, 6.05),
                box(.80, 2.72, 6.05, 15.20, 10.28, 16));
        VoxelShape basin = Shapes.or(box(4.78, 2.72, 3.05, 11.22, 10.28, 5.82),
                box(2.48, 2.72, 5.82, 13.52, 10.28, 16));
        VoxelShape front = Shapes.or(base, Shapes.join(walls, basin, BooleanOp.ONLY_FIRST)).optimize();
        VoxelShape[] frontTurns = RestaurantKitchenBlock.rotations(front);
        // The ceramic is symmetric, so a half-turn gives the rear bowl section.
        VoxelShape back = Shapes.or(frontTurns[2],
                box(6.93, 0, 14.15, 9.07, .73, 15.96),
                box(7.58, .73, 14.53, 8.42, 14.05, 15.50),
                box(7.57, 13.64, 10.36, 8.43, 15.24, 15.11),
                box(7.57, 12.94, 9.73, 8.43, 14.54, 11.29)).optimize();
        return new VoxelShape[][] { frontTurns, RestaurantKitchenBlock.rotations(back) };
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES[partIndex(state)][RestaurantKitchenBlock.turn(state)];
    }

    //? if >=1.21 {
    public static final MapCodec<ModernBathtubBlock> CODEC = simpleCodec(ModernBathtubBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
