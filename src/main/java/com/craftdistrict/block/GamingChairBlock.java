package com.craftdistrict.block;

import com.craftdistrict.entity.Seating;
//? if >=1.21 {
import com.mojang.serialization.MapCodec;
//?}
import net.minecraft.core.BlockPos;
//? if <1.21 {
/*import net.minecraft.world.InteractionHand;
*///?}
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;

public final class GamingChairBlock extends GameFixtureBlock.Resized implements SittableBlock {
    private static final IntegerProperty PART = IntegerProperty.create("part", 0, 2);
    static final double LEGACY_SEAT_TOP = 6.72;
    static final double SEAT_TOP = 9.52;

    public GamingChairBlock(Properties properties) {
        super(GameFixtureShapes.GAMING_CHAIR_LEGACY, GameFixtureShapes.GAMING_CHAIR, properties);
    }

    @Override protected IntegerProperty partProperty() { return PART; }
    @Override public double seatHeight() { return SEAT_TOP / 16; }
    @Override public double seatHeight(BlockState state) { return state.getValue(PART) == 0 ? LEGACY_SEAT_TOP / 16 : seatHeight(); }
    @Override public double forwardOffset() { return 3.55 / 16; }
    @Override public double forwardOffset(BlockState state) { return state.getValue(PART) == 0 ? 1.45 / 16 : forwardOffset(); }
    @Override public boolean isSittable(BlockState state) { return partIndex(state) == 0; }

    private InteractionResult sit(BlockState state, Level level, BlockPos pos, Player player) {
        if (!isStructureComplete(state, level, pos)) return InteractionResult.PASS;
        BlockPos anchor = structureOrigin(state, pos);
        return Seating.sit(stateForPart(state, 0), level, anchor, player);
    }

    @Override public void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement, boolean moving) {
        if (isSittable(state) && (!replacement.is(this) || replacement.getValue(PART) != state.getValue(PART)
                || replacement.getValue(FACING) != state.getValue(FACING))) {
            Seating.removeAt(level, pos);
        }
        super.onRemove(state, level, pos, replacement, moving);
    }

    //? if >=1.21 {
    @Override public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        return sit(state, level, pos, player);
    }

    public static final MapCodec<GamingChairBlock> CODEC = simpleCodec(GamingChairBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?} else {
    /*@Override public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        return hand == InteractionHand.MAIN_HAND ? sit(state, level, pos, player) : InteractionResult.PASS;
    }
    *///?}
}
