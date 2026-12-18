package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
//?} else {
/*import net.minecraft.world.InteractionHand;
*///?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import java.util.List;

public final class HospitalAutopsyTableBlock extends MultiBlockDecorationBlock {
    public static final IntegerProperty SECTION = IntegerProperty.create("section", 0, 3);
    private static final VoxelShape[] SINK = RestaurantKitchenBlock.rotations(Shapes.or(
            box(.65, 11.4, .75, 16, 16, 15.25), box(12, 0, 3.25, 16, 12.8, 12.75),
            box(3.45, 16, 10.81, 4.65, 21.72, 13.8),
            box(5.48, 16, 11.96, 6.39, 17.14, 13.54),
            box(6.76, 11.13, .29, 8.04, 14.83, 1)));
    private static final VoxelShape[] CENTER = RestaurantKitchenBlock.rotations(Shapes.or(
            box(0, 12.55, .75, 16, 16, 15.25), box(0, 0, 3.25, 10.3, 12.8, 12.75)));
    private static final VoxelShape[] LEGACY_END = RestaurantKitchenBlock.rotations(Shapes.or(
            box(0, 12.55, .75, 15.35, 16, 15.25), box(0, 0, 3.25, 10.3, 12.8, 12.75)));
    private static final VoxelShape[] TIP = RestaurantKitchenBlock.rotations(box(0, 14.1, .75, 7.35, 16, 15.25));
    private final ThreadLocal<List<BlockPos>> upgrading = new ThreadLocal<>();

    public HospitalAutopsyTableBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected void addPartProperties(StateDefinition.Builder<Block, BlockState> builder) {
        super.addPartProperties(builder);
        builder.add(SECTION);
    }

    @Override
    protected BlockState getPlacementState(BlockPlaceContext context) {
        return super.getPlacementState(context).setValue(SECTION, 1);
    }

    @Override
    protected int partCount(BlockState state) {
        return state.getValue(SECTION) == 0 ? 2 : 3;
    }

    @Override
    protected int partIndex(BlockState state) {
        int section = state.getValue(SECTION);
        return section == 0 ? super.partIndex(state) : section - 1;
    }

    @Override
    protected BlockState stateForPart(BlockState state, int index) {
        BlockState part = super.stateForPart(state, index);
        return state.getValue(SECTION) == 0 ? part : part.setValue(SECTION, index + 1);
    }

    @Override
    protected Direction getExtensionDirection(BlockState state) {
        return state.getValue(FACING).getClockWise();
    }

    @Override
    public BlockState mirror(BlockState state, Mirror mirror) {
        BlockState mirrored = super.mirror(state, mirror);
        return mirror == Mirror.NONE ? mirrored : stateForPart(mirrored, partCount(state) - 1 - partIndex(state));
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        if (DecorationSupport.isPlaced(state, level, pos)) return true;
        BlockPos floor = structureOrigin(state, pos).relative(getExtensionDirection(state)).below();
        return level.getBlockState(floor).isFaceSturdy(level, floor, Direction.UP);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        VoxelShape[] shapes = switch (state.getValue(SECTION)) {
            case 1 -> SINK;
            case 2 -> CENTER;
            case 3 -> TIP;
            default -> state.getValue(PRIMARY) ? SINK : LEGACY_END;
        };
        return shapes[RestaurantKitchenBlock.turn(state)];
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return getShape(state, level, pos, context);
    }

    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement, boolean moving) {
        List<BlockPos> converting = upgrading.get();
        if (converting == null || !converting.contains(pos))
            super.onRemove(state, level, pos, replacement, moving);
    }

    //? if >=1.21 {
    @Override
    public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        return extendExisting(state, level, pos, player);
    }
    //?} else {
    /*@Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        return hand == InteractionHand.MAIN_HAND ? extendExisting(state, level, pos, player) : InteractionResult.PASS;
    }
    *///?}

    /** Already placed two-cell tables can adopt their longer worktop when the tip cell is free. */
    private InteractionResult extendExisting(BlockState state, Level level, BlockPos pos, Player player) {
        if (state.getValue(SECTION) != 0 || player.isShiftKeyDown()) return InteractionResult.PASS;
        if (level.isClientSide) return InteractionResult.SUCCESS;
        BlockPos origin = structureOrigin(state, pos);
        BlockState root = level.getBlockState(origin);
        if (!root.is(this) || root.getValue(SECTION) != 0 || !isStructureComplete(root, level, origin))
            return InteractionResult.PASS;
        BlockState extended = root.setValue(SECTION, 1);
        BlockPos[] positions = structureParts(extended, origin).toArray(BlockPos[]::new);
        BlockState[] before = new BlockState[positions.length];
        BlockState[] after = new BlockState[positions.length];
        for (int i = 0; i < positions.length; i++) {
            BlockPos cell = positions[i];
            if (level.isOutsideBuildHeight(cell) || !level.getWorldBorder().isWithinBounds(cell)
                    || !level.hasChunkAt(cell) || !level.mayInteract(player, cell)) return InteractionResult.PASS;
            before[i] = level.getBlockState(cell);
            after[i] = stateForPart(extended, i);
        }
        BlockPos tip = positions[2];
        if (!before[2].isAir() || !level.isUnobstructed(after[2], tip, CollisionContext.of(player)))
            return InteractionResult.PASS;
        List<BlockPos> previous = upgrading.get();
        upgrading.set(List.of(positions));
        try {
            return DoorStateUpdates.commit(level, positions, before, after, false)
                    ? InteractionResult.CONSUME : InteractionResult.PASS;
        } finally {
            if (previous == null) upgrading.remove();
            else upgrading.set(previous);
        }
    }

    //? if >=1.21 {
    public static final MapCodec<HospitalAutopsyTableBlock> CODEC = simpleCodec(HospitalAutopsyTableBlock::new);
    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
