package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
//?}
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.Shapes;

import static com.craftdistrict.block.GameFixtureShapes.packed;

/** Four floor cells and two rear header cells, with the collision baked into each part. */
public final class WhackAMoleBlock extends GameFixtureBlock.Indexed {
    private static final IntegerProperty PART = IntegerProperty.create("part", 0, 5);
    private static final GameFixtureShapes.Layout LAYOUT = packed(2, 2, 1, Shapes.or(
            box(4.42, 0, 1.32, 27.58, 11.46, 30.94),
            box(4, 11.46, .72, 28, 13.58, 31.28),
            box(4.52, 13.58, 26.58, 27.48, 27.72, 31.28),
            box(4.18, 27.72, 26.12, 27.82, 29.13, 31.34)), Shapes.or(
            box(8.4, 13.58, 8.85, 11.6, 15.79, 12.26),
            box(14.46, 13.58, 15.76, 17.54, 14.94, 19.20),
            box(20.46, 13.58, 20.97, 23.54, 16.21, 24.24),
            box(17.04, 13.58, 3.35, 25.38, 15.48, 6.54)));

    //? if >=1.21 {
    public static final MapCodec<WhackAMoleBlock> CODEC = simpleCodec(WhackAMoleBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}

    public WhackAMoleBlock(Properties properties) { super(LAYOUT, properties); }

    @Override protected IntegerProperty partProperty() { return PART; }
}
