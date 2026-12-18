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
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.List;

public final class HospitalSampleRefrigeratorBlock extends MultiBlockDecorationBlock {
    public static final BooleanProperty EXTENDED = BooleanProperty.create("extended");
    public static final BooleanProperty DOOR_PART = BooleanProperty.create("door_part");
    private static final VoxelShape[] CLOSED_LOWER = RestaurantKitchenBlock.rotations(box(.75, 0, 1.35, 15.25, 16, 15.65));
    private static final VoxelShape[] CLOSED_UPPER = RestaurantKitchenBlock.rotations(box(.75, 0, 1.35, 15.25, 15.8, 15.65));
    private static final VoxelShape[] OPEN_LOWER = opened(16, 5.43, 16);
    private static final VoxelShape[] OPEN_UPPER = opened(15.8, 0, 12.78);
    private static final VoxelShape[] DOOR_LOWER = door(5.43, 16);
    private static final VoxelShape[] DOOR_UPPER = door(0, 12.78);
    private final ThreadLocal<List<BlockPos>> movingDoor = new ThreadLocal<>();

    public HospitalSampleRefrigeratorBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(BlockStateProperties.OPEN, false).setValue(EXTENDED, false));
    }

    private static VoxelShape[] opened(double top, double doorBottom, double doorTop) {
        return RestaurantKitchenBlock.rotations(Shapes.or(box(.75, 0, 2.15, 15.25, top, 15.65),
                box(14.39, doorBottom, 0, 15.17, doorTop, 2.45)));
    }

    private static VoxelShape[] door(double bottom, double top) {
        return RestaurantKitchenBlock.rotations(Shapes.or(box(14.39, bottom, 4.61, 15.17, top, 16),
                box(15.17, Math.max(bottom, 13.24 - (bottom == 0 ? 16 : 0)), 4.88, 15.63,
                        Math.min(top, 21.85 - (bottom == 0 ? 16 : 0)), 6.06)));
    }

    @Override
    protected void addPartProperties(StateDefinition.Builder<Block, BlockState> builder) {
        super.addPartProperties(builder);
        builder.add(BlockStateProperties.OPEN, EXTENDED, DOOR_PART);
    }

    @Override
    protected int partCount(BlockState state) {
        return state.getValue(EXTENDED) ? 4 : 2;
    }

    @Override
    protected int partIndex(BlockState state) {
        return (state.getValue(DOOR_PART) ? 2 : 0) + (state.getValue(PRIMARY) ? 0 : 1);
    }

    @Override
    protected BlockState stateForPart(BlockState state, int index) {
        return state.setValue(DOOR_PART, index >= 2).setValue(PRIMARY, index % 2 == 0);
    }

    @Override
    protected BlockPos partOffset(BlockState state, int index) {
        BlockPos offset = index >= 2 ? BlockPos.ZERO.relative(state.getValue(FACING)) : BlockPos.ZERO;
        return index % 2 == 1 ? offset.above() : offset;
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        if (DecorationSupport.isPlaced(state, level, pos)) return true;
        BlockPos floor = structureOrigin(state, pos).below();
        return level.getBlockState(floor).isFaceSturdy(level, floor, Direction.UP);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        boolean primary = state.getValue(PRIMARY);
        VoxelShape[] shapes = state.getValue(DOOR_PART) ? (primary ? DOOR_LOWER : DOOR_UPPER)
                : state.getValue(EXTENDED) ? (primary ? OPEN_LOWER : OPEN_UPPER)
                : (primary ? CLOSED_LOWER : CLOSED_UPPER);
        return shapes[RestaurantKitchenBlock.turn(state)];
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return getShape(state, level, pos, context);
    }

    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement, boolean moving) {
        List<BlockPos> relocating = movingDoor.get();
        if (relocating == null || !relocating.contains(pos))
            super.onRemove(state, level, pos, replacement, moving);
    }

    //? if >=1.21 {
    @Override
    public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        return toggle(state, level, pos, player);
    }
    //?} else {
    /*@Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        return hand == InteractionHand.MAIN_HAND ? toggle(state, level, pos, player) : InteractionResult.PASS;
    }
    *///?}

    private InteractionResult toggle(BlockState state, Level level, BlockPos pos, Player player) {
        if (level.isClientSide) return InteractionResult.SUCCESS;
        BlockPos origin = structureOrigin(state, pos);
        BlockState root = level.getBlockState(origin);
        if (!root.is(this) || !isStructureComplete(root, level, origin)) return InteractionResult.CONSUME;

        boolean opening = !root.getValue(EXTENDED);
        BlockState target = root.setValue(EXTENDED, opening).setValue(BlockStateProperties.OPEN, opening);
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

        List<BlockPos> previous = movingDoor.get();
        movingDoor.set(List.of(positions));
        try {
            if (DoorStateUpdates.commit(level, positions, before, after, false)) {
                com.craftdistrict.item.WrenchItem.usedIfHeld(player);
                level.playSound(null, origin, opening ? SoundEvents.IRON_DOOR_OPEN : SoundEvents.IRON_DOOR_CLOSE,
                        SoundSource.BLOCKS, .6F, 1.1F);
            }
        } finally {
            if (previous == null) movingDoor.remove();
            else movingDoor.set(previous);
        }
        return InteractionResult.CONSUME;
    }

    //? if >=1.21 {
    public static final MapCodec<HospitalSampleRefrigeratorBlock> CODEC = simpleCodec(HospitalSampleRefrigeratorBlock::new);
    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
