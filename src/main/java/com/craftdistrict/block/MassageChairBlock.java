package com.craftdistrict.block;

import com.craftdistrict.entity.Seating;
//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
//?} else {
/*import net.minecraft.world.InteractionHand;
*///?}
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.Shapes;

public final class MassageChairBlock extends GameFixtureBlock implements SittableBlock {
    private static final double SEAT_TOP = 8.25;
    private static final GameFixtureShapes.Layout LAYOUT = GameFixtureShapes.packed(1, 1, 1, Shapes.or(
            box(.6, 0, 2.7, 15.4, 4.4, 15.2), box(3.1, 1, .15, 12.9, 6.9, 2.7),
            box(2.8, 4.4, 2.55, 13.2, SEAT_TOP, 13.4),
            box(.3, 4.4, 2.8, 2.8, 11.25, 13.4), box(13.2, 4.4, 2.8, 15.7, 11.25, 13.4),
            box(2.8, SEAT_TOP, 10.25, 13.2, 14.5, 12.85), box(2.4, 14.5, 10.5, 13.6, 17, 14),
            box(2.4, 17, 11.5, 13.6, 22, 15.6)),
            Shapes.empty());

    public MassageChairBlock(Properties properties) { super(LAYOUT, properties); }
    @Override public double seatHeight() { return SEAT_TOP / 16; }
    @Override public double forwardOffset() { return 2.0 / 16; }
    @Override public boolean isSittable(BlockState state) { return state.getValue(PRIMARY); }

    private InteractionResult sit(BlockState state, Level level, BlockPos pos, Player player) {
        if (!isStructureComplete(state, level, pos)) return InteractionResult.PASS;
        return Seating.sit(stateForPart(state, 0), level, structureOrigin(state, pos), player);
    }

    @Override public void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement, boolean moving) {
        if (isSittable(state) && (!replacement.is(this) || !isSittable(replacement)
                || replacement.getValue(FACING) != state.getValue(FACING))) {
            Seating.removeAt(level, pos);
        }
        super.onRemove(state, level, pos, replacement, moving);
    }

    //? if >=1.21 {
    @Override public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        return sit(state, level, pos, player);
    }
    public static final MapCodec<MassageChairBlock> CODEC = simpleCodec(MassageChairBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?} else {
    /*@Override public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        return hand == InteractionHand.MAIN_HAND ? sit(state, level, pos, player) : InteractionResult.PASS;
    }
    *///?}
}
