package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

import java.util.Locale;

public final class BowlingPinsBlock extends GameFixtureBlock.Indexed {
    private enum Alignment implements StringRepresentable {
        CENTER, FIRST_COLUMN, SECOND_COLUMN;

        @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }

        Alignment mirrored() {
            return switch (this) {
                case CENTER -> CENTER;
                case FIRST_COLUMN -> SECOND_COLUMN;
                case SECOND_COLUMN -> FIRST_COLUMN;
            };
        }
    }

    private static final IntegerProperty PART = IntegerProperty.create("part", 0, 3);
    private static final EnumProperty<Alignment> ALIGNMENT = EnumProperty.create("alignment", Alignment.class);

    //? if >=1.21 {
    public static final MapCodec<BowlingPinsBlock> CODEC = simpleCodec(BowlingPinsBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}

    public BowlingPinsBlock(Properties properties) {
        super(BowlingShapes.PINS_CENTER, properties);
        registerDefaultState(defaultBlockState().setValue(ALIGNMENT, Alignment.CENTER));
    }

    @Override protected IntegerProperty partProperty() { return PART; }

    @Override protected void addPartProperties(StateDefinition.Builder<Block, BlockState> builder) {
        super.addPartProperties(builder);
        builder.add(ALIGNMENT);
    }

    @Override protected GameFixtureShapes.Layout layout(BlockState state) {
        return switch (state.getValue(ALIGNMENT)) {
            case CENTER -> super.layout(state);
            case FIRST_COLUMN -> BowlingShapes.PINS_FIRST;
            case SECOND_COLUMN -> BowlingShapes.PINS_SECOND;
        };
    }

    @Override protected BlockState getPlacementState(BlockPlaceContext context) {
        BlockState state = super.getPlacementState(context);
        Direction facing = state.getValue(FACING);
        LevelReader level = context.getLevel();
        BlockPos floor = context.getClickedPos().below();
        Alignment alignment = laneAlignment(level, floor, facing);
        // The 2x2 footprint straddles a lane tile and one gutter tile. In a matched
        // lane, center the formation on the middle lane tile, between the two gutters.
        if (alignment != laneAlignment(level, floor.relative(facing.getOpposite()), facing)) alignment = Alignment.CENTER;
        return state.setValue(ALIGNMENT, alignment);
    }

    private static Alignment laneAlignment(LevelReader level, BlockPos floor, Direction facing) {
        Direction right = facing.getClockWise();
        BlockPos next = floor.relative(right);
        if (!level.hasChunkAt(floor) || !level.hasChunkAt(next)) return Alignment.CENTER;
        BlockState first = level.getBlockState(floor);
        BlockState second = level.getBlockState(next);
        if (BowlingSurfaceBlock.laneAlong(first, facing.getAxis()) && BowlingSurfaceBlock.woodToward(second, right.getOpposite()))
            return Alignment.FIRST_COLUMN;
        if (BowlingSurfaceBlock.laneAlong(second, facing.getAxis()) && BowlingSurfaceBlock.woodToward(first, right))
            return Alignment.SECOND_COLUMN;
        return Alignment.CENTER;
    }

    @Override protected boolean supportsPart(BlockState state, LevelReader level, BlockPos floor) {
        if (super.supportsPart(state, level, floor)) return true;
        Alignment alignment = state.getValue(ALIGNMENT);
        if (alignment == Alignment.CENTER || !level.hasChunkAt(floor)) return false;
        boolean first = layout(state).column(partIndex(state)) == 0;
        if (first == (alignment == Alignment.FIRST_COLUMN)) return false;
        Direction right = state.getValue(FACING).getClockWise();
        return BowlingSurfaceBlock.woodToward(level.getBlockState(floor), first ? right : right.getOpposite());
    }

    @Override public BlockState mirror(BlockState state, Mirror mirror) {
        BlockState mirrored = super.mirror(state, mirror);
        return mirror == Mirror.NONE ? mirrored : mirrored.setValue(ALIGNMENT, state.getValue(ALIGNMENT).mirrored());
    }
}
