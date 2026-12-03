package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class SchoolWideBlock extends MultiBlockDecorationBlock {
    private static final VoxelShape[][] SHAPES = {
            RestaurantKitchenBlock.rotations(Shapes.or(box(.25, 14.125, .5, 16, 16, 15.5),
                    box(1.75, 0, 1.75, 11.25, 14.125, 14.625),
                    box(11.25, 6.25, 1.75, 16, 14.125, 3))),
            RestaurantKitchenBlock.rotations(Shapes.or(box(0, 14.125, .5, 15.75, 16, 15.5),
                    box(13, 0, 1.75, 15, 14.125, 14.625),
                    box(0, 6.25, 1.75, 13, 14.125, 3)))};

    //? if >=1.21 {
    public static final MapCodec<SchoolWideBlock> CODEC = simpleCodec(SchoolWideBlock::new);
    //?}

    public SchoolWideBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected Direction getExtensionDirection(BlockState state) {
        return state.getValue(FACING).getClockWise();
    }

    @Override
    protected Direction getPlacementFacing(BlockPlaceContext context) {
        // The drawers and knee opening are opposite the audience-facing panel.
        return context.getHorizontalDirection();
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        if (DecorationSupport.isPlaced(state, level, pos)) return true;
        BlockPos floor = pos.below();
        return level.hasChunkAt(floor) && level.getBlockState(floor).isFaceSturdy(level, floor, Direction.UP);
    }

    @Override
    public BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
                                  LevelAccessor level, BlockPos pos, BlockPos otherPos) {
        int otherPart = 1 - partIndex(state);
        Direction extension = getExtensionDirection(state);
        Direction partner = otherPart == 1 ? extension : extension.getOpposite();
        if (side == partner && neighbor != stateForPart(state, otherPart)
                && !isRemovingLinkedStructure(state, level, pos)) {
            return Blocks.AIR.defaultBlockState();
        }
        return super.updateShape(state, side, neighbor, level, pos, otherPos);
    }

    @Override
    public BlockState mirror(BlockState state, Mirror mirror) {
        BlockState result = super.mirror(state, mirror);
        return mirror == Mirror.NONE ? result : stateForPart(result, 1 - partIndex(state));
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES[partIndex(state)][RestaurantKitchenBlock.turn(state)];
    }

    //? if >=1.21 {
    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return CODEC;
    }
    //?}
}
