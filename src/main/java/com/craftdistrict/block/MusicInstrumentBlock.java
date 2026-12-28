package com.craftdistrict.block;

import com.craftdistrict.entity.Seating;
//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Locale;

import static com.craftdistrict.block.GameFixtureShapes.packed;

/** Static stage instruments use the existing linked fixture placement and cached cell shapes. */
public final class MusicInstrumentBlock extends GameFixtureBlock.Indexed {
    private static final IntegerProperty PART = IntegerProperty.create("part", 0, 7);

    public enum Design implements StringRepresentable {
        GRAND_PIANO(packed(2, 2, 2, Shapes.or(
                box(1.8, 0, 4.0, 3.9, 12.6, 6.3), box(28.1, 0, 4.0, 30.2, 12.6, 6.3),
                box(9.1, 0, 27.3, 11.3, 12.6, 29.7), box(14.0, 0, 8.5, 18.0, 12.6, 10.5),
                box(1, 12.0, 1, 31, 16.0, 12), box(1.5, 12.6, 12, 29.8, 16.0, 17),
                box(1.5, 12.6, 17, 27, 16.0, 22), box(2.5, 12.6, 22, 23.5, 16.0, 26.5),
                box(4, 12.6, 26.5, 19.5, 16.0, 29.5), box(6, 12.6, 29.5, 16, 16.0, 31.5)),
                Shapes.or(box(2, 16, 7, 30, 27.5, 22), box(3, 16, 22, 23.5, 25, 29.5),
                        box(10, 15, 7, 22, 20.5, 10.5)))),
        DRUM_KIT(packed(2, 2, 2, Shapes.or(
                box(9.5, 1.0, 5, 22.5, 13.5, 15.5), box(6.7, 12, 9, 14.3, 19.2, 16.6),
                box(17.1, 12, 9.3, 24.7, 19.6, 16.9), box(19.7, 5.5, 18.7, 29.1, 13.5, 28.1),
                box(2.5, 9.5, 18.2, 10.3, 13.1, 26), box(11.7, 0, 24.2, 20.3, 9.1, 31.3),
                box(4.4, 0, 9.4, 5.6, 21.0, 10.6), box(26.4, 0, 5.4, 27.6, 20, 6.6),
                box(3.4, 0, 27, 4.6, 16.4, 28.2)),
                Shapes.or(box(0.7, 20, 5.7, 9.3, 21, 14.3), box(22.2, 19.3, 1.2, 31.8, 20.2, 10.8),
                        box(.8, 15.6, 24.4, 7.2, 16.6, 30.8))));

        private final GameFixtureShapes.Layout layout;
        Design(GameFixtureShapes.Layout layout) { this.layout = layout; }
        @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }
    }

    private final Design design;
    public MusicInstrumentBlock(Design design, Properties properties) { super(design.layout, properties); this.design = design; }
    @Override protected IntegerProperty partProperty() { return PART; }

    //? if >=1.21 {
    private static final MapCodec<MusicInstrumentBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            StringRepresentable.fromEnum(Design::values).fieldOf("design").forGetter((MusicInstrumentBlock b) -> b.design),
            propertiesCodec()).apply(instance, MusicInstrumentBlock::new));
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}

    /** Old two-wide kits keep their saved footprint; new placements are three blocks wide. */
    public static final class DrumKit extends GameFixtureBlock.Resized {
        private static final IntegerProperty PART = IntegerProperty.create("part", 0, 19);
        private static final GameFixtureShapes.Layout WIDE = packed(3, 2, 2, Shapes.or(
                box(16.7, 1, 4.3, 31.3, 15.3, 16.1),
                box(14.8, 16.6, 10.3, 23.2, 21.6, 18.7), box(24.8, 16.25, 10.5, 33.6, 21.9, 19.3),
                box(18.6, 15.68, 14.08, 29.62, 16.09, 15.32),
                box(31.2, 5.5, 18.7, 41.4, 14.4, 28.9), box(8.1, 10.2, 18.5, 16.9, 14.4, 27.3),
                box(20.2, 0, 24.2, 27.8, 9.3, 31.8),
                box(7.3, 0, 6.3, 8.7, 23.7, 7.7), box(39.3, 0, 8.3, 40.7, 22.8, 9.7),
                box(7.3, 0, 21.3, 8.7, 18.7, 22.7)),
                Shapes.or(box(2.1, 23.0, 1.1, 13.9, 23.9, 12.9), box(34, 22.1, 3, 46, 23.1, 15),
                        box(3.7, 17.2, 17.7, 12.3, 18.6, 26.3)));
        public DrumKit(Properties properties) { super(Design.DRUM_KIT.layout, WIDE, properties); }
        @Override protected IntegerProperty partProperty() { return PART; }
        //? if >=1.21 {
        private static final MapCodec<DrumKit> CODEC = simpleCodec(DrumKit::new);
        @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
        //?}
    }

    public static final class Upright extends GameFixtureBlock.Indexed {
        private static final IntegerProperty PART = IntegerProperty.create("part", 0, 3);
        private static final GameFixtureShapes.Layout LAYOUT = packed(2, 1, 1, Shapes.or(
                box(1, 0, 7, 31, 24.3, 15.5), box(1, 12.4, 2.5, 31, 15, 7),
                box(2.0, 0, 3.5, 3.7, 12.5, 5.6), box(28.3, 0, 3.5, 30, 12.5, 5.6),
                box(13.4, .5, 5.3, 18.6, 3, 7)), Shapes.empty());
        public Upright(Properties properties) { super(LAYOUT, properties); }
        @Override protected IntegerProperty partProperty() { return PART; }
        //? if >=1.21 {
        private static final MapCodec<Upright> CODEC = simpleCodec(Upright::new);
        @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
        //?}
    }

    public static final class Guitar extends GameFixtureBlock {
        private static final GameFixtureShapes.Layout LAYOUT = packed(1, 1, 1, Shapes.or(
                box(5.3, 0, 5.5, 10.7, .7, 14.35), box(5.3, .7, 6.4, 10.7, 2.08, 10.1),
                box(4.05, 1.5, 6.65, 11.9, 6.5, 11.2), box(4.05, 6.5, 8.3, 11.9, 10.8, 13),
                box(7.03, 9.5, 10.05, 8.97, 13, 12.65), box(7.08, 13, 11.65, 8.92, 16, 13.95),
                box(7.08, 16, 13.0, 8.92, 18.45, 14.8), box(5.95, 18.1, 13.4, 10.1, 21.7, 15.9),
                box(7.6, .55, 12.83, 8.4, 11.16, 13.35)), Shapes.empty());
        public Guitar(Properties properties) { super(LAYOUT, properties); }
        //? if >=1.21 {
        private static final MapCodec<Guitar> CODEC = simpleCodec(Guitar::new);
        @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
        //?}
    }

    public static final class Bench extends GameFixtureBlock.Resized implements SittableBlock {
        private static final IntegerProperty PART = IntegerProperty.create("part", 0, 2);
        private static final VoxelShape BODY = Shapes.or(
                box(.9, 7, 3.5, 15.1, 9, 12.5), box(1.7, 0, 4.1, 3.1, 7, 5.6),
                box(12.9, 0, 4.1, 14.3, 7, 5.6), box(1.7, 0, 10.4, 3.1, 7, 11.9),
                box(12.9, 0, 10.4, 14.3, 7, 11.9));
        private static final GameFixtureShapes.Layout SINGLE = packed(1, 1, 0, BODY, Shapes.empty());
        private static final GameFixtureShapes.Layout CENTERED = packed(2, 1, 0, BODY.move(.5, 0, 0), Shapes.empty());
        public Bench(Properties properties) { super(SINGLE, CENTERED, properties); }
        @Override protected IntegerProperty partProperty() { return PART; }
        @Override public double seatHeight() { return 9.0 / 16; }
        @Override public double lateralOffset(BlockState state) { return state.getValue(PART) == 0 ? 0 : .5; }

        private InteractionResult sit(BlockState state, Level level, BlockPos pos, Player player) {
            if (!level.isClientSide && !isStructureComplete(state, level, pos)) return InteractionResult.PASS;
            BlockPos origin = structureOrigin(state, pos);
            return Seating.sit(stateForPart(state, 0), level, origin, player);
        }
        //? if >=1.21 {
        @Override public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
            return sit(state, level, pos, player);
        }
        //?} else {
        /*@Override public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
            return hand == InteractionHand.MAIN_HAND ? sit(state, level, pos, player) : InteractionResult.PASS;
        }
        *///?}
        @Override public void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement, boolean moving) {
            if (!replacement.is(this) || replacement.getValue(FACING) != state.getValue(FACING)
                    || replacement.getValue(PART) != state.getValue(PART)) Seating.removeAt(level, structureOrigin(state, pos));
            super.onRemove(state, level, pos, replacement, moving);
        }
        //? if >=1.21 {
        private static final MapCodec<Bench> CODEC = simpleCodec(Bench::new);
        @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
        //?}
    }
}
