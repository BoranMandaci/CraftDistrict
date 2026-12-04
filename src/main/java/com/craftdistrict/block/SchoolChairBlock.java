package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Locale;

public final class SchoolChairBlock extends RestaurantSeatBlock {
    public enum Style implements StringRepresentable {
        STUDENT(Design.WOODEN, 0, Shapes.or(
                frame(2.75, 4.25, 3, 4.5, 12, 13.5, 12.75),
                frame(11.75, 13.25, 3, 4.5, 12, 13.5, 12.75),
                box(2.375, 7.5, 2.75, 13.625, 8.25, 13.25),
                box(2.25, 8.25, 2.75, 13.75, 9, 13.25),
                box(2.5, 12.25, 12.25, 13.5, 18.375, 13.75))),
        TEACHER(Design.CUSHIONED, .25, Shapes.or(
                frame(2.5, 4.25, 2.75, 4.5, 12.25, 14, 11.75),
                frame(11.75, 13.5, 2.75, 4.5, 12.25, 14, 11.75),
                box(1.875, 7.5, 2.125, 14.125, 8.375, 13.5),
                box(2.25, 8.375, 2.5, 13.75, 9.5, 13),
                box(2, 10, 12.875, 14, 20.5, 14.375),
                box(2.625, 10.75, 12, 13.375, 19.75, 12.875),
                box(1.125, 7.75, 4, 2.25, 11.625, 5.5),
                box(13.75, 7.75, 4, 14.875, 11.625, 5.5),
                box(.5, 11.625, 3.25, 2.125, 12.5, 10.875),
                box(13.875, 11.625, 3.25, 15.5, 12.5, 10.875),
                box(.625, 12.5, 3.5, 2, 12.875, 10.625),
                box(14, 12.5, 3.5, 15.375, 12.875, 10.625))),
        LABORATORY(Design.BAR_STOOL, 0, 11.0 / 16, laboratoryStool());

        private final Design seat;
        private final double forward;
        private final double height;
        private final VoxelShape[] shapes;

        Style(Design seat, double forward, VoxelShape north) {
            this(seat, forward, seat.seatHeight, north);
        }

        Style(Design seat, double forward, double height, VoxelShape north) {
            this.seat = seat;
            this.forward = forward / 16;
            this.height = height;
            this.shapes = RestaurantKitchenBlock.rotations(north);
        }

        private static VoxelShape frame(double minX, double maxX, double front, double frontEnd,
                                        double rear, double rearEnd, double rearHeight) {
            return Shapes.or(box(minX, 0, front, maxX, 7.5, frontEnd),
                    box(minX, 0, rear, maxX, rearHeight, rearEnd),
                    box(minX, 4, frontEnd, maxX, 5, rear));
        }

        private static VoxelShape laboratoryStool() {
            VoxelShape stool = Shapes.or(box(3.3, 9.48, 3.3, 12.7, 11, 12.7),
                    box(3.92, 4.04, 3.62, 12.08, 4.69, 4.8),
                    box(3.92, 4.04, 11.2, 12.08, 4.69, 12.38),
                    box(3.92, 4.04, 4.8, 5.1, 4.69, 11.2),
                    box(10.9, 4.04, 4.8, 12.08, 4.69, 11.2));
            for (double x : new double[]{4.65, 11.35}) {
                for (boolean rear : new boolean[]{false, true}) {
                    stool = Shapes.or(stool,
                            stoolLeg(x, rear, .79, 0, .73, 1.85, 3.67),
                            stoolLeg(x, rear, .60, .27, 3.48, 2.09, 4.45),
                            stoolLeg(x, rear, .60, 3.48, 6.64, 3.20, 5.8),
                            stoolLeg(x, rear, .60, 6.64, 9.83, 4.51, 6.89),
                            stoolLeg(x, rear, .7, 9.12, 9.48, 6.035, 7.435));
                }
            }
            return stool;
        }

        private static VoxelShape stoolLeg(double x, boolean rear, double halfWidth, double bottom, double top,
                                          double nearZ, double farZ) {
            return box(x - halfWidth, bottom, rear ? 16 - farZ : nearZ,
                    x + halfWidth, top, rear ? 16 - nearZ : farZ);
        }

        @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }
    }

    private final Style style;

    public SchoolChairBlock(Style style, Properties properties) {
        super(style.seat, properties);
        this.style = style;
    }

    @Override public double forwardOffset() { return style.forward; }
    @Override public double seatHeight() { return style.height; }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return style.shapes[RestaurantKitchenBlock.turn(state)];
    }

    //? if >=1.21 {
    public static final MapCodec<SchoolChairBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            StringRepresentable.fromEnum(Style::values).fieldOf("style").forGetter((SchoolChairBlock block) -> block.style),
            propertiesCodec()).apply(instance, SchoolChairBlock::new));
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
