package com.craftdistrict.item;

import com.craftdistrict.block.EscalatorLandingBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;

/** Side-clicking the outer half grows an aligned lane from its inner cell. */
public final class EscalatorLandingBlockItem extends BlockItem {
    public EscalatorLandingBlockItem(Block block, Properties properties) { super(block, properties); }

    @Override
    public BlockPlaceContext updatePlacementContext(BlockPlaceContext context) {
        Direction side = context.getClickedFace();
        if (!side.getAxis().isHorizontal()) return context;
        BlockPos neighborPos = context.getClickedPos().relative(side.getOpposite());
        var level = context.getLevel();
        var neighbor = level.getBlockState(neighborPos);
        if (!(neighbor.getBlock() instanceof EscalatorLandingBlock landing)
                || !neighbor.getValue(EscalatorLandingBlock.EXTENDED) || neighbor.getValue(EscalatorLandingBlock.PRIMARY)
                || neighbor.getValue(EscalatorLandingBlock.FACING).getAxis() == side.getAxis()) return context;
        BlockPos inner = landing.structureOrigin(neighbor, neighborPos).relative(side);
        var player = context.getPlayer();
        if (player != null && (!level.mayInteract(player, inner)
                || !player.mayUseItemAt(inner, Direction.UP, context.getItemInHand()))) return null;
        BlockPlaceContext redirected = BlockPlaceContext.at(context, inner, Direction.UP);
        return redirected.getClickedPos().equals(inner) ? redirected : null;
    }
}
