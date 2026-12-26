package com.craftdistrict.block;

import com.craftdistrict.entity.Seating;
//? if >=1.21 {
import com.mojang.serialization.MapCodec;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** One-block-wide flush wardrobe modules; the second cell reserves the upper cabinet. */
public final class PlayerLockerBlock extends MultiBlockDecorationBlock implements SittableBlock {
    private static final VoxelShape[] LOWER = RestaurantKitchenBlock.rotations(Shapes.or(
            box(0,0,.6,16,1,16), box(0,1,4,.7,16,16), box(15.3,1,4,16,16,16),
            box(.7,1,14.5,15.3,16,16), box(.7,7,.12,15.3,8.6,14.5), box(.7,1,.7,1.4,7,4), box(14.6,1,.7,15.3,7,4), box(7.6,1,.9,8.25,7,14.5)).optimize());
    private static final VoxelShape[] UPPER = RestaurantKitchenBlock.rotations(Shapes.or(
            box(0,0,4,.7,16,16), box(15.3,0,4,16,16,16), box(.7,0,14.5,15.3,16,16),
            box(.7,11.1,7.9,15.3,11.85,14.5), box(.7,15.1,5.8,15.3,16,14.5)).optimize());

    public PlayerLockerBlock(Properties properties) { super(properties); }
    @Override protected Direction getExtensionDirection(BlockState state) { return Direction.UP; }
    @Override public boolean isSittable(BlockState state) { return state.getValue(PRIMARY); }
    @Override public double seatHeight() { return 8.6 / 16; }
    @Override public double forwardOffset() { return 4.75 / 16; }
    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return (state.getValue(PRIMARY) ? LOWER : UPPER)[RestaurantKitchenBlock.turn(state)];
    }
    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos floor = pos.below(state.getValue(PRIMARY) ? 1 : 2);
        return level.getBlockState(floor).isFaceSturdy(level, floor, Direction.UP);
    }
    @Override public BlockState updateShape(BlockState state, Direction direction, BlockState neighbor, LevelAccessor level,
                                            BlockPos pos, BlockPos neighborPos) {
        return state.getValue(PRIMARY) && direction == Direction.DOWN && !canSurvive(state, level, pos)
                ? Blocks.AIR.defaultBlockState() : state;
    }
    private InteractionResult sit(BlockState state, Level level, BlockPos pos, Player player) {
        if (!state.getValue(PRIMARY) || (!level.isClientSide && !isStructureComplete(state, level, pos))) return InteractionResult.PASS;
        return Seating.sit(state, level, pos, player);
    }
    //? if >=1.21 {
    @Override public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        return sit(state, level, pos, player);
    }
    public static final MapCodec<PlayerLockerBlock> CODEC = simpleCodec(PlayerLockerBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?} else {
    /*@Override public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        return hand == InteractionHand.MAIN_HAND ? sit(state, level, pos, player) : InteractionResult.PASS;
    }
    *///?}
    @Override public void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement, boolean moving) {
        if (!replacement.is(this) || replacement.getValue(FACING) != state.getValue(FACING))
            Seating.removeAt(level, structureOrigin(state, pos));
        super.onRemove(state, level, pos, replacement, moving);
    }
}
