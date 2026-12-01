package com.craftdistrict.block;

import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import static com.craftdistrict.block.RestaurantKitchenBlock.rotations;
import static net.minecraft.world.level.block.Block.box;

final class OutdoorSportsShapes {
    private static final double CHAIR_LEG_SLOPE = Math.tan(Math.PI / 8);
    private static final double TRAMPOLINE_FRAME_BOTTOM = 7.46;
    private static final double TRAMPOLINE_SURFACE = 8.82;

    static final VoxelShape[][] ARCHERY_TARGET = {
            rotations(Shapes.or(
                    box(2, 0, 4.5, 4.25, .78, 15.2), box(11.75, 0, 4.5, 14, .78, 15.2),
                    box(2.55, .78, 7.1, 3.70, 15.83, 8.6), box(12.30, .78, 7.1, 13.45, 15.83, 8.6),
                    box(2.76, .78, 12, 3.49, 5.6, 14.65), box(12.51, .78, 12, 13.24, 5.6, 14.65),
                    box(2.76, 5.6, 10, 3.49, 10.3, 12.65), box(12.51, 5.6, 10, 13.24, 10.3, 12.65),
                    box(2.76, 10.3, 8, 3.49, 15.2, 10.7), box(12.51, 10.3, 8, 13.24, 15.2, 10.7),
                    box(3.68, 7.22, 7.27, 12.32, 8.27, 8.39), box(3.67, 14.25, 5.3, 12.33, 14.97, 8.44),
                    box(7.05, 14.97, 6.58, 8.95, 16, 7.24), box(4.6, 14.30, 4.2, 11.4, 16, 6.65))),
            rotations(Shapes.or(
                    box(4.6, 0, 4.2, 11.4, .15, 6.65), box(2.6, .15, 4.2, 13.4, 2.30, 6.65),
                    box(1.15, 2.30, 4.2, 14.85, 8, 6.65), box(2.6, 8, 4.2, 13.4, 10.05, 6.65),
                    box(4.6, 10.05, 4.2, 11.4, 12, 6.65), box(7.05, 0, 6.58, 8.95, 8.5, 7.24)))
    };

    static final VoxelShape[] BOW_STAND = rotations(Shapes.or(
            box(1.25, 0, 4.25, 14.75, .82, 12.25),
            box(1.85, .82, 8.05, 14.15, 12.9, 10.9),
            box(3.25, 1.94, 5.62, 7.02, 14.8, 6.72), box(9.05, 1.94, 5.62, 12.82, 14.8, 6.72)));

    static final VoxelShape[] ARROW_RACK = rotations(Shapes.or(
            box(3.65, 0, 4.62, 12.35, 2.39, 11.38), box(4.14, 2.39, 10.96, 11.86, 6.08, 11.38),
            box(3.65, 2.39, 5.56, 4.14, 5.52, 11.38), box(11.86, 2.39, 5.56, 12.35, 5.52, 11.38),
            box(3.65, 5.52, 6.1, 4.14, 6.31, 11.38), box(11.86, 5.52, 6.1, 12.35, 6.31, 11.38),
            box(4.14, 5.36, 4.98, 11.86, 5.85, 10.96),
            box(4.67, 2.39, 6.24, 11.33, 11.92, 6.56), box(4.67, 2.39, 9.2, 11.33, 12.43, 9.52),
            box(4.13, 11.92, 5.81, 11.87, 15.06, 6.99), box(4.13, 12.43, 8.77, 11.87, 15.61, 9.95)));

    static final VoxelShape[] GOLF_HOLE_AND_FLAG = rotations(Shapes.or(
            box(6.24, 0, 6.24, 9.76, .12, 9.76), box(7.69, .04, 7.69, 8.31, .52, 8.31),
            box(7.76, .52, 7.76, 8.24, 15.76, 8.24),
            box(8.18, 11.5, 7.82, 14.35, 15.47, 8.18)));

    static final VoxelShape[] GOLF_BAG_AND_CLUBS = rotations(Shapes.or(
            box(4.7, 0, 4.9, 11.3, 10.4, 11.1), box(5.35, 1.35, 3.9, 10.65, 7.65, 4.9),
            box(10.95, 3.0, 6.15, 12.15, 8.75, 9.9), box(3.99, 10.4, 4.7, 12.85, 15.85, 11.35)));

    static final VoxelShape[] SKATEBOARD = rotations(Shapes.or(
            box(5.43, 1.57, 2.4, 10.57, 1.98, 13.6),
            box(5.43, 1.63, .29, 10.57, 2.8, 2.4), box(5.43, 1.63, 13.6, 10.57, 2.8, 15.71),
            box(4.99, 0, 2.57, 11.01, 1.57, 4.28), box(4.99, 0, 11.72, 11.01, 1.57, 13.43)));

    static final VoxelShape[][] BICYCLE = {
            rotations(Shapes.or(
                    wheel(6.35), box(7.3, 5.2, 5.9, 8.7, 12.8, 10.1),
                    box(7.42, 12.12, 9.1, 8.58, 13.16, 16), box(7.42, 9.08, 10.05, 8.58, 12.12, 13.6),
                    box(7.42, 5.55, 13.55, 8.58, 9.4, 16), box(7.52, 12.7, 9.12, 8.48, 15.2, 10.69),
                    box(3.64, 14.55, 9.83, 12.36, 15.35, 11.43), box(8.4, 5.2, 14.5, 11.1, 7.5, 16))),
            rotations(Shapes.or(
                    wheel(9.5), box(7.42, 5.15, 0, 8.58, 13.15, 4.35),
                    box(7.18, 5, 3.2, 8.82, 10.9, 8.2), box(7.55, 12.6, 3.23, 8.45, 14.52, 4.4),
                    box(6.48, 14.28, 1.9, 9.52, 15.07, 6.02), box(5.05, 4.25, 0, 10.95, 6.6, 2.7),
                    box(5.48, 0, 3.06, 7.18, 2.65, 3.70), box(6.75, 2.65, 3.15, 8.28, 5.4, 3.62)))
    };

    static final VoxelShape[] AMERICAN_FOOTBALL = rotations(Shapes.or(
            box(2.70, 1.46, 7.12, 3.60, 2.76, 8.88), box(12.40, 1.46, 7.12, 13.30, 2.76, 8.88),
            box(3.60, .78, 6.30, 4.90, 3.44, 9.70), box(11.10, .78, 6.30, 12.40, 3.44, 9.70),
            box(4.90, .27, 5.82, 6.15, 3.95, 10.18), box(9.85, .27, 5.82, 11.10, 3.95, 10.18),
            box(6.15, 0, 5.57, 9.85, 4.22, 10.43)));

    static final VoxelShape[] BASEBALL_EQUIPMENT = rotations(Shapes.or(
            box(3.01, .23, 3.74, 6.01, 2.75, 6.74), box(3.89, 0, 4.62, 5.13, 2.98, 5.86),
            box(8.44, 0, 2.61, 13.55, 1.14, 7.84), box(7.60, .06, 3.38, 8.92, 1.97, 5.71),
            box(8.61, .81, 6.01, 13.42, 2.74, 8.14),
            box(1.15, 0, 7.01, 3.35, 1.03, 8.63), box(3.35, .15, 8, 5.65, 1.04, 9.75),
            box(5.65, .12, 8.79, 8, 1.31, 10.88), box(8, 0, 9.60, 10.35, 1.56, 12.06),
            box(10.35, 0, 10.36, 12.65, 1.56, 13.02), box(12.65, 0, 11.32, 14.96, 1.56, 13.63)));

    static final VoxelShape[][] TROPHY_DISPLAY_LEGACY = parts(Shapes.or(
            box(1, 0, 2.65, 15, 1.2, 14.82),
            box(1.25, 1.2, 3.20, 2.20, 23.10, 13.10), box(13.80, 1.2, 3.20, 14.75, 23.10, 13.10),
            box(1.25, 1.2, 13.10, 14.75, 23.10, 14.35), box(2.20, 1.2, 3.76, 13.80, 7.45, 13.1),
            box(2.20, 7.45, 3.60, 13.80, 8.35, 13.10), box(2.20, 15.02, 3.60, 13.80, 15.96, 13.10),
            box(1.25, 23.10, 3.02, 14.75, 24.10, 14.60),
            box(2.68, 8.35, 7.28, 7.36, 13.45, 11.04), box(8.63, 8.35, 7.28, 13.0, 13.45, 11.04),
            box(4.71, 15.96, 6.41, 11.29, 22.50, 11.31)), 1, 2, 1);

    static final VoxelShape[][] REFEREE_CHAIR_LEGACY = parts(legacyChair(), 1, 2, 1);

    static final VoxelShape[][] TROPHY_DISPLAY = parts(Shapes.or(
            box(.85, 0, 2.50, 31.15, 1.46, 14.62), box(2.20, 1.46, 3.29, 29.80, 6.75, 13.34),
            box(1.12, 1.46, 2.96, 2.20, 30.55, 13.34), box(29.80, 1.46, 2.96, 30.88, 30.55, 13.34),
            box(1.12, 1.46, 13.34, 30.88, 30.55, 14.25), box(15.54, 7.65, 3.34, 16.46, 30.55, 13.34),
            box(2.20, 6.75, 3.29, 29.80, 7.65, 13.34), box(2.20, 17.50, 3.29, 29.80, 18.39, 13.34),
            box(1.12, 28.96, 2.72, 30.88, 30.55, 13.34), box(1.02, 30.55, 2.61, 30.98, 31.78, 14.55),
            box(3.02, 7.65, 7.74, 7.57, 11.50, 10.17), box(9.03, 7.65, 7.54, 13.91, 13.60, 10.54),
            box(17.35, 7.65, 7.47, 23.01, 12.45, 10.49), box(24.32, 7.65, 7.71, 28.54, 12.78, 10.29),
            box(4.23, 18.39, 6.51, 13.41, 26.16, 11.41), box(18.53, 18.39, 6.96, 25.91, 27.38, 11.48),
            box(6.67, 24.30, 12.99, 10.93, 26.91, 13.34), box(20.09, 24.30, 12.99, 24.35, 26.91, 13.34)), 2, 2, 1);

    static final VoxelShape[][] REFEREE_CHAIR = parts(refereeChair(), 1, 2, 2);
    private static final VoxelShape ROUND_DECK = roundDeck();
    static final VoxelShape[][] TRAMPOLINE_DECK = parts(ROUND_DECK, 2, 1, 2);
    static final VoxelShape[][] TRAMPOLINE_OUTLINE = parts(Shapes.or(ROUND_DECK,
            box(6.27, 0, 5.10, 8.09, TRAMPOLINE_FRAME_BOTTOM, 10.00),
            box(23.91, 0, 5.10, 25.73, TRAMPOLINE_FRAME_BOTTOM, 10.00),
            box(6.27, 0, 22.00, 8.09, TRAMPOLINE_FRAME_BOTTOM, 26.90),
            box(23.91, 0, 22.00, 25.73, TRAMPOLINE_FRAME_BOTTOM, 26.90)), 2, 1, 2);

    private static VoxelShape legacyChair() {
        VoxelShape shape = Shapes.or(
                box(2.65, 0, 1.37, 4.70, 1.24, 3.66), box(11.30, 0, 1.37, 13.35, 1.24, 3.66),
                box(2.65, 0, 12.07, 13.35, 1.24, 14.82),
                box(3.17, 1.16, 12.64, 4.19, 22.30, 13.72),
                box(11.81, 1.16, 12.64, 12.83, 22.30, 13.72),
                box(4.19, 1.85, 12.76, 11.81, 2.66, 13.61),
                box(3.12, 21.88, 9.30, 12.88, 23.47, 14.56),
                box(3.97, 25.15, 12.94, 12.03, 31.27, 14.67),
                box(4.02, 23.47, 13.26, 4.53, 25.15, 14.19),
                box(11.47, 23.47, 13.26, 11.98, 25.15, 14.19),
                box(3.13, 23.30, 9.65, 4.23, 27.33, 13.60),
                box(11.77, 23.30, 9.65, 12.87, 27.33, 13.60));
        for (int rung = 0; rung < 5; rung++) {
            double height = 3.56 + 3.84 * rung;
            double depth = 3.52 + 1.59 * rung;
            shape = Shapes.or(shape, box(4.04, height, depth - .91, 11.96, height + .63, depth + .91));
        }
        for (double x : new double[]{3.18, 11.82}) {
            for (int section = 0; section < 4; section++) {
                double minY = 1.08 + 3.5 * section;
                double minZ = 2.14 + 1.44 * section;
                shape = Shapes.or(shape, box(x, minY, minZ, x + 1, minY + 3.5, minZ + 2.46));
            }
            shape = Shapes.or(shape, box(x, 14.55, 7.68, x + 1, 16.93, 9.37),
                    box(x, 16.18, 8.41, x + 1, 22.34, 11.79));
        }
        return shape;
    }

    private static VoxelShape refereeChair() {
        VoxelShape shape = Shapes.or(
                box(4.04, 6.36, 22.50, 11.96, 6.98, 23.10),
                box(4.04, 17.34, 17.90, 11.96, 17.92, 18.50),
                box(4.02, 22.56, 11.33, 11.98, 23.20, 12.16),
                box(4.00, 21.80, 16.04, 12, 22.55, 16.90),
                box(3.44, 23.20, 11.02, 12.56, 24.04, 20.02),
                box(3.85, 23.41, 10.34, 12.15, 24.04, 11.02),
                inclinedChairPart(3.83, 12.17, 23.42, 31.18, 19.56, CHAIR_LEG_SLOPE, .36));
        for (int step = 0; step < 6; step++) {
            double y = 3.65 + step * 3.39;
            double z = 2.41 + (y + .285 - .34) * CHAIR_LEG_SLOPE;
            shape = Shapes.joinUnoptimized(shape, box(4.02, y, z - .51, 11.98, y + .57, z + .51), BooleanOp.OR);
        }
        for (double x : new double[]{4.09, 11.91}) {
            VoxelShape frame = Shapes.or(
                    box(x - .59, 0, 1.75, x + .59, .45, 3.28),
                    box(x - .59, 0, 24.20, x + .59, .45, 25.75),
                    inclinedChairPart(x - .37, x + .37, .34, 22.98, 2.41, CHAIR_LEG_SLOPE, .36),
                    inclinedChairPart(x - .37, x + .37, .34, 22.06, 25.36, -CHAIR_LEG_SLOPE, .36),
                    box(x - .29, 6.36, 4.82, x + .29, 6.98, 22.80),
                    box(x - .30, 22.40, 11.32, x + .30, 23.24, 20.14),
                    box(x - .31, 26.48, 9.38, x + .31, 27.10, 19.05),
                    box(x - .30, 25.64, 18.91, x + .30, 27.06, 20.16),
                    box(x - .28, 23.07, 19.63, x + .28, 26, 20.23));
            shape = Shapes.joinUnoptimized(shape, frame, BooleanOp.OR);
        }
        return shape;
    }

    private static VoxelShape inclinedChairPart(double minX, double maxX, double bottom, double top,
                                               double startZ, double slope, double halfDepth) {
        VoxelShape shape = Shapes.empty();
        for (double y = bottom; y < top; y += 2.5) {
            double end = Math.min(y + 2.5, top);
            double z1 = startZ + (y - bottom) * slope;
            double z2 = startZ + (end - bottom) * slope;
            shape = Shapes.joinUnoptimized(shape, box(minX, y, Math.min(z1, z2) - halfDepth,
                    maxX, end, Math.max(z1, z2) + halfDepth), BooleanOp.OR);
        }
        return shape;
    }

    private static VoxelShape roundDeck() {
        // Approximate the circular edge from inside, using level strips with one continuous landing height.
        double[] edges = {1.406, 1.94, 2.50, 3.20, 4.12, 5.05, 6.12, 7.23, 8.63, 10.07, 11.56, 13.10, 16};
        double[] insets = {13.10, 11.82, 10.47, 8.78, 7.25, 6.32, 5.25, 4.14, 3.26, 2.67, 2.05, 1.41};
        VoxelShape deck = Shapes.empty();
        for (int row = 0; row < insets.length; row++) {
            double a = edges[row], b = edges[row + 1], x = insets[row];
            deck = Shapes.joinUnoptimized(deck,
                    box(x, TRAMPOLINE_FRAME_BOTTOM, a, 32 - x, TRAMPOLINE_SURFACE, b), BooleanOp.OR);
            deck = Shapes.joinUnoptimized(deck,
                    box(x, TRAMPOLINE_FRAME_BOTTOM, 32 - b, 32 - x, TRAMPOLINE_SURFACE, 32 - a), BooleanOp.OR);
        }
        return deck.optimize();
    }

    private static VoxelShape[][] parts(VoxelShape structure, int width, int height, int depth) {
        VoxelShape[][] result = new VoxelShape[width * height * depth][];
        for (int part = 0; part < result.length; part++) {
            int x = part % width;
            int y = part / (width * depth);
            int z = part / width % depth;
            VoxelShape local = Shapes.join(structure.move(-x, -y, -z), Shapes.block(), BooleanOp.AND);
            result[part] = rotations(local);
        }
        return result;
    }

    private static VoxelShape wheel(double z) {
        return Shapes.or(box(7.28, 1.95, z - 5.35, 8.72, 8.75, z + 5.35),
                box(7.28, 0, z - 3.4, 8.72, 10.7, z + 3.4));
    }

    private OutdoorSportsShapes() { }
}
