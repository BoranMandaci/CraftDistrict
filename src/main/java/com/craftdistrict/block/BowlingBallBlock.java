package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import net.minecraft.world.ItemInteractionResult;
//?}
import com.craftdistrict.lighting.LightControls;
import com.craftdistrict.lighting.LightDyeData;
import com.craftdistrict.network.LightDyeNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.List;

/** A static prop colored by CraftDistrict's synchronized dye palette. */
public final class BowlingBallBlock extends RotatableDecorationBlock {
    //? if >=1.21 {
    public static final MapCodec<BowlingBallBlock> CODEC = simpleCodec(BowlingBallBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}

    public BowlingBallBlock(Properties properties) { super(properties); }

    @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        return canSurvive(state, context.getLevel(), context.getClickedPos()) ? state : null;
    }

    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return DecorationSupport.isPlaced(state, level, pos) || GymEquipmentBlock.supported(level, pos.below(), Direction.UP);
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return BowlingShapes.BALL;
    }

    private InteractionResult dye(ItemStack stack, Level level, BlockPos pos, Player player) {
        if (!(stack.getItem() instanceof DyeItem dye) || !player.mayBuild() || !level.mayInteract(player, pos))
            return InteractionResult.PASS;
        int selected = dye.getDyeColor().getId();
        if (selected < 0 || selected > 15 || level instanceof ServerLevel server && !color(server, pos, player, selected))
            return InteractionResult.PASS;
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    /** The palette and a held dye apply the same color, cost, and refund rules. */
    public boolean color(ServerLevel level, BlockPos pos, Player player, int selected) {
        if (selected < 0 || selected > 15 || !level.getBlockState(pos).is(this)) return false;
        LightDyeData data = LightDyeData.get(level);
        if (data.color(pos) == selected) return true;
        List<BlockPos> parts = List.of(pos);
        if (player.getAbilities().instabuild) {
            data.putUnpaid(pos, selected);
        } else {
            LightDyeData.Payment payment = data.payment(player, parts, selected, false, true);
            if (payment == null) return false;
            payment.commit(player);
        }
        LightDyeNetworking.changed(level, parts);
        return true;
    }

    //? if >=1.21 {
    @Override public ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
                                                    Player player, InteractionHand hand, BlockHitResult hit) {
        return dye(stack, level, pos, player).consumesAction()
                ? ItemInteractionResult.sidedSuccess(level.isClientSide) : super.useItemOn(stack, state, level, pos, player, hand, hit);
    }
    //?} else {
    /*@Override public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        return dye(player.getItemInHand(hand), level, pos, player);
    }
    *///?}

    @Override public void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement, boolean moving) {
        LightControls.removed(state, level, pos, replacement);
        super.onRemove(state, level, pos, replacement, moving);
    }
}
