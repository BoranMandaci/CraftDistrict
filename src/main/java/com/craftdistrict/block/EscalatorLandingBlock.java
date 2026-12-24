package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
//?}
import com.craftdistrict.item.WrenchItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.Half;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** A one-and-a-half-block approach with moving transition steps and a stationary comb plate. */
public final class EscalatorLandingBlock extends MultiBlockDecorationBlock {
    public static final BooleanProperty UPPER = BooleanProperty.create("upper");
    public static final BooleanProperty EXTENDED = BooleanProperty.create("extended");
    public static final BooleanProperty DESCENDING = EscalatorBlock.DESCENDING;
    public static final BooleanProperty LEFT_OPEN = EscalatorBlock.LEFT_OPEN;
    public static final BooleanProperty RIGHT_OPEN = EscalatorBlock.RIGHT_OPEN;
    private static final VoxelShape[][][][] SHAPES = createShapes();
    private static final AABB[][][][] MOVING = createMovingSurfaces();

    public EscalatorLandingBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(UPPER, false).setValue(EXTENDED, false)
                .setValue(DESCENDING, false).setValue(LEFT_OPEN, false).setValue(RIGHT_OPEN, false));
    }

    @Override
    protected void addPartProperties(StateDefinition.Builder<Block, BlockState> builder) {
        super.addPartProperties(builder);
        builder.add(UPPER, EXTENDED, DESCENDING, LEFT_OPEN, RIGHT_OPEN);
    }

    @Override protected int partCount(BlockState state) { return state.getValue(EXTENDED) ? 2 : 1; }
    @Override protected int partIndex(BlockState state) { return state.getValue(EXTENDED) ? super.partIndex(state) : 0; }
    @Override protected Direction getExtensionDirection(BlockState state) {
        Direction facing = state.getValue(FACING);
        return state.getValue(UPPER) ? facing : facing.getOpposite();
    }

    @Override
    protected boolean matchesStructurePart(BlockState actual, BlockState expected) {
        return actual.is(this) && actual.getValue(FACING) == expected.getValue(FACING)
                && actual.getValue(UPPER) == expected.getValue(UPPER)
                && actual.getValue(EXTENDED) == expected.getValue(EXTENDED)
                && actual.getValue(PRIMARY) == expected.getValue(PRIMARY);
    }

    @Override
    protected BlockState getPlacementState(BlockPlaceContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Direction facing = context.getHorizontalDirection();
        BlockState preferred = defaultBlockState().setValue(FACING, facing).setValue(EXTENDED, true);
        for (Direction direction : new Direction[]{facing, facing.getClockWise(),
                facing.getCounterClockWise(), facing.getOpposite()}) {
            for (boolean upper : new boolean[]{false, true}) {
                BlockState candidate = preferred.setValue(FACING, direction).setValue(UPPER, upper);
                BlockPos stair = attachedFlight(candidate, level, pos);
                if (stair != null) return withOpenings(candidate.setValue(DESCENDING,
                        level.getBlockState(stair).getValue(DESCENDING)), level, pos);
            }
        }
        for (Direction side : Direction.Plane.HORIZONTAL) {
            BlockPos adjacent = pos.relative(side);
            if (!level.hasChunkAt(adjacent)) continue;
            BlockState neighbor = level.getBlockState(adjacent);
            if (neighbor.is(this) && partIndex(neighbor) == 0 && neighbor.getValue(FACING).getAxis() != side.getAxis()) {
                return withOpenings(preferred.setValue(FACING, neighbor.getValue(FACING))
                        .setValue(UPPER, neighbor.getValue(UPPER)).setValue(DESCENDING, neighbor.getValue(DESCENDING)), level, pos);
            }
        }
        return withOpenings(preferred, level, pos);
    }

    public BlockPos attachedFlight(BlockState state, LevelReader level, BlockPos pos) {
        Direction facing = state.getValue(FACING);
        BlockPos root = structureOrigin(state, pos);
        BlockPos stair = state.getValue(UPPER) ? root.relative(facing.getOpposite()).below() : root.relative(facing);
        if (!level.hasChunkAt(stair)) return null;
        BlockState neighbor = level.getBlockState(stair);
        return neighbor.getBlock() instanceof EscalatorBlock
                && neighbor.getValue(EscalatorBlock.HALF) == Half.BOTTOM
                && neighbor.getValue(EscalatorBlock.FACING) == facing ? stair : null;
    }

    private BlockState withOpenings(BlockState state, LevelReader level, BlockPos pos) {
        Direction facing = state.getValue(FACING);
        return state.setValue(LEFT_OPEN, matches(state, level, pos.relative(facing.getCounterClockWise())))
                .setValue(RIGHT_OPEN, matches(state, level, pos.relative(facing.getClockWise())));
    }

    private boolean matches(BlockState state, LevelReader level, BlockPos pos) {
        if (!level.hasChunkAt(pos)) return false;
        BlockState neighbor = level.getBlockState(pos);
        return neighbor.is(this) && neighbor.getValue(FACING) == state.getValue(FACING)
                && neighbor.getValue(UPPER) == state.getValue(UPPER) && partIndex(neighbor) == partIndex(state);
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (level.isClientSide || !level.getBlockState(pos).is(this) || !isStructureComplete(state, level, pos)) return;
        for (BlockPos part : structureParts(state, pos)) {
            BlockState current = withOpenings(level.getBlockState(part), level, part);
            level.setBlock(part, current, Block.UPDATE_ALL);
            // The linked outer cell is inserted without neighbor updates.
            current.updateNeighbourShapes(level, part, Block.UPDATE_CLIENTS);
        }
        BlockPos stair = attachedFlight(state, level, pos);
        if (stair != null) syncDirection(level, pos, level.getBlockState(stair).getValue(DESCENDING));
    }

    @Override
    public BlockState updateShape(BlockState state, Direction side, BlockState neighbor, LevelAccessor level,
                                  BlockPos pos, BlockPos neighborPos) {
        return side.getAxis().isHorizontal() ? withOpenings(state, level, pos) : state;
    }

    @Override
    public BlockState mirror(BlockState state, Mirror mirror) {
        BlockState mirrored = super.mirror(state, mirror);
        return mirror == Mirror.NONE ? mirrored : mirrored.setValue(LEFT_OPEN, state.getValue(RIGHT_OPEN))
                .setValue(RIGHT_OPEN, state.getValue(LEFT_OPEN));
    }

    public void syncDirection(Level level, BlockPos pos, boolean descending) {
        BlockState state = level.getBlockState(pos);
        if (!state.is(this)) return;
        BlockPos origin = structureOrigin(state, pos);
        for (BlockPos part : structureParts(state, pos)) {
            if (!level.hasChunkAt(part)) continue;
            BlockState current = level.getBlockState(part);
            if (current.is(this) && structureOrigin(current, part).equals(origin))
                level.setBlock(part, current.setValue(DESCENDING, descending), Block.UPDATE_CLIENTS);
        }
    }

    public InteractionResult configure(BlockState state, Level level, BlockPos pos, Player player) {
        if (!player.mayBuild() || player.isSpectator()) return InteractionResult.FAIL;
        BlockPos stair = attachedFlight(state, level, pos);
        if (stair != null) {
            BlockState flight = level.getBlockState(stair);
            InteractionResult result = ((EscalatorBlock) flight.getBlock()).reverse(flight, level, stair, player);
            if (!level.isClientSide && result.consumesAction()) WrenchItem.usedIfHeld(player);
            return result;
        }
        var parts = structureParts(state, pos);
        if (!isStructureComplete(state, level, pos)) return InteractionResult.FAIL;
        for (BlockPos part : parts) if (!level.mayInteract(player, part)) return InteractionResult.FAIL;
        if (level.isClientSide) return InteractionResult.SUCCESS;
        for (BlockPos part : parts) {
            BlockState current = level.getBlockState(part).cycle(UPPER);
            // Preserve the occupied cells when flipping a detached long landing.
            if (state.getValue(EXTENDED)) current = current.setValue(FACING, current.getValue(FACING).getOpposite());
            level.setBlock(part, withOpenings(current, level, part), Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE);
        }
        for (BlockPos part : parts) level.getBlockState(part).updateNeighbourShapes(level, part, Block.UPDATE_CLIENTS);
        return InteractionResult.CONSUME;
    }

    private static VoxelShape movingDeck(boolean upper, boolean outer, boolean extended) {
        if (outer) return upper ? box(0, 0, 12.5, 16, 1.25, 16) : box(0, 0, 0, 16, 1.25, 3.5);
        if (!extended) return upper ? box(0, 0, 8, 16, 1.25, 16) : box(0, 0, 0, 16, 1.25, 8);
        double[] heights = upper ? new double[]{1.25, 1, .65, .35} : new double[]{3, 2.4, 1.8, 1.25};
        VoxelShape shape = Shapes.empty();
        for (int z = 0; z < 16; z += 4)
            shape = Shapes.or(shape, box(0, 0, z, 16, heights[z / 4], z + 4));
        return shape;
    }

    private static VoxelShape[][][][] createShapes() {
        VoxelShape[][][][] shapes = new VoxelShape[2][3][4][];
        VoxelShape plate = box(0, 0, 0, 16, 1.25, 16);
        for (int end = 0; end < 2; end++) {
            boolean upper = end == 1;
            for (int kind = 0; kind < 3; kind++) {
                boolean outer = kind == 2, extended = kind != 0;
                VoxelShape deck = outer
                        ? (upper ? box(0, 0, 8, 16, 1.25, 16) : box(0, 0, 0, 16, 1.25, 8))
                        : extended ? movingDeck(upper, false, true) : plate;
                VoxelShape left;
                if (kind == 0) left = upper
                        ? Shapes.or(box(0,0,0,1.45,12.5,2), box(0,0,2,1.45,16.3,16))
                        : Shapes.or(box(0,0,0,1.45,14.3,9), box(0,0,9,1.45,12.3,13), box(0,0,13,1.45,10.5,16));
                else if (!outer) left = upper ? box(0,0,0,1.45,16.3,16)
                        : Shapes.or(box(0,0,0,1.45,14.3,9), box(0,0,9,1.45,12.3,16));
                else left = upper ? Shapes.or(box(0,0,8,1.45,12.5,10), box(0,0,10,1.45,16.3,16))
                        : Shapes.or(box(0,0,0,1.45,12.3,5), box(0,0,5,1.45,10.5,8));
                VoxelShape right = left.move(14.55 / 16, 0, 0);
                for (int openings = 0; openings < 4; openings++) {
                    VoxelShape shape = deck;
                    if ((openings & 1) == 0) shape = Shapes.or(shape, left);
                    if ((openings & 2) == 0) shape = Shapes.or(shape, right);
                    shapes[end][kind][openings] = RestaurantKitchenBlock.rotations(shape.optimize());
                }
            }
        }
        return shapes;
    }

    private static AABB[][][][] createMovingSurfaces() {
        AABB[][][][] boxes = new AABB[2][3][4][];
        for (int end = 0; end < 2; end++) for (int kind = 0; kind < 3; kind++) {
            VoxelShape[] rotations = RestaurantKitchenBlock.rotations(movingDeck(end == 1, kind == 2, kind != 0));
            for (int turn = 0; turn < 4; turn++) boxes[end][kind][turn] = rotations[turn].toAabbs().toArray(AABB[]::new);
        }
        return boxes;
    }

    private int kind(BlockState state) { return !state.getValue(EXTENDED) ? 0 : state.getValue(PRIMARY) ? 1 : 2; }
    public AABB[] movingSurfaces(BlockState state) {
        return MOVING[state.getValue(UPPER) ? 1 : 0][kind(state)][RestaurantKitchenBlock.turn(state)];
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        int openings = (state.getValue(LEFT_OPEN) ? 1 : 0) | (state.getValue(RIGHT_OPEN) ? 2 : 0);
        return SHAPES[state.getValue(UPPER) ? 1 : 0][kind(state)][openings][RestaurantKitchenBlock.turn(state)];
    }

    //? if >=1.21 {
    public static final MapCodec<EscalatorLandingBlock> CODEC = simpleCodec(EscalatorLandingBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
