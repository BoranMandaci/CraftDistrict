package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Uses the same server-owned seat and cleanup as the other decorative chairs. */
public final class HotelToiletBlock extends RestaurantSeatBlock {
    private static final VoxelShape[] SHAPES = RestaurantKitchenBlock.rotations(Shapes.or(
            box(4.3, 0, 3.7, 11.7, 4.35, 15.5),
            box(3.9, 4.35, 2.95, 12.1, 5.65, 12.5),
            box(3.35, 5.65, 2.45, 12.65, 7, 12.5),
            box(2.4, 7, 1.3, 13.6, 9.875, 13.1),
            box(4.65, 4.35, 12.5, 11.35, 9.15, 15.6),
            box(3.55, 9.15, 13, 12.45, 15.82, 16),
            box(4, 9.875, 11.83, 12, 10.4, 13.15),
            box(5, 10.25, 12.3, 11, 11.1, 13.04),
            box(3.8, 11.1, 12.3, 12.2, 12.5, 13.04),
            box(3.25, 12.5, 12.3, 12.75, 16.75, 13.04),
            box(3.8, 16.75, 12.3, 12.2, 18.15, 13.04),
            box(5, 18.15, 12.3, 11, 19, 13.04)).optimize());
    //? if >=1.21 {
    public static final MapCodec<HotelToiletBlock> CODEC = simpleCodec(HotelToiletBlock::new);
    //?}
    public HotelToiletBlock(Properties properties) { super(Design.CUSHIONED, properties); }
    @Override public double seatHeight() { return 9.875 / 16; }
    @Override public double forwardOffset() { return 1.0 / 16; }
    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES[RestaurantKitchenBlock.turn(state)];
    }
    //? if >=1.21 {
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
