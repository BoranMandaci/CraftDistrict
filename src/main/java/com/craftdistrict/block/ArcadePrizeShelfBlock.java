package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
//?}
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.Shapes;

public final class ArcadePrizeShelfBlock extends GameFixtureBlock.Resized {
    private static final IntegerProperty PART = IntegerProperty.create("part", 0, 4);
    // Saved shelves lack "part" and continue to own only their original cell.
    private static final GameFixtureShapes.Layout LEGACY =
            GameFixtureShapes.packed(1, 1, 0, Shapes.block(), Shapes.empty());
    private static final GameFixtureShapes.Layout DISPLAY =
            GameFixtureShapes.packed(2, 1, 1, box(0, 0, 0, 32, 32, 16), Shapes.empty());

    public ArcadePrizeShelfBlock(Properties properties) { super(LEGACY, DISPLAY, properties); }

    @Override protected IntegerProperty partProperty() { return PART; }

    //? if >=1.21 {
    public static final MapCodec<ArcadePrizeShelfBlock> CODEC = simpleCodec(ArcadePrizeShelfBlock::new);
    @Override protected MapCodec<ArcadePrizeShelfBlock> codec() { return CODEC; }
    //?}
}
