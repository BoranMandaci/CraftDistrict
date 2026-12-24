package com.craftdistrict.item;

import com.craftdistrict.block.EscalatorBlock;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.properties.Half;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.shapes.CollisionContext;

/** Fits a module into the clicked vanilla stair cell, returning the replaced stair in Survival. */
public final class EscalatorBlockItem extends BlockItem {
    public EscalatorBlockItem(Block block, Properties properties) { super(block, properties); }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        var level = context.getLevel();
        var pos = context.getClickedPos();
        var player = context.getPlayer();
        var old = level.getBlockState(pos);
        if (!(old.getBlock() instanceof StairBlock) ||
                !BuiltInRegistries.BLOCK.getKey(old.getBlock()).getNamespace().equals("minecraft"))
            return super.useOn(context);
        if (old.getValue(StairBlock.HALF) != Half.BOTTOM || player == null || !player.mayBuild()
                || player.isSpectator() || !level.mayInteract(player, pos)
                || !player.mayUseItemAt(pos, context.getClickedFace(), context.getItemInHand())) return InteractionResult.FAIL;
        EscalatorBlock escalator = (EscalatorBlock) getBlock();
        var state = escalator.retrofit(old, level, pos);
        if (!level.isUnobstructed(state, pos, CollisionContext.of(player))) return InteractionResult.FAIL;
        if (level.isClientSide) return InteractionResult.SUCCESS;
        if (level.getBlockState(pos) != old || !level.setBlock(pos, state, Block.UPDATE_ALL)) return InteractionResult.FAIL;
        if (!level.getBlockState(pos).is(escalator)) return InteractionResult.FAIL;
        EscalatorBlock.refreshAdjacentLandings(level, pos);
        player.awardStat(Stats.ITEM_USED.get(this));
        if (!player.getAbilities().instabuild) {
            context.getItemInHand().shrink(1);
            ItemStack recovered = new ItemStack(old.getBlock());
            if (!player.getInventory().add(recovered)) player.drop(recovered, false);
        }
        level.playSound(null, pos, state.getSoundType().getPlaceSound(), SoundSource.BLOCKS, .9F, 1.1F);
        level.gameEvent(player, GameEvent.BLOCK_PLACE, pos);
        return InteractionResult.CONSUME;
    }
}
