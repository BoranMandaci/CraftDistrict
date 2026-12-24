package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
//?}
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Locale;

import static com.craftdistrict.block.GameFixtureShapes.packed;

/** Store fixtures share the linked placement, rotation and per-cell collision of the other displays. */
public final class MallDisplayBlock extends GameFixtureBlock {
    public enum Design implements StringRepresentable {
        ROUND_RACK(Shapes.or(box(3, 0, 3, 13, .9, 13), box(7.4, .9, 7.4, 8.6, 5.5, 8.6),
                box(.75, 5.5, 3, 15.25, 18, 13), box(3, 5.5, .75, 13, 18, 15.25),
                box(3, 18, 3, 13, 20.75, 13))),
        MANNEQUIN(Shapes.or(box(2, 0, 2, 14, .65, 14), box(4.4, .65, 3.4, 7.6, 3.4, 9),
                box(8.4, .65, 5.5, 11.6, 3.4, 11), box(4.4, 3.4, 5.5, 11.6, 15.3, 11),
                box(2.4, 11.5, 4.5, 4.4, 23.5, 9.7), box(4.4, 15.3, 5.3, 11.6, 23.6, 11),
                box(11.6, 15.3, 5, 14.5, 23, 9.5), box(5.6, 23.6, 5.6, 10.4, 31, 10.4)));

        private final GameFixtureShapes.Layout layout;
        Design(VoxelShape body) { layout = packed(1, 1, 1, body, Shapes.empty()); }
        @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }
    }

    private final Design design;
    public MallDisplayBlock(Design design, Properties properties) {
        super(design.layout, properties);
        this.design = design;
    }

    //? if >=1.21 {
    public static final MapCodec<MallDisplayBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            StringRepresentable.fromEnum(Design::values).fieldOf("design").forGetter((MallDisplayBlock b) -> b.design),
            propertiesCodec()).apply(instance, MallDisplayBlock::new));
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}

    public static final class Wide extends GameFixtureBlock.Indexed {
        private static final IntegerProperty PART = IntegerProperty.create("part", 0, 3);
        public enum Design implements StringRepresentable {
            CLOTHING_RACK(Shapes.or(box(.6, 0, 1.2, 31.4, 1.12, 14.8),
                    box(.8, 1.12, 1.4, 1.44, 24.28, 2.08), box(.8, 1.12, 13.92, 1.44, 24.28, 14.6),
                    box(30.56, 1.12, 1.4, 31.2, 24.28, 2.08), box(30.56, 1.12, 13.92, 31.2, 24.28, 14.6),
                    box(1.6, 3, 2.25, 30.4, 21, 13.75), box(1, 21, 7.5, 31, 23, 8.5),
                    box(.8, 24.28, 1.4, 31.2, 24.92, 2.08), box(.8, 24.28, 13.92, 31.2, 24.92, 14.6),
                    box(.8, 24.28, 2.08, 1.44, 24.92, 13.92), box(30.56, 24.28, 2.08, 31.2, 24.92, 13.92))),
            FOLDED_CLOTHES(Shapes.or(box(9.7, 0, 1.4, 22.3, 18.1, 14.6),
                    box(.06, 1, 1.6, 9.7, 16.5, 14.4), box(22.3, 1, 1.6, 31.94, 16.5, 14.4),
                    box(6.6, 18.1, 1.1, 25.4, 18.8, 14.9), box(7, 18.8, 2, 16, 25.2, 13.5),
                    box(16, 18.8, 2, 24.8, 23.4, 13.5))),
            SHOES(Shapes.or(box(.3, 0, 9, 1.7, .43, 16), box(30.3, 0, 9, 31.7, .43, 16),
                    box(.65, .43, 15.15, 31.35, 31.5, 16), box(1.35, 1.5, 10.2, 30.65, 30.75, 15.15)));

            private final GameFixtureShapes.Layout layout;
            Design(VoxelShape body) { layout = packed(2, 1, 1, body, Shapes.empty()); }
            @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }
        }

        private final Design design;
        public Wide(Design design, Properties properties) {
            super(design.layout, properties);
            this.design = design;
        }
        @Override protected IntegerProperty partProperty() { return PART; }

        //? if >=1.21 {
        public static final MapCodec<Wide> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                StringRepresentable.fromEnum(Design::values).fieldOf("design").forGetter((Wide b) -> b.design),
                propertiesCodec()).apply(instance, Wide::new));
        @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
        //?}
    }
}
