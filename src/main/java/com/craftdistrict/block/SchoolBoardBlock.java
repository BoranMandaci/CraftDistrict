package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Locale;

/** Each board tile owns only its face and its exposed frame edges. */
public final class SchoolBoardBlock extends RotatableDecorationBlock {
    private static final BooleanProperty LEFT = BooleanProperty.create("left"), RIGHT = BooleanProperty.create("right");
    private static final BooleanProperty UP = BlockStateProperties.UP, DOWN = BlockStateProperties.DOWN;

    public enum Style implements StringRepresentable {
        CHALKBOARD(.875, 14.875, 14.375, Shapes.or(
                box(1.25, .1875, 12.875, 14.75, .5, 14.375),
                box(1.25, .5, 12.875, 14.75, .75, 13.1875),
                box(4, .5, 13.5, 5.875, .75, 13.875),
                box(9.125, .5, 13.25, 11.875, .75, 14.3125),
                box(9.21875, .75, 13.3125, 11.78125, 1.125, 14.25))),
        WHITEBOARD(.625, 15, 14.625, Shapes.or(
                box(1.25, .1875, 13.25, 14.75, .5, 14.625),
                box(1.25, .5, 13.25, 14.75, .75, 13.5625),
                box(3.875, .5, 13.875, 6.75, .8125, 14.25),
                box(9.3125, .5, 13.625, 11.9375, .71875, 14.5625),
                box(9.40625, .71875, 13.6875, 11.84375, 1.125, 14.5))),
        SMART_BOARD(.75, 14.625, 14.125, null);

        private final VoxelShape[][] shapes;

        Style(double border, double panel, double frame, VoxelShape tray) {
            shapes = new VoxelShape[16][];
            for (int joins = 0; joins < shapes.length; joins++) {
                VoxelShape shape = box(0, 0, panel, 16, 16, 16);
                if ((joins & 1) == 0) shape = Shapes.or(shape, box(0, 0, frame, border, 16, panel));
                if ((joins & 2) == 0) shape = Shapes.or(shape, box(16 - border, 0, frame, 16, 16, panel));
                if ((joins & 4) == 0) shape = Shapes.or(shape, box(0, 16 - border, frame, 16, 16, panel));
                if ((joins & 8) == 0) shape = Shapes.or(shape, box(0, 0, frame, 16, border, panel));
                // One exposed lower corner per rectangular board, using its existing join flags.
                if (tray != null && (joins & (1 | 8)) == 0) shape = Shapes.or(shape, tray);
                shapes[joins] = RestaurantKitchenBlock.rotations(shape);
            }
        }

        @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }
    }

    private final Style style;

    public SchoolBoardBlock(Style style, Properties properties) {
        super(properties);
        this.style = style;
        registerDefaultState(defaultBlockState().setValue(LEFT, false).setValue(RIGHT, false)
                .setValue(UP, false).setValue(DOWN, false));
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(LEFT, RIGHT, UP, DOWN);
    }

    private boolean connects(BlockState neighbor, Direction facing) {
        return neighbor.is(this) && neighbor.getValue(FACING) == facing;
    }

    @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
        var level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Direction face = context.getClickedFace();
        Direction facing = face;
        BlockState clicked = level.getBlockState(pos.relative(face.getOpposite()));
        if (clicked.is(this) && clicked.getValue(FACING).getAxis() != face.getAxis()) facing = clicked.getValue(FACING);
        if (!facing.getAxis().isHorizontal()) return null;

        BlockState state = defaultBlockState().setValue(FACING, facing);
        if (!canSurvive(state, level, pos)) return null;
        Direction right = facing.getClockWise();
        return state.setValue(LEFT, connectsAt(level, pos.relative(right.getOpposite()), facing))
                .setValue(RIGHT, connectsAt(level, pos.relative(right), facing))
                .setValue(UP, connectsAt(level, pos.above(), facing))
                .setValue(DOWN, connectsAt(level, pos.below(), facing));
    }

    private boolean connectsAt(LevelReader level, BlockPos pos, Direction facing) {
        return level.hasChunkAt(pos) && connects(level.getBlockState(pos), facing);
    }

    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        if (DecorationSupport.isPlaced(state, level, pos)) return true;
        Direction facing = state.getValue(FACING);
        BlockPos wall = pos.relative(facing.getOpposite());
        return level.hasChunkAt(wall) && level.getBlockState(wall).isFaceSturdy(level, wall, facing);
    }

    @Override public BlockState updateShape(BlockState state, Direction direction, BlockState neighbor,
                                            LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        Direction facing = state.getValue(FACING);
        boolean connected = connects(neighbor, facing);
        if (direction == Direction.UP) return state.setValue(UP, connected);
        if (direction == Direction.DOWN) return state.setValue(DOWN, connected);
        if (direction == facing.getCounterClockWise()) return state.setValue(LEFT, connected);
        if (direction == facing.getClockWise()) return state.setValue(RIGHT, connected);
        return super.updateShape(state, direction, neighbor, level, pos, neighborPos);
    }

    @Override public BlockState mirror(BlockState state, Mirror mirror) {
        BlockState mirrored = super.mirror(state, mirror);
        return mirror == Mirror.NONE ? mirrored : mirrored.setValue(LEFT, state.getValue(RIGHT))
                .setValue(RIGHT, state.getValue(LEFT));
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        int joins = (state.getValue(LEFT) ? 1 : 0) | (state.getValue(RIGHT) ? 2 : 0)
                | (state.getValue(UP) ? 4 : 0) | (state.getValue(DOWN) ? 8 : 0);
        return style.shapes[joins][RestaurantKitchenBlock.turn(state)];
    }

    //? if >=1.21 {
    public static final MapCodec<SchoolBoardBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            StringRepresentable.fromEnum(Style::values).fieldOf("style").forGetter((SchoolBoardBlock block) -> block.style),
            propertiesCodec()).apply(instance, SchoolBoardBlock::new));
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
