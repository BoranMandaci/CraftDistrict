package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import com.craftdistrict.entity.Seating;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.InteractionResult;
//? if <1.21 {
/*import net.minecraft.world.InteractionHand;
*///?}
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.BlockHitResult;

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
                box(11.6, 15.3, 5, 14.5, 23, 9.5), box(5.6, 23.6, 5.6, 10.4, 31, 10.4))),
        MIRROR(Shapes.or(box(.5, 0, 3, 15.5, 1.6, 13), box(1, 1.6, 7, 15, 31.6, 9))),
        HEADPHONES(electronicsTable(16, Shapes.or(
                box(3, 16, 5.5, 6.5, 16.5, 10.5), box(9.5, 16, 5.5, 13, 16.5, 10.5),
                box(1.5, 17.9, 6.6, 7.5, 25, 10), box(8.5, 17.9, 6.6, 14.5, 25, 10)))),
        WATCHES(Shapes.or(box(1, 0, 2, 15, 14, 14), box(.5, 14, 1.5, 15.5, 16, 14.5),
                box(1, 16, 2.2, 15, 17.75, 7.7), box(1, 16, 8.3, 15, 19.35, 13.8))),
        EYEWEAR(Shapes.or(box(2, 0, 2, 14, 6, 14), box(3, 6, 3, 13, 30.5, 13),
                box(1.75, 30.5, 1.75, 14.25, 31.5, 14.25)));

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

    /** Legacy primary/secondary cells remain valid; new racks occupy a full 2x2x2 footprint. */
    public static final class RoundRack extends GameFixtureBlock {
        private static final IntegerProperty PART = IntegerProperty.create("part", 0, 8);
        private static final GameFixtureShapes.Layout EXPANDED = packed(2, 2, 2, Shapes.or(
                box(7.8, 0, 7.8, 24.2, 1.08, 24.2), box(15.016, 1.08, 15.016, 16.984, 6.57, 16.984),
                box(4.11, 6.57, 7.8, 27.89, 21.384, 24.2), box(7.8, 6.57, 4.11, 24.2, 21.384, 27.89),
                box(7.8, 21.384, 7.8, 24.2, 24.66, 24.2)), Shapes.empty());

        public RoundRack(Properties properties) { super(Design.ROUND_RACK.layout, properties); }

        @Override protected void addPartProperties(net.minecraft.world.level.block.state.StateDefinition.Builder<net.minecraft.world.level.block.Block, BlockState> builder) {
            super.addPartProperties(builder);
            builder.add(PART);
        }

        @Override protected GameFixtureShapes.Layout layout(BlockState state) {
            return state.getValue(PART) == 0 ? super.layout(state) : EXPANDED;
        }

        @Override protected int partIndex(BlockState state) {
            int part = state.getValue(PART);
            return part == 0 ? super.partIndex(state) : part - 1;
        }

        @Override protected BlockState stateForPart(BlockState state, int index) {
            return super.stateForPart(state, index).setValue(PART, state.getValue(PART) == 0 ? 0 : index + 1);
        }

        @Override protected BlockState getPlacementState(net.minecraft.world.item.context.BlockPlaceContext context) {
            BlockState state = super.getPlacementState(context);
            return state == null ? null : state.setValue(PART, 1);
        }

        //? if >=1.21 {
        public static final MapCodec<RoundRack> CODEC = simpleCodec(RoundRack::new);
        @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
        //?}
    }

    public static class Wide extends GameFixtureBlock.Indexed {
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
                    box(.65, .43, 15.15, 31.35, 31.5, 16), box(1.35, 1.5, 10.2, 30.65, 30.75, 15.15))),
            HANDBAGS(Shapes.or(box(.5, 0, 2, 31.5, 3.8, 14), box(1, 3.8, 2.5, 31, 30.8, 13.5))),
            PHONES(electronicsTable(32, Shapes.or(
                    phone(4), phone(10), phone(16), phone(22), phone(28)))),
            LAPTOPS(electronicsTable(32, Shapes.or(
                    box(2, 16, 3.5, 14, 16.65, 11.5), box(18, 16, 3.5, 30, 16.65, 11.5),
                    box(2, 16.65, 10.8, 14, 23.2, 14.2), box(18, 16.65, 10.8, 30, 23.2, 14.2)))),
            KEYBOARDS(electronicsTable(32, Shapes.or(
                    box(2, 16, 3, 15.5, 17.15, 12), box(16.5, 16, 3, 30, 17.15, 12)))),
            JEWELRY(Shapes.or(box(.75, 0, 2, 31.25, 11, 14), box(.5, 11, 1.5, 31.5, 23, 14.5))),
            BOOKS(Shapes.or(box(1, 0, 1.5, 31, 11, 14.5), box(.5, 11, 1, 31.5, 12, 15),
                    box(1, 12, 1.5, 31, 16, 7), box(1, 12, 7, 31, 21, 10.5), box(1, 12, 10.5, 31, 25, 14.5))),
            SPORTS(Shapes.or(box(.5, 0, 2, 31.5, 1, 14), box(.5, 1, 12.5, 31.5, 32, 14),
                    box(.5, 31, 3, 31.5, 32, 12.5), box(1, 2, 4, 11, 30, 12.5),
                    box(11, 1, 3, 31, 17, 12.5), box(12, 17, 6, 30, 31, 12.5))),
            BALLS(Shapes.or(box(.5, 0, 2, 31.5, 1.5, 14), box(.5, 1.5, 12.5, 31.5, 32, 14),
                    box(1, 1.5, 3, 31, 30, 12.5), box(.5, 30, 9, 31.5, 32, 12.5))),
            TELEVISIONS(Shapes.or(box(1, 0, 2, 31, 10, 14), box(.5, 10, 1.5, 31.5, 11, 14.5),
                    box(4, 11, 5, 7, 13, 11), box(25, 11, 5, 28, 13, 11),
                    box(1, 13, 7, 31, 30.5, 8.5), box(7, 15, 8.5, 25, 24, 10))),
            LUGGAGE(Shapes.or(box(.5, 0, 1.5, 31.5, 2, 14.5),
                    box(.5, 2, 7.8, 31.5, 9.3, 14.5),
                    box(1.4, 2, 2.4, 30, 12.8, 6.95), box(1.4, 9.3, 8.5, 30.5, 25.75, 13.3))),
            CAMERAS(Shapes.or(box(1, 0, 2, 31, 15, 14), box(.5, 15, 1.5, 31.5, 16, 14.5),
                    box(2.1, 16, 4.3, 9.25, 21.15, 11.12), box(12.4, 16, 5.38, 19.6, 19.8, 10.5),
                    box(22.75, 16, 4.22, 29.4, 20.4, 11.72), box(9.72, 16, 2.87, 12.08, 18.71, 5.23),
                    box(19.73, 16, 2.93, 22.27, 19.6, 5.47))),
            CONSOLES(Shapes.or(box(1, 0, 2, 31, 15, 14), box(.5, 15, 1.5, 31.5, 16, 14.5),
                    box(1.0995, 16, 5.7677, 10.4005, 17.775, 13.3008),
                    box(3.0094, 16, 2.6579, 7.5534, 17.0863, 5.4979),
                    box(15.5118, 16, 6.3158, 19.8867, 16.406, 12.7348),
                    box(16.5828, 16.406, 6.7428, 18.8017, 25.73, 12.3848),
                    box(16.1977, 16.714, 6.9388, 16.5828, 19.402, 12.0908),
                    box(16.1977, 25.646, 7.2748, 16.9748, 26.563, 12.0908),
                    box(18.4097, 25.646, 7.2748, 19.1867, 26.563, 12.0908),
                    box(12.1098, 16, 3.0748, 16.3238, 17.106, 6.0008),
                    box(25.2063, 16, 7.5374, 30.0881, 25.7944, 12.4808),
                    box(22.211, 16, 3.6181, 26.8926, 17.3321, 6.7366))),
            VIDEO_GAMES(Shapes.or(box(.5, 0, 2.25, 31.5, 1.6, 14.3),
                    box(.5, 1.6, 2.75, 1.28, 31.65, 14.1), box(30.72, 1.6, 2.75, 31.5, 31.65, 14.1),
                    box(1.28, 1.6, 12.75, 30.72, 29.65, 14.1), box(.5, 29.65, 11.75, 31.5, 32, 14.1),
                    box(1.28, 2.1, 2.83, 30.72, 8.4, 12.75), box(1.28, 9, 2.83, 30.72, 15.3, 12.75),
                    box(1.28, 15.9, 2.83, 30.72, 22.2, 12.75), box(1.28, 22.8, 2.83, 30.72, 29.1, 12.75))),
            HATS(Shapes.or(box(3.25, 0, 2.3, 4.05, 1.65, 14), box(27.25, 0, 2.3, 28.05, 1.65, 14),
                    box(3.31, 1.65, 12.26, 3.99, 29.45, 12.94), box(27.31, 1.65, 12.26, 27.99, 29.45, 12.94),
                    box(3.99, 2.12, 12.32, 27.31, 29.1, 12.94), box(3.65, 29.45, 11.94, 27.65, 32, 12.94),
                    box(3.99, 3.15, 3.25, 27.31, 6.01, 12.22), box(3.99, 8.4, 3.25, 27.31, 11.26, 12.22),
                    box(3.99, 13.65, 3.25, 27.31, 16.51, 12.22), box(3.99, 18.9, 3.25, 27.31, 21.76, 12.22),
                    box(3.99, 24.15, 3.25, 27.31, 27.01, 12.22))),
            TIES(Shapes.or(box(.5, 0, 2.2, 31.5, 1.25, 14), box(.5, 1.25, 3.35, 31.5, 18.55, 14),
                    box(.5, 18.55, 3.35, 1.12, 31.1, 14), box(30.88, 18.55, 3.35, 31.5, 31.1, 14),
                    box(1.12, 18.55, 7.13, 30.88, 31.1, 14), box(.5, 31.1, 3.35, 31.5, 32, 14))),
            HOME_TEXTILES(merchandiseShelf()),
            GIFTS(merchandiseShelf()),
            PHOTO_BOOTH(Shapes.or(box(.5,0,1,10.5,29.7,14.5), box(10.5,0,13.8,31.5,29.7,15.5),
                    box(30,0,1,31.5,29.7,13.8), box(.5,29.7,1,31.5,32,15.5),
                    box(24.5,1.5,1,30,28.8,2.5), box(22.15,0,3.25,30,8.5,13.35),
                    box(29.08,8.5,3.35,30,15,13.3))),
            SHELF(Shapes.or(box(.5, 0, 2, 31.5, 1.5, 14), box(.5, 1.5, 2, 1.5, 31, 14),
                    box(30.5, 1.5, 2, 31.5, 31, 14), box(1.5, 1.5, 3, 30.5, 31, 14),
                    box(.5, 31, 2, 31.5, 32, 14)));

            private static VoxelShape merchandiseShelf() {
                return Shapes.or(box(.5, 0, 2, 31.5, 1.5, 14.5), box(.5,1.5,2,1.4,31,14.5),
                        box(30.6,1.5,2,31.5,31,14.5), box(1.4,1.5,3,30.6,31,14.5),
                        box(.5,31,2,31.5,32,14.5));
            }

            private static VoxelShape phone(int x) {
                return box(x - 1.55, 16, 6, x + 1.55, 22.4, 10);
            }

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

        @Override public VoxelShape getBlockSupportShape(BlockState state, BlockGetter level, BlockPos pos) {
            VoxelShape shape = super.getBlockSupportShape(state, level, pos);
            return (design == Design.SHELF || design == Design.SPORTS || design == Design.HOME_TEXTILES || design == Design.GIFTS || design == Design.PHOTO_BOOTH) && layout(state).height(partIndex(state)) == 1
                    ? DecorationSupport.withTop(shape) : shape;
        }

        //? if >=1.21 {
        public static final MapCodec<Wide> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                StringRepresentable.fromEnum(Design::values).fieldOf("design").forGetter((Wide b) -> b.design),
                propertiesCodec()).apply(instance, Wide::new));
        @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
        //?}
    }

    /** The right-hand bottom cell contains a real seat facing the interior camera. */
    public static final class PhotoBooth extends Wide implements SittableBlock {
        public PhotoBooth(Properties properties) { super(Wide.Design.PHOTO_BOOTH, properties); }
        @Override public boolean isSittable(BlockState state) { return partIndex(state) == 1; }
        @Override public double seatHeight() { return 8.5 / 16; }
        @Override public Direction seatFacing(BlockState state) { return state.getValue(FACING).getCounterClockWise(); }

        private InteractionResult sit(BlockState state, Level level, BlockPos pos, Player player) {
            if (!isSittable(state) || (!level.isClientSide && !isStructureComplete(state, level, pos))) return InteractionResult.PASS;
            return Seating.sit(state, level, pos, player);
        }

        //? if >=1.21 {
        @Override public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
            return sit(state, level, pos, player);
        }
        public static final MapCodec<PhotoBooth> CODEC = simpleCodec(PhotoBooth::new);
        @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
        //?} else {
        /*@Override public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
            return hand == InteractionHand.MAIN_HAND ? sit(state, level, pos, player) : InteractionResult.PASS;
        }
        *///?}

        @Override public void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement, boolean moving) {
            if (isSittable(state) && (!replacement.is(this) || !replacement.equals(state))) Seating.removeAt(level, pos);
            super.onRemove(state, level, pos, replacement, moving);
        }
    }

    private static VoxelShape electronicsTable(int width, VoxelShape devices) {
        return Shapes.or(box(.5, 14, 1, width - .5, 16, 15), box(.5, 0, 1, 2.5, 14, 15),
                box(width - 2.5, 0, 1, width - .5, 14, 15), box(2.5, 10, 10, width - 2.5, 14, 13), devices);
    }

    public static final class Boxes extends CashRegisterBlock {
        private static final VoxelShape[] SHAPES = RestaurantKitchenBlock.rotations(Shapes.or(
                box(1, 0, 4, 9, 9, 12), box(9.2, 0, 5.6, 15, 4.5, 13),
                box(9.85, 4.5, 8.2, 14.35, 12, 11), box(9.85, 0, 2, 14.35, 7.5, 4.8)));

        public Boxes(Properties properties) { super(properties); }

        @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
            return SHAPES[RestaurantKitchenBlock.turn(state)];
        }

        //? if >=1.21 {
        public static final MapCodec<Boxes> CODEC = simpleCodec(Boxes::new);
        @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
        //?}
    }
}
