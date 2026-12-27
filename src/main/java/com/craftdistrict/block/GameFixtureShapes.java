package com.craftdistrict.block;

import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import static com.craftdistrict.block.RestaurantKitchenBlock.rotations;
import static net.minecraft.world.level.block.Block.box;

final class GameFixtureShapes {
    record Layout(int width, int depth, int upperRows, int topRows, VoxelShape[][] collision, VoxelShape[][] outline) {
        private int floorParts() { return width * depth; }
        int size() { return width * (depth + upperRows + topRows); }
        int column(int part) { return part % width; }
        int row(int part) {
            int height = height(part);
            return part / width - (height == 0 ? 0 : upperRows) - (height == 2 ? topRows : 0);
        }
        int height(int part) {
            return part < floorParts() ? 0 : part < floorParts() + width * upperRows ? 1 : 2;
        }

        int partAt(int x, int z, int y) {
            if (x < 0 || x >= width || z < 0 || z >= depth) return -1;
            if (y == 0) return z * width + x;
            if (y == 1 && z >= depth - upperRows) return (z + upperRows) * width + x;
            return y == 2 && z >= depth - topRows ? (z + upperRows + topRows) * width + x : -1;
        }
    }

    static final Layout CLAW = packed(1, 1, 1, Shapes.or(
            box(.88, 0, 1.08, 15.12, 9.16, 15.08), box(.97, 9.16, 2.48, 15.03, 26.25, 15.08),
            box(.65, 26.25, 1.78, 15.35, 30.60, 15.19), box(.97, 9.16, 1.08, 15.03, 11.15, 2.48),
            box(2.04, 11.15, .71, 13.96, 12.38, 2.48), box(1.92, 12.38, .46, 14.08, 13.76, 2.48)),
            Shapes.or(box(3.55, 13.76, 1.18, 5.08, 15.76, 2.47), box(9.45, 13.76, 1.11, 10.54, 14.14, 2.24),
                    box(11.69, 13.76, 1.11, 12.76, 14.11, 2.24)));

    static final Layout COIN_PUSHER = packed(1, 1, 1, Shapes.or(
            box(.72, 0, 1.00, 15.28, 8.72, 15.14), box(1.10, 8.72, 1.77, 14.90, 22.04, 15.14),
            box(.76, 22.04, 1.24, 15.24, 26.76, 15.24), box(1.68, 8.62, .55, 14.32, 9.80, 2.46)),
            box(2.69, 9.8, .68, 13.31, 10.28, 2.06));

    static final Layout RACING = packed(1, 2, 1, Shapes.or(
            box(.58, 0, 1.38, 15.42, 2.40, 31.25), box(3.0, 2.40, 3.32, 13, 5.84, 12.39),
            box(3.30, 5.0, 2.40, 12.70, 6.80, 6.25), box(3.30, 6.80, 1.42, 12.70, 9.20, 5.46),
            box(3.30, 9.20, .46, 12.70, 12.52, 4.60), box(1.25, 2.40, 10.3, 2.38, 5.32, 20.70),
            box(13.62, 2.40, 10.3, 14.75, 5.32, 20.70), box(.76, 2.40, 20.70, 15.24, 15.7, 31.10),
            box(1.12, 9.80, 16.78, 14.88, 15.70, 20.70), box(.72, 15.70, 19.24, 15.28, 27.16, 31.16)),
            Shapes.or(box(5.18, 9.40, 14.10, 10.82, 15.10, 16.79), box(4.89, 2.4, 17.33, 11.11, 4.82, 21.10)));

    static final Layout DANCE = packed(2, 2, 1, Shapes.or(
            box(1.02, 0, .28, 30.98, 1.68, 23.611), box(1.53, 0, 23.611, 30.47, 1.68, 31.28),
            box(1.82, 1.68, 23.721, 30.18, 15.68, 31.28), box(1.29, 15.68, 23.851, 30.71, 30.48, 31.43),
            box(9.30, 13.24, 22.241, 22.70, 15.68, 23.721),
            box(3.26, 1.68, 1.22, 4.55, 12.38, 2.72), box(11.00, 1.68, 1.22, 12.29, 12.38, 2.72),
            box(19.71, 1.68, 1.22, 21.00, 12.38, 2.72), box(27.45, 1.68, 1.22, 28.74, 12.38, 2.72),
            box(3.84, 11.34, 1.22, 11.71, 12.73, 2.72), box(20.29, 11.34, 1.22, 28.16, 12.73, 2.72)), Shapes.empty());

    static final Layout BASKETBALL_ARCADE = packed(1, 2, 1, Shapes.or(
            box(1.03, 0, 1.25, 14.97, 2.04, 31.22), box(1.15, 2.04, 1.48, 14.85, 6.90, 2.74),
            box(1.14, 2.04, 2.74, 2.28, 7.20, 29.05), box(13.72, 2.04, 2.74, 14.86, 7.20, 29.05),
            box(2.18, 4.53, 2.73, 13.82, 5.30, 11.20),
            box(2.18, 5.01, 11.12, 13.82, 6.58, 14.35), box(2.18, 6.29, 14.35, 13.82, 7.94, 17.78),
            box(2.18, 7.64, 17.78, 13.82, 9.47, 21.45), box(2.18, 9.15, 21.45, 13.82, 10.97, 25.10),
            box(2.18, 10.67, 25.10, 13.82, 12.68, 29.20),
            box(1.38, 7.20, 2.63, 2.10, 14.77, 16), box(13.90, 7.20, 2.63, 14.62, 14.77, 16),
            box(1.40, 7.20, 16, 2.08, 16.0, 21.9), box(13.92, 7.20, 16, 14.60, 16.0, 21.9),
            box(1.40, 7.20, 21.9, 2.08, 19.12, 29.30), box(13.92, 7.20, 21.9, 14.60, 19.12, 29.30),
            box(1.10, 2.04, 29.05, 14.90, 28.08, 31.24),
            box(.88, 27.45, 27.64, 15.12, 31.46, 31.25)),
            Shapes.or(box(3.02, 19.10, 28.23, 12.98, 26.24, 29.22), box(2.12, 14.28, 2.59, 13.88, 14.72, 3.04),
                    box(4.92, 22.06, 21.43, 11.08, 22.65, 28.27), box(2.97, 5.30, 3.71, 5.51, 7.84, 6.25),
                    box(6.60, 5.30, 4.88, 9.28, 7.98, 7.56), box(10.54, 5.30, 3.72, 13, 7.76, 6.18)));

    static final Layout BASKETBALL_ARCADE_EXPANDED = packed(2, 3, 2, basketballCabinet(), Shapes.or(
            box(7.35, 17.50, 41.54, 24.65, 27.05, 43.22), box(11.62, 22.35, 33.05, 20.38, 23.01, 41.75),
            box(7.08, 6.96, 15.81, 24.88, 10.78, 20.55)));

    static final Layout GAMING_CHAIR_LEGACY = packed(1, 1, 0, Shapes.or(
            box(6.94, 1.20, 7.10, 9.06, 5.52, 9.34),
            box(7.15, 0, 1.42, 8.85, 1.61, 8.52), box(1.10, 0, 4.96, 4.04, 1.55, 7.31),
            box(11.96, 0, 4.96, 14.90, 1.55, 7.31), box(2.99, 0, 11.55, 5.24, 1.55, 14.32),
            box(10.76, 0, 11.55, 13.01, 1.55, 14.32),
            box(3.02, 5.36, 3.21, 12.98, GamingChairBlock.LEGACY_SEAT_TOP, 12.33),
            box(3.38, 6.37, 10.91, 12.62, 13.80, 13.59), box(5, 13.67, 11.28, 11, 15.91, 13.89),
            box(1.92, 5.53, 5.91, 3.49, 9.63, 10.65), box(12.51, 5.53, 5.91, 14.08, 9.63, 10.65)), Shapes.empty());

    static final Layout GAMING_CHAIR = packed(1, 1, 1, Shapes.or(
            box(6.54, .98, 6.72, 9.46, 7.62, 9.78),
            box(7.30, 0, 1.99, 8.70, 1.58, 8.25), box(2.36, 0, 5.54, 3.78, 1.58, 6.88),
            box(12.22, 0, 5.54, 13.64, 1.58, 6.88), box(3.51, 0, 11.37, 4.93, 1.58, 12.70),
            box(11.07, 0, 11.37, 12.49, 1.58, 12.70),
            box(2.74, 7.62, 2.62, 13.26, GamingChairBlock.SEAT_TOP, 12.80),
            box(2.74, 8.04, 3.50, 4.76, 10.22, 11.96), box(11.24, 8.04, 3.50, 13.26, 10.22, 11.96),
            box(2.90, 9.27, 10.78, 13.10, 17.12, 14.03),
            box(3.48, 9.52, 9.36, 12.52, 14.34, 10.94),
            box(2.94, 16.72, 10.68, 13.06, 22.89, 14.03), box(3.62, 22.89, 10.66, 12.38, 23.72, 14.03),
            box(4.50, 23.72, 10.66, 11.50, 26.72, 14.03),
            box(3.99, 22.36, 9.43, 12.01, 25.70, 11.08),
            box(1.11, 7.93, 4.96, 3.35, 13.15, 10.55), box(12.65, 7.93, 4.96, 14.89, 13.15, 10.55)), Shapes.empty());

    static final Layout CARD_TABLE_LEGACY = packed(1, 1, 0, Shapes.or(
            box(.85, 10.54, .85, 15.15, 12.38, 15.15),
            box(2.18, 0, 2.18, 3.64, 10.54, 3.64), box(12.36, 0, 2.18, 13.82, 10.54, 3.64),
            box(2.18, 0, 12.36, 3.64, 10.54, 13.82), box(12.36, 0, 12.36, 13.82, 10.54, 13.82)), Shapes.empty());

    static final Layout CARD_TABLE = packed(2, 2, 0, Shapes.or(
            box(.92, 11.50, .92, 31.08, 14.13, 31.08),
            box(3.04, 0, 3.04, 5.89, 11.50, 5.89), box(26.11, 0, 3.04, 28.96, 11.50, 5.89),
            box(3.04, 0, 26.11, 5.89, 11.50, 28.96), box(26.11, 0, 26.11, 28.96, 11.50, 28.96)), Shapes.empty());

    static final Layout CLASSIC_ARCADE = packed(1, 1, 1, Shapes.or(
            box(1.25, 0, 1.79, 14.75, 1.20, 14.70), box(1.63, 1.20, 2.37, 14.37, 15.58, 14.44),
            box(1.63, 12.87, .79, 14.37, 15.68, 8.63), box(1.63, 15.58, 3.94, 14.37, 27.17, 14.44),
            box(1.25, 26.69, 1.90, 14.75, 31.55, 14.57)),
            box(10.99, 15.60, 1.31, 12.65, 17.66, 2.97));

    static final Layout SHUFFLEBOARD = packed(1, 4, 0, Shapes.or(
            box(.48, 12.07, .52, 15.52, 15.32, 63.48), box(.48, 15.32, .52, 1.76, 16.0, 63.48),
            box(14.24, 15.32, .52, 15.52, 16.0, 63.48), box(1.76, 15.32, .52, 14.24, 16.0, 1.80),
            box(1.76, 15.32, 62.20, 14.24, 16.0, 63.48),
            box(1.48, 0, 3.15, 14.52, .60, 6.99), box(1.48, 0, 29.30, 14.52, .60, 34.70),
            box(1.48, 0, 57.01, 14.52, .60, 60.85), supports(3.15, 6.99), supports(29.30, 34.70), supports(57.01, 60.85)),
            Shapes.or(box(5.93, 15.32, 18.83, 7.19, 15.73, 20.09), box(9.23, 15.32, 36.59, 10.49, 15.73, 37.85),
                    box(7.82, 15.32, 52.15, 9.08, 15.73, 53.41), box(4.68, 15.32, 55.94, 5.94, 15.73, 57.20)));

    // The tabletop fills the vertical cell. The loose props render above it without occupying another cell.
    static final Layout TABLETOP_RPG = packed(2, 2, 0, Shapes.or(
            box(1.93, 13.68, 1.93, 30.07, 16.0, 30.07), box(3.14, 0, 3.14, 6.70, 13.68, 6.70),
            box(25.30, 0, 3.14, 28.86, 13.68, 6.70), box(3.14, 0, 25.30, 6.70, 13.68, 28.86),
            box(25.30, 0, 25.30, 28.86, 13.68, 28.86)), Shapes.empty());

    private GameFixtureShapes() { }

    private static VoxelShape basketballCabinet() {
        VoxelShape shell = Shapes.or(
                box(4, 0, 1.05, 28, 4.21, 46.75), box(4, 4.21, 1.05, 28, 8.63, 3.40),
                box(4.40, 4.21, 3.40, 5.87, 8.20, 43.35), box(26.13, 4.21, 3.40, 27.60, 8.20, 43.35),
                box(5.70, 5.82, 3.37, 26.30, 6.47, 13.69), box(5.62, 6.31, 13.69, 26.38, 6.96, 20.71),
                box(5.42, 6.64, 14.34, 26.59, 15.36, 15.61),
                box(4.38, 4.21, 43.28, 27.62, 30.95, 46.80), box(4.02, 27.24, 41.60, 27.98, 31.70, 46.80));
        // Approximate the sloping floor and walls at placement time; the cached shapes are reused.
        double slope = Math.tan(Math.PI / 8);
        for (double z = 20.71; z < 43.4; z += 4.3) {
            double end = Math.min(z + 4.3, 43.4);
            double low = 6.96 + (z - 20.71) * slope;
            double high = low + (end - z) * slope;
            shell = Shapes.joinUnoptimized(shell, box(5.62, low - .60, z, 26.38, high, end), BooleanOp.OR);
        }
        for (double z = 2.65; z < 43.70; z += 5.5) {
            double end = Math.min(z + 5.5, 43.70);
            double top = Math.min(27.35, 15.72 + (end - 16) * slope);
            shell = Shapes.joinUnoptimized(shell, Shapes.or(box(4.81, 8.20, z, 5.63, top, end),
                    box(26.37, 8.20, z, 27.19, top, end)), BooleanOp.OR);
        }
        return shell.optimize();
    }

    private static VoxelShape supports(double z0, double z1) {
        double middle = (z0 + z1) / 2;
        return Shapes.or(box(1.94, .60, z0 + .32, 3.88, 12.07, z1 - .32), box(12.12, .60, z0 + .32, 14.06, 12.07, z1 - .32),
                box(3.88, 10.35, middle - .50, 12.12, 11.39, middle + .50));
    }

    static Layout packed(int width, int depth, int upperRows, VoxelShape collision, VoxelShape details) {
        return packed(width, depth, upperRows, 0, collision, details);
    }

    static Layout packed(int width, int depth, int upperRows, int topRows, VoxelShape collision, VoxelShape details) {
        int size = width * (depth + upperRows + topRows);
        VoxelShape[][] collisionShapes = new VoxelShape[size][];
        boolean shared = details.isEmpty();
        VoxelShape[][] outlineShapes = shared ? collisionShapes : new VoxelShape[size][];
        var layout = new Layout(width, depth, upperRows, topRows, collisionShapes, outlineShapes);
        VoxelShape outline = shared ? collision : Shapes.or(collision, details);
        for (int i = 0; i < size; i++) {
            int x = layout.column(i), y = layout.height(i), z = layout.row(i);
            VoxelShape cell = Shapes.join(collision.move(-x, -y, -z), Shapes.block(), BooleanOp.AND);
            collisionShapes[i] = rotations(cell);
            if (!shared) {
                VoxelShape outlineCell = Shapes.join(outline.move(-x, -y, -z), Shapes.block(), BooleanOp.AND);
                // Details outside this cell do not require another four rotated shapes.
                outlineShapes[i] = !Shapes.joinIsNotEmpty(outlineCell, cell, BooleanOp.ONLY_FIRST)
                        && !Shapes.joinIsNotEmpty(cell, outlineCell, BooleanOp.ONLY_FIRST)
                        ? collisionShapes[i] : rotations(outlineCell);
            }
        }
        return layout;
    }
}
