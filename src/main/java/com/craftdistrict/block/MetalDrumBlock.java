package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class MetalDrumBlock extends DyeableDecorationBlock {
    private static final VoxelShape SHAPE = Shapes.or(box(3.30, 0, 1.65, 12.70, 15, 14.35),
            box(1.65, 0, 3.30, 14.35, 15, 12.70));

    //? if >=1.21 {
    public static final MapCodec<MetalDrumBlock> CODEC = simpleCodec(MetalDrumBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}

    public MetalDrumBlock(Properties properties) { super(properties); }

    @Override public String colorMenuPrefix() { return "screen.craftdistrict.metal_drum_color."; }

    @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        return canSurvive(state, context.getLevel(), context.getClickedPos()) ? state : null;
    }

    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return DecorationSupport.isPlaced(state, level, pos) || GymEquipmentBlock.supported(level, pos.below(), Direction.UP);
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }
}
