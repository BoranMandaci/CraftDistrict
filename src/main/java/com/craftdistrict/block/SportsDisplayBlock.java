package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Locale;

/** Two-column fixtures with cached shapes and a legacy layout for placed blocks. */
public final class SportsDisplayBlock extends MultiBlockDecorationBlock {
    private static final IntegerProperty PART = IntegerProperty.create("part", 0, 4);

    public enum Design implements StringRepresentable {
        TROPHY_DISPLAY(true, OutdoorSportsShapes.TROPHY_DISPLAY_LEGACY, OutdoorSportsShapes.TROPHY_DISPLAY),
        REFEREE_CHAIR(false, OutdoorSportsShapes.REFEREE_CHAIR_LEGACY, OutdoorSportsShapes.REFEREE_CHAIR);

        private final boolean across;
        private final VoxelShape[][] oldShapes;
        private final VoxelShape[][] shapes;

        Design(boolean across, VoxelShape[][] oldShapes, VoxelShape[][] shapes) {
            this.across = across;
            this.oldShapes = oldShapes;
            this.shapes = shapes;
        }

        @Override public String getSerializedName() {
            return name().toLowerCase(Locale.ROOT);
        }
    }

    private final Design design;

    public SportsDisplayBlock(Design design, Properties properties) {
        super(properties);
        this.design = design;
    }

    @Override protected void addPartProperties(StateDefinition.Builder<Block, BlockState> builder) {
        super.addPartProperties(builder);
        builder.add(PART);
    }

    @Override protected BlockState getPlacementState(BlockPlaceContext context) {
        return super.getPlacementState(context).setValue(PART, 1);
    }

    private static boolean legacy(BlockState state) {
        return state.getValue(PART) == 0;
    }

    @Override protected int partCount(BlockState state) {
        return legacy(state) ? 2 : 4;
    }

    @Override protected int partIndex(BlockState state) {
        return legacy(state) ? super.partIndex(state) : state.getValue(PART) - 1;
    }

    @Override protected BlockState stateForPart(BlockState state, int index) {
        return legacy(state) ? super.stateForPart(state, index)
                : state.setValue(PART, index + 1).setValue(PRIMARY, index < 2);
    }

    private Direction otherColumn(BlockState state) {
        Direction facing = state.getValue(FACING);
        return design.across ? facing.getClockWise() : facing.getOpposite();
    }

    @Override protected BlockPos partOffset(BlockState state, int index) {
        if (legacy(state)) {
            return BlockPos.ZERO.above(index);
        }
        return BlockPos.ZERO.relative(otherColumn(state), index % 2).above(index / 2);
    }

    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        int partHeight = legacy(state) ? partIndex(state) : partIndex(state) / 2;
        return DecorationSupport.isPlaced(state, level, pos)
                || GymEquipmentBlock.supported(level, pos.below(partHeight + 1), Direction.UP);
    }

    @Override public BlockState updateShape(BlockState state, Direction direction, BlockState neighbor,
                                            LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        int part = partIndex(state);
        int partner = -1;
        if (legacy(state)) {
            if (direction == (part == 0 ? Direction.UP : Direction.DOWN)) partner = part ^ 1;
        } else if (direction == (part < 2 ? Direction.UP : Direction.DOWN)) {
            partner = part ^ 2;
        } else {
            Direction column = otherColumn(state);
            if (direction == (part % 2 == 0 ? column : column.getOpposite())) partner = part ^ 1;
        }
        if (partner >= 0 && neighbor != stateForPart(state, partner)
                && !isRemovingLinkedStructure(state, level, pos)) {
            return Blocks.AIR.defaultBlockState();
        }
        return super.updateShape(state, direction, neighbor, level, pos, neighborPos);
    }

    @Override public BlockState mirror(BlockState state, Mirror mirror) {
        BlockState mirrored = super.mirror(state, mirror);
        return mirror == Mirror.NONE || legacy(state) || !design.across
                ? mirrored : stateForPart(mirrored, partIndex(state) ^ 1);
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        VoxelShape[][] layout = legacy(state) ? design.oldShapes : design.shapes;
        return layout[partIndex(state)][RestaurantKitchenBlock.turn(state)];
    }

    //? if >=1.21 {
    public static final MapCodec<SportsDisplayBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            StringRepresentable.fromEnum(Design::values).fieldOf("design").forGetter((SportsDisplayBlock block) -> block.design),
            propertiesCodec()).apply(instance, SportsDisplayBlock::new));

    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
