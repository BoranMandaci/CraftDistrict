package com.craftdistrict.block;

import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import static com.craftdistrict.block.GameFixtureShapes.packed;
import static net.minecraft.world.level.block.Block.box;

final class BowlingShapes {
    private static final double PIN_SPACING = 4.2;
    private static final double[] RETURN_BALLS = {5.95, 11.73, 17.51, 23.29, 29.07, 34.85};

    static final VoxelShape BALL = Shapes.or(box(6.4, 0, 6.4, 9.6, .88, 9.6),
            box(5.69, .88, 5.69, 10.31, 3.73, 10.31), box(6.31, 3.73, 6.31, 9.69, 4.62, 9.69));

    static final VoxelShape[] GUTTER = gutter();
    static final GameFixtureShapes.Layout PINS_CENTER = pins(16);
    static final GameFixtureShapes.Layout PINS_FIRST = pins(8);
    static final GameFixtureShapes.Layout PINS_SECOND = pins(24);
    static final GameFixtureShapes.Layout BALL_RETURN = ballReturn();

    private BowlingShapes() { }

    private static VoxelShape[] gutter() {
        double[] edges = {0, 1.125, 2.25, 3.375, 4.625, 5.75, 6.875, 8};
        double[] heights = {15.25, 13.75, 12.25, 11.375, 12.25, 13.75, 15.25};
        VoxelShape shape = box(8, 0, 0, 16, 16, 16);
        for (int step = 0; step < heights.length; step++) {
            shape = Shapes.joinUnoptimized(shape, box(edges[step], 0, 0, edges[step + 1], heights[step], 16), BooleanOp.OR);
        }
        return RestaurantKitchenBlock.rotations(shape.optimize());
    }

    private static GameFixtureShapes.Layout pins(double center) {
        VoxelShape shape = Shapes.empty();
        for (int row = 0; row < 4; row++) {
            double z = 10.3 + 3.8 * row;
            for (int pin = 0; pin <= row; pin++) {
                double x = center + PIN_SPACING * (pin - row * .5);
                VoxelShape body = box(x - 1.35, 0, z - 1.35, x + 1.35, 4.35, z + 1.35);
                VoxelShape neck = box(x - .76, 4.35, z - .76, x + .76, 8.12, z + .76);
                shape = Shapes.joinUnoptimized(shape, Shapes.or(body, neck), BooleanOp.OR);
            }
        }
        return packed(2, 2, 0, shape.optimize(), Shapes.empty());
    }

    private static GameFixtureShapes.Layout ballReturn() {
        VoxelShape frame = Shapes.or(
                box(2.0, 0, 3.35, 14.0, .72, 6.2), box(2.0, 0, 17.85, 14.0, .72, 21.2),
                box(3.23, .72, 3.45, 12.77, 1.62, 35.5),
                box(4.51, 1.62, 4.1, 11.49, 4.42, 5.7), box(4.51, 1.62, 18.45, 11.49, 4.42, 20.15),
                box(5.96, 4.38, 3.18, 6.65, 4.97, 38.45), box(9.35, 4.38, 3.18, 10.04, 4.97, 38.45),
                box(5.04, 4.38, 2.74, 10.96, 5.72, 3.35),
                box(1.25, 0, 30.6, 14.75, 3.76, 46.95),
                box(1.37, 3.76, 31.18, 4.02, 9.6, 46.54), box(11.98, 3.76, 31.18, 14.63, 9.6, 46.54),
                box(4.02, 3.76, 44.0, 11.98, 9.6, 46.54),
                box(1.37, 9.6, 31.18, 14.63, 10.56, 46.54), box(1.93, 10.56, 31.82, 14.07, 11.49, 46.04),
                box(2.78, 11.49, 32.58, 13.22, 12.28, 45.38));
        VoxelShape balls = Shapes.empty();
        for (double z : RETURN_BALLS) balls = Shapes.joinUnoptimized(balls, BALL.move(0, 4.65 / 16, (z - 8) / 16), BooleanOp.OR);
        return packed(1, 3, 0, Shapes.or(frame, balls), Shapes.empty());
    }
}
