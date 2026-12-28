package com.craftdistrict.block;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

/** Seat geometry shared by furniture with different placement and multiblock lifecycles. */
public interface SittableBlock {
    double seatHeight();
    default double seatHeight(BlockState state) { return seatHeight(); }
    default double forwardOffset() { return 0; }
    default double forwardOffset(BlockState state) { return forwardOffset(); }
    /** Positive values shift the seat toward the clockwise side of its facing. */
    default double lateralOffset(BlockState state) { return 0; }
    default boolean isSittable(BlockState state) { return true; }
    default Direction seatFacing(BlockState state) { return state.getValue(BlockStateProperties.HORIZONTAL_FACING); }
}
