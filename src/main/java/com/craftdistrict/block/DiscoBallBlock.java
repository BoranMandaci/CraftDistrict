package com.craftdistrict.block;

import net.minecraft.ChatFormatting;
//? if >=1.21 {
import com.mojang.serialization.MapCodec;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
//? if >=1.21 {
import net.minecraft.world.item.Item;
//?}
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.List;

public final class DiscoBallBlock extends Block implements EntityBlock {
    public static final float BALL_CENTER_Y = 6.25F / 16;
    public static final float BALL_RADIUS = 6F / 16;
    static final BooleanProperty LIT = BlockStateProperties.LIT;
    private static final VoxelShape SHAPE = Shapes.or(
            box(4.92, 14, 4.92, 11.08, 16, 11.08),
            box(7.45, 12.03, 7.45, 8.55, 14, 8.55),
            box(4.63, .36, 4.63, 11.37, 1.53, 11.37),
            box(3.1, 1.53, 3.1, 12.9, 3.47, 12.9),
            box(2.14, 3.47, 2.14, 13.86, 9.03, 13.86),
            box(3.1, 9.03, 3.1, 12.9, 10.97, 12.9),
            box(4.63, 10.97, 4.63, 11.37, 12.17, 11.37));

    //? if >=1.21 {
    public static final MapCodec<DiscoBallBlock> CODEC = simpleCodec(DiscoBallBlock::new);
    @Override protected MapCodec<DiscoBallBlock> codec() { return CODEC; }
    //?}

    public DiscoBallBlock(Properties properties) {
        super(properties);
        // Older saves have a dark light map and no LIT property. Reconcile them once from the saved settings.
        registerDefaultState(defaultBlockState().setValue(LIT, false));
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(LIT);
    }

    public static int lightLevel(BlockState state) { return state.getValue(LIT) ? 12 : 0; }

    @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new DiscoBallBlockEntity(pos, state);
    }

    @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = defaultBlockState().setValue(LIT, DiscoBallBlockEntity.Settings.DEFAULT.powered());
        return context.getClickedFace() == Direction.DOWN
                && canSurvive(state, context.getLevel(), context.getClickedPos()) ? state : null;
    }

    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos ceiling = pos.above();
        return level.hasChunkAt(ceiling) && level.getBlockState(ceiling).isFaceSturdy(level, ceiling, Direction.DOWN);
    }

    @Override public BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
                                           LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        return side == Direction.UP && !canSurvive(state, level, pos) ? Blocks.AIR.defaultBlockState()
                : super.updateShape(state, side, neighbor, level, pos, neighborPos);
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override public void appendHoverText(ItemStack stack,
            //? if >=1.21 {
            Item.TooltipContext context,
            //?} else {
            /*BlockGetter context,
            *///?}
            List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        tooltip.add(Component.translatable("tooltip.craftdistrict.disco_ball.configure",
                Component.translatable("item.craftdistrict.wrench")).withStyle(ChatFormatting.GRAY));
    }
}
