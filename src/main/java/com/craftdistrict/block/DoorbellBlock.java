package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
//?} else {
/*import net.minecraft.world.InteractionHand;
*///?}
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class DoorbellBlock extends BakerySignageBlock {
    private static final int SECOND_NOTE_DELAY = 5;
    private static final int PRESS_DURATION = 30;
    public static final IntegerProperty RING_PHASE = IntegerProperty.create("ring_phase", 0, 2);
    private static final VoxelShape[] SHAPES = RestaurantKitchenBlock.rotations(box(5.55, 5.55, 14.62, 10.45, 10.45, 16));
    private static final VoxelShape[] PRESSED_SHAPES = RestaurantKitchenBlock.rotations(box(5.55, 5.55, 14.76, 10.45, 10.45, 16));

    public DoorbellBlock(Properties properties) {
        super(Variant.WALL_SHOP, properties);
        registerDefaultState(defaultBlockState().setValue(RING_PHASE, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(RING_PHASE);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return (state.getValue(RING_PHASE) == 0 ? SHAPES : PRESSED_SHAPES)[RestaurantKitchenBlock.turn(state)];
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.empty();
    }

    //? if >=1.21 {
    @Override
    public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        return ring(level, pos);
    }
    //?} else {
    /*@Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        return ring(level, pos);
    }
    *///?}

    private InteractionResult ring(Level level, BlockPos pos) {
        BlockState current = level.getBlockState(pos);
        if (!level.isClientSide && current.is(this) && current.getValue(RING_PHASE) == 0
                && level.setBlock(pos, current.setValue(RING_PHASE, 1), Block.UPDATE_CLIENTS)) {
            level.playSound(null, pos, SoundEvents.NOTE_BLOCK_CHIME.value(), SoundSource.BLOCKS, 0.8F, 1.25F);
            level.scheduleTick(pos, this, SECOND_NOTE_DELAY);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (state.getValue(RING_PHASE) == 1) {
            level.playSound(null, pos, SoundEvents.NOTE_BLOCK_CHIME.value(), SoundSource.BLOCKS, 0.8F, 0.94F);
            level.setBlock(pos, state.setValue(RING_PHASE, 2), Block.UPDATE_CLIENTS);
            level.scheduleTick(pos, this, PRESS_DURATION - SECOND_NOTE_DELAY);
        } else if (state.getValue(RING_PHASE) == 2) {
            level.setBlock(pos, state.setValue(RING_PHASE, 0), Block.UPDATE_CLIENTS);
        }
    }

    //? if >=1.21 {
    public static final MapCodec<DoorbellBlock> CODEC = simpleCodec(DoorbellBlock::new);
    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return CODEC;
    }
    //?}
}
