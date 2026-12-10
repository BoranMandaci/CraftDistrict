package com.craftdistrict.block;

import com.craftdistrict.entity.Seating;
//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
//? if <1.21 {
/*import net.minecraft.world.InteractionHand;
*///?}
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Locale;

/** Static game fixtures with cached shapes for the cells each model occupies. */
public abstract class GameFixtureBlock extends MultiBlockDecorationBlock {
    private final GameFixtureShapes.Layout layout;

    GameFixtureBlock(GameFixtureShapes.Layout layout, Properties properties) {
        super(properties);
        this.layout = layout;
    }

    @Override protected final int partCount() { return layout.size(); }
    protected GameFixtureShapes.Layout layout(BlockState state) { return layout; }
    @Override protected final int partCount(BlockState state) { return layout(state).size(); }

    @Override protected final BlockPos partOffset(BlockState state, int index) {
        GameFixtureShapes.Layout layout = layout(state);
        Direction front = state.getValue(FACING);
        return BlockPos.ZERO.relative(front.getClockWise(), layout.column(index))
                .relative(front.getOpposite(), layout.row(index)).above(layout.height(index));
    }

    @Override public final boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return DecorationSupport.isPlaced(state, level, pos)
                || supportsPart(state, level, pos.below(layout(state).height(partIndex(state)) + 1));
    }

    protected boolean supportsPart(BlockState state, LevelReader level, BlockPos floor) {
        return GymEquipmentBlock.supported(level, floor, Direction.UP);
    }

    @Override public final BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
                                                  LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        GameFixtureShapes.Layout layout = layout(state);
        Direction front = state.getValue(FACING);
        int index = partIndex(state);
        int x = layout.column(index), z = layout.row(index), y = layout.height(index);
        if (side.getAxis().isVertical()) y += side.getStepY();
        else if (side.getAxis() == front.getAxis()) z += side == front ? -1 : 1;
        else x += side == front.getClockWise() ? 1 : -1;
        int linked = layout.partAt(x, z, y);
        if (linked >= 0 && !matchesStructurePart(neighbor, stateForPart(state, linked))
                && !isRemovingLinkedStructure(state, level, pos)) {
            return Blocks.AIR.defaultBlockState();
        }
        return super.updateShape(state, side, neighbor, level, pos, neighborPos);
    }

    @Override public BlockState mirror(BlockState state, Mirror mirror) {
        BlockState mirrored = super.mirror(state, mirror);
        GameFixtureShapes.Layout layout = layout(state);
        if (mirror == Mirror.NONE || layout.width() == 1) return mirrored;
        int index = partIndex(state);
        int x = layout.width() - 1 - layout.column(index);
        return stateForPart(mirrored, layout.partAt(x, layout.row(index), layout.height(index)));
    }

    @Override public final VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return layout(state).outline()[partIndex(state)][RestaurantKitchenBlock.turn(state)];
    }

    @Override public final VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return layout(state).collision()[partIndex(state)][RestaurantKitchenBlock.turn(state)];
    }

    public static final class Cabinet extends GameFixtureBlock {
        public enum Design implements StringRepresentable {
            CLAW(GameFixtureShapes.CLAW), COIN_PUSHER(GameFixtureShapes.COIN_PUSHER);

            private final GameFixtureShapes.Layout layout;
            Design(GameFixtureShapes.Layout layout) { this.layout = layout; }
            @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }
        }

        private final Design design;

        public Cabinet(Design design, Properties properties) {
            super(design.layout, properties);
            this.design = design;
        }

        //? if >=1.21 {
        public static final MapCodec<Cabinet> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                StringRepresentable.fromEnum(Design::values).fieldOf("design").forGetter((Cabinet block) -> block.design),
                propertiesCodec()).apply(instance, Cabinet::new));
        @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
        //?}
    }

    abstract static class Indexed extends GameFixtureBlock {
        Indexed(GameFixtureShapes.Layout layout, Properties properties) { super(layout, properties); }

        protected abstract IntegerProperty partProperty();
        protected int firstPart(BlockState state) { return 0; }

        @Override protected void addPartProperties(StateDefinition.Builder<Block, BlockState> builder) {
            builder.add(partProperty());
        }

        @Override protected final int partIndex(BlockState state) { return state.getValue(partProperty()) - firstPart(state); }
        @Override protected final BlockState stateForPart(BlockState state, int index) {
            return state.setValue(partProperty(), firstPart(state) + index);
        }
    }

    /** Existing part values keep their original size; placement starts in the expanded range. */
    abstract static class Resized extends Indexed {
        private final GameFixtureShapes.Layout expanded;
        private final int expandedStart;

        Resized(GameFixtureShapes.Layout legacy, GameFixtureShapes.Layout expanded, Properties properties) {
            super(legacy, properties);
            this.expanded = expanded;
            expandedStart = legacy.size();
        }

        @Override protected final int firstPart(BlockState state) {
            return state.getValue(partProperty()) >= expandedStart ? expandedStart : 0;
        }

        @Override protected final GameFixtureShapes.Layout layout(BlockState state) {
            return firstPart(state) == 0 ? super.layout(state) : expanded;
        }

        @Override protected final BlockState getPlacementState(BlockPlaceContext context) {
            return super.getPlacementState(context).setValue(partProperty(), expandedStart);
        }
    }

    public static final class Racing extends Indexed implements SittableBlock {
        private static final IntegerProperty PART = IntegerProperty.create("part", 0, 2);

        public Racing(Properties properties) { super(GameFixtureShapes.RACING, properties); }
        @Override protected IntegerProperty partProperty() { return PART; }
        @Override public boolean isSittable(BlockState state) { return partIndex(state) == 0; }
        @Override public double seatHeight() { return 5.84 / 16; }
        @Override public double forwardOffset() { return 1.5 / 16; }
        @Override public Direction seatFacing(BlockState state) { return state.getValue(FACING).getOpposite(); }

        private InteractionResult sit(BlockState state, Level level, BlockPos pos, Player player) {
            if (!isSittable(state) || (!level.isClientSide && !isStructureComplete(state, level, pos))) {
                return InteractionResult.PASS;
            }
            return Seating.sit(state, level, pos, player);
        }

        //? if >=1.21 {
        @Override public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
            return sit(state, level, pos, player);
        }

        public static final MapCodec<Racing> CODEC = simpleCodec(Racing::new);
        @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
        //?} else {
        /*@Override public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
            return hand == InteractionHand.MAIN_HAND ? sit(state, level, pos, player) : InteractionResult.PASS;
        }
        *///?}

        @Override public void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement, boolean moving) {
            if (isSittable(state) && (!replacement.is(this) || !isSittable(replacement)
                    || replacement.getValue(FACING) != state.getValue(FACING))) {
                Seating.removeAt(level, pos);
            }
            super.onRemove(state, level, pos, replacement, moving);
        }
    }

    public static final class Dance extends Indexed {
        private static final IntegerProperty PART = IntegerProperty.create("part", 0, 5);

        public Dance(Properties properties) { super(GameFixtureShapes.DANCE, properties); }
        @Override protected IntegerProperty partProperty() { return PART; }

        //? if >=1.21 {
        public static final MapCodec<Dance> CODEC = simpleCodec(Dance::new);
        @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
        //?}
    }

    public static final class Basketball extends Resized {
        private static final IntegerProperty PART = IntegerProperty.create("part", 0, 12);

        public Basketball(Properties properties) {
            super(GameFixtureShapes.BASKETBALL_ARCADE, GameFixtureShapes.BASKETBALL_ARCADE_EXPANDED, properties);
        }
        @Override protected IntegerProperty partProperty() { return PART; }

        //? if >=1.21 {
        public static final MapCodec<Basketball> CODEC = simpleCodec(Basketball::new);
        @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
        //?}
    }

    public static final class CardTable extends Resized {
        private static final IntegerProperty PART = IntegerProperty.create("part", 0, 4);

        public CardTable(Properties properties) {
            super(GameFixtureShapes.CARD_TABLE_LEGACY, GameFixtureShapes.CARD_TABLE, properties);
        }
        @Override protected IntegerProperty partProperty() { return PART; }

        //? if >=1.21 {
        public static final MapCodec<CardTable> CODEC = simpleCodec(CardTable::new);
        @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
        //?}
    }

    public static final class Table extends Indexed {
        private static final IntegerProperty PART = IntegerProperty.create("part", 0, 3);

        public enum Design implements StringRepresentable {
            SHUFFLEBOARD(GameFixtureShapes.SHUFFLEBOARD), TABLETOP_RPG(GameFixtureShapes.TABLETOP_RPG);

            private final GameFixtureShapes.Layout layout;
            Design(GameFixtureShapes.Layout layout) { this.layout = layout; }
            @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }
        }

        private final Design design;

        public Table(Design design, Properties properties) {
            super(design.layout, properties);
            this.design = design;
        }

        @Override protected IntegerProperty partProperty() { return PART; }

        //? if >=1.21 {
        public static final MapCodec<Table> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                StringRepresentable.fromEnum(Design::values).fieldOf("design").forGetter((Table block) -> block.design),
                propertiesCodec()).apply(instance, Table::new));
        @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
        //?}
    }
}
