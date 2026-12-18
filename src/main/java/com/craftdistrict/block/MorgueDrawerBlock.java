package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
//?} else {
/*import net.minecraft.world.InteractionHand;
*///?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.List;

public final class MorgueDrawerBlock extends MultiBlockDecorationBlock {
    public static final IntegerProperty SECTION = IntegerProperty.create("section", 0, 4);
    private static final int LEGACY = 0, FRONT = 1, REAR = 2, NEAR_TRAY = 3, FAR_TRAY = 4;
    private static final VoxelShape CASE = Shapes.or(box(0, 0, 0, 16, 2.05, 16),
            box(0, 14.05, 0, 16, 16, 16), box(0, 2.05, 0, 1.6, 14.05, 16),
            box(14.4, 2.05, 0, 16, 14.05, 16));
    private static final VoxelShape[] FRONT_CLOSED = RestaurantKitchenBlock.rotations(Shapes.or(CASE,
            box(1.6, 2.1, .14, 14.4, 14, 1.2)));
    private static final VoxelShape[] FRONT_OPEN = RestaurantKitchenBlock.rotations(CASE);
    private static final VoxelShape[] BACK = RestaurantKitchenBlock.rotations(Shapes.or(CASE,
            box(1.6, 2.05, 14.8, 14.4, 14.05, 16)));
    private static final VoxelShape[] TRAY = RestaurantKitchenBlock.rotations(box(1.92, 2.75, 0, 14.08, 4.25, 16));
    private static final VoxelShape[] TRAY_END = RestaurantKitchenBlock.rotations(Shapes.or(box(1.92, 2.75, .55, 14.08, 4.25, 16),
            box(1.6, 2.1, .32, 14.4, 14, 1.15), box(4.85, 6.9, .02, 11.15, 8.26, .36)));
    private final ThreadLocal<List<BlockPos>> movingTray = new ThreadLocal<>();

    public MorgueDrawerBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(BlockStateProperties.OPEN, false));
    }

    @Override
    protected void addPartProperties(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(SECTION, BlockStateProperties.OPEN);
    }

    @Override
    protected BlockState getPlacementState(BlockPlaceContext context) {
        return super.getPlacementState(context).setValue(SECTION, FRONT);
    }

    @Override
    protected int partCount(BlockState state) {
        if (state.getValue(SECTION) == LEGACY) return 1;
        return state.getValue(BlockStateProperties.OPEN) ? 4 : 2;
    }

    @Override
    protected int partIndex(BlockState state) {
        return Math.max(0, state.getValue(SECTION) - FRONT);
    }

    @Override
    protected BlockState stateForPart(BlockState state, int index) {
        return state.getValue(SECTION) == LEGACY ? state : state.setValue(SECTION, FRONT + index);
    }

    @Override
    protected BlockPos partOffset(BlockState state, int index) {
        Direction facing = state.getValue(FACING);
        return BlockPos.ZERO.relative(facing, switch (index) {
            case 1 -> -1;
            case 2 -> 1;
            case 3 -> 2;
            default -> 0;
        });
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        if (DecorationSupport.isPlaced(state, level, pos)) return true;
        BlockPos floor = structureOrigin(state, pos).below();
        BlockState support = level.getBlockState(floor);
        return support.is(this) && support.getValue(SECTION) <= FRONT
                || support.isFaceSturdy(level, floor, Direction.UP);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        int turn = RestaurantKitchenBlock.turn(state);
        return switch (state.getValue(SECTION)) {
            case REAR -> BACK[turn];
            case NEAR_TRAY -> TRAY[turn];
            case FAR_TRAY -> TRAY_END[turn];
            case FRONT -> (state.getValue(BlockStateProperties.OPEN) ? FRONT_OPEN : FRONT_CLOSED)[turn];
            default -> FRONT_CLOSED[turn];
        };
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return getShape(state, level, pos, context);
    }

    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement, boolean moving) {
        List<BlockPos> relocating = movingTray.get();
        if (relocating == null || !relocating.contains(pos))
            super.onRemove(state, level, pos, replacement, moving);
    }

    //? if >=1.21 {
    @Override
    public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        return useDrawer(state, level, pos, player, hit);
    }
    //?} else {
    /*@Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        return hand == InteractionHand.MAIN_HAND ? useDrawer(state, level, pos, player, hit) : InteractionResult.PASS;
    }
    *///?}

    private InteractionResult useDrawer(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        int section = state.getValue(SECTION);
        if (section == REAR || player.isShiftKeyDown()
                || section <= FRONT && hit.getDirection() != state.getValue(FACING)) return InteractionResult.PASS;
        if (level.isClientSide) return InteractionResult.SUCCESS;
        BlockPos origin = structureOrigin(state, pos);
        BlockState root = level.getBlockState(origin);
        if (!root.is(this) || !isStructureComplete(root, level, origin)) return InteractionResult.CONSUME;

        boolean legacy = root.getValue(SECTION) == LEGACY;
        boolean opening = legacy || !root.getValue(BlockStateProperties.OPEN);
        BlockState target = root.setValue(SECTION, FRONT).setValue(BlockStateProperties.OPEN, opening);
        BlockPos[] positions = structureParts(opening ? target : root, origin).toArray(BlockPos[]::new);
        BlockState[] before = new BlockState[positions.length];
        BlockState[] after = new BlockState[positions.length];
        int currentCount = partCount(root);
        int nextCount = partCount(target);
        for (int i = 0; i < positions.length; i++) {
            BlockPos cell = positions[i];
            if (level.isOutsideBuildHeight(cell) || !level.getWorldBorder().isWithinBounds(cell)
                    || !level.hasChunkAt(cell) || !level.mayInteract(player, cell)) return InteractionResult.CONSUME;
            before[i] = level.getBlockState(cell);
            after[i] = i < nextCount ? stateForPart(target, i) : Blocks.AIR.defaultBlockState();
            if (i >= currentCount && (!before[i].isAir()
                    || !level.isUnobstructed(after[i], cell, CollisionContext.of(player))))
                return InteractionResult.CONSUME;
        }
        movingTray.set(List.of(positions));
        try {
            if (DoorStateUpdates.commit(level, positions, before, after, false)) {
                com.craftdistrict.item.WrenchItem.usedIfHeld(player);
                level.playSound(null, origin, opening ? SoundEvents.IRON_TRAPDOOR_OPEN : SoundEvents.IRON_TRAPDOOR_CLOSE,
                        SoundSource.BLOCKS, .6F, 1.1F);
            }
        } finally {
            movingTray.remove();
        }
        return InteractionResult.CONSUME;
    }

    //? if >=1.21 {
    public static final MapCodec<MorgueDrawerBlock> CODEC = simpleCodec(MorgueDrawerBlock::new);
    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
