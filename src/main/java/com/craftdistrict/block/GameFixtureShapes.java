package com.craftdistrict.block;

import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import static com.craftdistrict.block.RestaurantKitchenBlock.rotations;
import static net.minecraft.world.level.block.Block.box;

final class GameFixtureShapes {
    record Layout(int width, int depth, boolean upperCabinet, VoxelShape[][] collision, VoxelShape[][] outline) {
        private int floorParts() { return width * depth; }
        int size() { return floorParts() + (upperCabinet ? width : 0); }
        int column(int part) { return part % width; }
        int row(int part) { return part < floorParts() ? part / width : depth - 1; }
        int height(int part) { return part < floorParts() ? 0 : 1; }

        int partAt(int x, int z, int y) {
            if (x < 0 || x >= width || z < 0 || z >= depth) return -1;
            if (y == 0) return z * width + x;
            return y == 1 && upperCabinet && z == depth - 1 ? floorParts() + x : -1;
        }
    }

    static final Layout CLAW = packed(1, 1, true, Shapes.or(
            box(.88, 0, 1.08, 15.12, 9.16, 15.08), box(.97, 9.16, 2.48, 15.03, 26.25, 15.08),
            box(.65, 26.25, 1.78, 15.35, 30.60, 15.19), box(.97, 9.16, 1.08, 15.03, 11.15, 2.48),
            box(2.04, 11.15, .71, 13.96, 12.38, 2.48), box(1.92, 12.38, .46, 14.08, 13.76, 2.48)),
            Shapes.or(box(3.55, 13.76, 1.18, 5.08, 15.76, 2.47), box(9.45, 13.76, 1.11, 10.54, 14.14, 2.24),
                    box(11.69, 13.76, 1.11, 12.76, 14.11, 2.24)));

    static final Layout COIN_PUSHER = packed(1, 1, true, Shapes.or(
            box(.72, 0, 1.00, 15.28, 8.72, 15.14), box(1.10, 8.72, 1.77, 14.90, 22.04, 15.14),
            box(.76, 22.04, 1.24, 15.24, 26.76, 15.24), box(1.68, 8.62, .55, 14.32, 9.80, 2.46)),
            box(2.69, 9.8, .68, 13.31, 10.28, 2.06));

    static final Layout RACING = packed(1, 2, true, Shapes.or(
            box(.58, 0, 1.38, 15.42, 2.40, 31.25), box(3.0, 2.40, 3.32, 13, 5.84, 12.39),
            box(3.30, 5.0, 2.40, 12.70, 6.80, 6.25), box(3.30, 6.80, 1.42, 12.70, 9.20, 5.46),
            box(3.30, 9.20, .46, 12.70, 12.52, 4.60), box(1.25, 2.40, 10.3, 2.38, 5.32, 20.70),
            box(13.62, 2.40, 10.3, 14.75, 5.32, 20.70), box(.76, 2.40, 20.70, 15.24, 15.7, 31.10),
            box(1.12, 9.80, 16.78, 14.88, 15.70, 20.70), box(.72, 15.70, 19.24, 15.28, 27.16, 31.16)),
            Shapes.or(box(5.18, 9.40, 14.10, 10.82, 15.10, 16.79), box(4.89, 2.4, 17.33, 11.11, 4.82, 21.10)));

    static final Layout DANCE = packed(2, 2, true, Shapes.or(
            box(1.02, 0, .28, 30.98, 1.68, 23.611), box(1.53, 0, 23.611, 30.47, 1.68, 31.28),
            box(1.82, 1.68, 23.721, 30.18, 15.68, 31.28), box(1.29, 15.68, 23.851, 30.71, 30.48, 31.43),
            box(9.30, 13.24, 22.241, 22.70, 15.68, 23.721),
            box(3.26, 1.68, 1.22, 4.55, 12.38, 2.72), box(11.00, 1.68, 1.22, 12.29, 12.38, 2.72),
            box(19.71, 1.68, 1.22, 21.00, 12.38, 2.72), box(27.45, 1.68, 1.22, 28.74, 12.38, 2.72),
            box(3.84, 11.34, 1.22, 11.71, 12.73, 2.72), box(20.29, 11.34, 1.22, 28.16, 12.73, 2.72)), Shapes.empty());

    static final Layout SHUFFLEBOARD = packed(1, 4, false, Shapes.or(
            box(.48, 12.07, .52, 15.52, 15.32, 63.48), box(.48, 15.32, .52, 1.76, 16.0, 63.48),
            box(14.24, 15.32, .52, 15.52, 16.0, 63.48), box(1.76, 15.32, .52, 14.24, 16.0, 1.80),
            box(1.76, 15.32, 62.20, 14.24, 16.0, 63.48),
            box(1.48, 0, 3.15, 14.52, .60, 6.99), box(1.48, 0, 29.30, 14.52, .60, 34.70),
            box(1.48, 0, 57.01, 14.52, .60, 60.85), supports(3.15, 6.99), supports(29.30, 34.70), supports(57.01, 60.85)),
            Shapes.or(box(5.93, 15.32, 18.83, 7.19, 15.73, 20.09), box(9.23, 15.32, 36.59, 10.49, 15.73, 37.85),
                    box(7.82, 15.32, 52.15, 9.08, 15.73, 53.41), box(4.68, 15.32, 55.94, 5.94, 15.73, 57.20)));

    // The tabletop fills the vertical cell. The loose props render above it without occupying another cell.
    static final Layout TABLETOP_RPG = packed(2, 2, false, Shapes.or(
            box(1.93, 13.68, 1.93, 30.07, 16.0, 30.07), box(3.14, 0, 3.14, 6.70, 13.68, 6.70),
            box(25.30, 0, 3.14, 28.86, 13.68, 6.70), box(3.14, 0, 25.30, 6.70, 13.68, 28.86),
            box(25.30, 0, 25.30, 28.86, 13.68, 28.86)), Shapes.empty());

    private GameFixtureShapes() { }

    private static VoxelShape supports(double z0, double z1) {
        double middle = (z0 + z1) / 2;
        return Shapes.or(box(1.94, .60, z0 + .32, 3.88, 12.07, z1 - .32), box(12.12, .60, z0 + .32, 14.06, 12.07, z1 - .32),
                box(3.88, 10.35, middle - .50, 12.12, 11.39, middle + .50));
    }

    private static Layout packed(int width, int depth, boolean upperCabinet, VoxelShape collision, VoxelShape details) {
        int size = width * depth + (upperCabinet ? width : 0);
        var layout = new Layout(width, depth, upperCabinet, new VoxelShape[size][], new VoxelShape[size][]);
        VoxelShape outline = Shapes.or(collision, details);
        for (int i = 0; i < size; i++) {
            int x = layout.column(i), y = layout.height(i), z = layout.row(i);
            layout.collision()[i] = rotations(Shapes.join(collision.move(-x, -y, -z), Shapes.block(), BooleanOp.AND));
            layout.outline()[i] = rotations(Shapes.join(outline.move(-x, -y, -z), Shapes.block(), BooleanOp.AND));
        }
        return layout;
    }
}
