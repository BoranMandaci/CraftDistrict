package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
//?}
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

public final class BowlingBallReturnBlock extends GameFixtureBlock.Indexed {
    private static final IntegerProperty PART = IntegerProperty.create("part", 0, 2);

    //? if >=1.21 {
    public static final MapCodec<BowlingBallReturnBlock> CODEC = simpleCodec(BowlingBallReturnBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}

    public BowlingBallReturnBlock(Properties properties) {
        super(BowlingShapes.BALL_RETURN, properties);
    }

    @Override protected IntegerProperty partProperty() { return PART; }
}
