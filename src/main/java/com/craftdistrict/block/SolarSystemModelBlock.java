package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Six floor sections and four upper sections occupied by the tall planet assemblies. */
public final class SolarSystemModelBlock extends MultiBlockDecorationBlock {
    private static final BlockPos[] CELLS = {
            new BlockPos(0, 0, 0), new BlockPos(1, 0, 0), new BlockPos(2, 0, 0),
            new BlockPos(0, 0, 1), new BlockPos(1, 0, 1), new BlockPos(2, 0, 1),
            new BlockPos(0, 1, 0), new BlockPos(1, 1, 0), new BlockPos(2, 1, 0), new BlockPos(1, 1, 1)};
    // State zero remains the compact model in worlds that already contain it.
    private static final IntegerProperty PART = IntegerProperty.create("part", 0, CELLS.length);
    private static final double DISPLAY_BASE_HEIGHT = 4.66;
    private static final VoxelShape[] COMPACT = cell(
            box(1, 0, 1.5, 15, 1.4, 14.5),
            box(1.4, 1.4, 2.5, 13.15, 4.85, 14),
            box(6, 4.85, 6, 10, 9.18, 10),
            box(7.48, 2.3, 4.72, 8.52, 5.55, 5.88), box(9.72, 2.65, 4.73, 11.35, 6.27, 6.3),
            box(11.6, 2.95, 7.12, 13.3, 6.72, 8.88), box(10.78, 3.25, 10.78, 12.03, 6.88, 12.03),
            box(6.64, 3.6, 12.06, 9.36, 8.25, 14.84), box(2.2, 3.9, 10.2, 5.8, 8.42, 13.8),
            box(.95, 4.25, 7.1, 2.75, 8.59, 8.9), box(2.45, 4.55, 2.45, 4.25, 8.98, 4.25));
    private static final VoxelShape[][] EXHIBIT = {
        cell(base(.56, .6, 16, 16),
                box(2.566, 9.24, 15.74, 16, 10.358, 16),
                box(2.566, 10.048, 12.006, 3.087, 10.358, 15.74),
                box(2.521, 10.358, 11.961, 3.132, 13.36, 12.572),
                box(1.206, 13.36, 10.646, 4.447, 16, 13.887)),
        cell(base(0, .6, 16, 16),
                box(4.3, 2.76, .42, 11.7, 3.48, .6),
                box(6.25, DISPLAY_BASE_HEIGHT, 14.28, 9.75, 11.4, 16),
                box(3.3, 11.4, 11.3, 12.7, 16, 16),
                box(7.78, 7.22, 9.43, 8.22, 7.53, 15),
                box(7.738, 7.53, 9.388, 8.262, 10.76, 9.912),
                box(7.17, 10.76, 8.82, 8.83, 12.42, 10.48),
                box(0, 7.624, 15.74, 16, 10.358, 16),
                box(1.498, 7.624, 10.509, 1.939, 7.934, 15.78),
                box(1.413, 7.934, 10.424, 2.024, 11.98, 11.035),
                box(.518, 11.98, 9.529, 2.919, 14.38, 11.93)),
        cell(base(0, .6, 15.44, 16),
                box(0, 8.028, 15.74, 10.384, 9.954, 16),
                box(1.113, 12.27, 14.986, 3.874, 15.03, 16),
                box(3.126, 8.836, 7.767, 3.647, 9.146, 15.74),
                box(3.081, 9.146, 7.722, 3.692, 13.48, 8.333),
                box(.586, 13.48, 5.227, 6.187, 16, 10.828)),
        cell(base(.56, 0, 16, 15.4),
                box(2.566, 9.24, 0, 16, 10.358, .26),
                box(11.849, 9.24, .26, 12.37, 9.55, 10.967),
                box(11.804, 9.55, 10.401, 12.415, 11.3, 11.012),
                box(9.959, 11.3, 8.556, 14.26, 15.6, 12.857),
                box(8.699, 13.33, 7.296, 15.52, 13.57, 14.117)),
        cell(base(0, 0, 16, 15.4),
                box(6.25, DISPLAY_BASE_HEIGHT, 0, 9.75, 11.4, 1.72),
                box(3.3, 11.4, 0, 12.7, 16, 4.7),
                box(0, 7.624, 0, 16, 10.358, .26),
                box(5.285, 8.432, .22, 5.726, 8.742, 11.958),
                box(5.2, 8.742, 11.432, 5.811, 11.84, 12.043),
                box(4.495, 11.84, 10.727, 6.516, 13.86, 12.748)),
        cell(base(0, 0, 15.44, 15.4),
                box(0, 8.028, 0, 10.384, 9.954, .26),
                box(2.273, 8.028, .22, 2.714, 8.338, .587),
                box(2.188, 8.338, .061, 2.799, 12.27, .672),
                box(1.113, 12.27, 0, 3.874, 15.03, 1.747),
                box(9.863, 9.644, .26, 10.384, 9.954, 4.445),
                box(9.818, 9.954, 3.879, 10.429, 12.39, 4.49),
                box(8.483, 12.39, 2.544, 11.764, 15.67, 5.825)),
        cell(box(1.352, 0, 10.792, 4.301, .6, 13.741)),
        cell(box(3.3, 0, 11.3, 12.7, 4.8, 16)),
        cell(box(.586, 0, 5.227, 6.187, 3.08, 10.828)),
        cell(box(3.3, 0, 0, 12.7, 4.8, 4.7)),
    };

    public SolarSystemModelBlock(Properties properties) { super(properties); }

    private static VoxelShape base(double minX, double minZ, double maxX, double maxZ) {
        return box(minX, 0, minZ, maxX, DISPLAY_BASE_HEIGHT, maxZ);
    }

    private static VoxelShape[] cell(VoxelShape first, VoxelShape... rest) {
        return RestaurantKitchenBlock.rotations(Shapes.or(first, rest));
    }

    @Override protected void addPartProperties(StateDefinition.Builder<Block, BlockState> builder) { builder.add(PART); }

    @Override protected BlockState getPlacementState(BlockPlaceContext context) {
        return super.getPlacementState(context).setValue(PART, 1);
    }

    private static boolean compact(BlockState state) { return state.getValue(PART) == 0; }

    @Override protected int partCount(BlockState state) { return compact(state) ? 1 : CELLS.length; }
    @Override protected int partIndex(BlockState state) { return Math.max(0, state.getValue(PART) - 1); }
    @Override protected BlockState stateForPart(BlockState state, int index) {
        return compact(state) ? state : state.setValue(PART, index + 1);
    }

    @Override protected BlockPos partOffset(BlockState state, int index) {
        BlockPos cell = CELLS[index];
        Direction front = state.getValue(FACING);
        return BlockPos.ZERO.relative(front.getClockWise(), cell.getX())
                .relative(front.getOpposite(), cell.getZ()).above(cell.getY());
    }

    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return DecorationSupport.isPlaced(state, level, pos)
                || GymEquipmentBlock.supported(level, pos.below(CELLS[partIndex(state)].getY() + 1), Direction.UP);
    }

    @Override public BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
                                            LevelAccessor level, BlockPos pos, BlockPos otherPos) {
        if (!compact(state)) {
            BlockPos cell = CELLS[partIndex(state)];
            Direction front = state.getValue(FACING);
            int x = cell.getX(), y = cell.getY(), z = cell.getZ();
            if (side.getAxis().isVertical()) y += side.getStepY();
            else if (side.getAxis() == front.getAxis()) z += side == front ? -1 : 1;
            else x += side == front.getClockWise() ? 1 : -1;
            int next = cellIndex(x, y, z);
            if (next >= 0 && neighbor != stateForPart(state, next)
                    && !isRemovingLinkedStructure(state, level, pos)) return Blocks.AIR.defaultBlockState();
        }
        return super.updateShape(state, side, neighbor, level, pos, otherPos);
    }

    private static int cellIndex(int x, int y, int z) {
        for (int i = 0; i < CELLS.length; i++) {
            BlockPos cell = CELLS[i];
            if (cell.getX() == x && cell.getY() == y && cell.getZ() == z) return i;
        }
        return -1;
    }

    @Override public BlockState mirror(BlockState state, Mirror mirror) {
        BlockState mirrored = super.mirror(state, mirror);
        if (mirror == Mirror.NONE || compact(state)) return mirrored;
        BlockPos cell = CELLS[partIndex(state)];
        return stateForPart(mirrored, cellIndex(2 - cell.getX(), cell.getY(), cell.getZ()));
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        int turn = RestaurantKitchenBlock.turn(state);
        return compact(state) ? COMPACT[turn] : EXHIBIT[partIndex(state)][turn];
    }

    //? if >=1.21 {
    public static final MapCodec<SolarSystemModelBlock> CODEC = simpleCodec(SolarSystemModelBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
