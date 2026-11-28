package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Rotating either surface also rotates its longitudinal wood grain. */
public final class BowlingSurfaceBlock extends RotatableDecorationBlock {
    private final boolean gutter;

    //? if >=1.21 {
    public static final MapCodec<BowlingSurfaceBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Codec.BOOL.fieldOf("gutter").forGetter((BowlingSurfaceBlock block) -> block.gutter),
            propertiesCodec()).apply(instance, BowlingSurfaceBlock::new));

    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}

    public BowlingSurfaceBlock(boolean gutter, Properties properties) {
        super(properties);
        this.gutter = gutter;
    }

    static boolean laneAlong(BlockState state, Direction.Axis axis) {
        return state.getBlock() instanceof BowlingSurfaceBlock surface && !surface.gutter && state.getValue(FACING).getAxis() == axis;
    }

    static boolean woodToward(BlockState state, Direction direction) {
        return state.getBlock() instanceof BowlingSurfaceBlock surface && surface.gutter
                && state.getValue(FACING).getClockWise() == direction;
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return gutter ? BowlingShapes.GUTTER[RestaurantKitchenBlock.turn(state)] : Shapes.block();
    }

    @Override public boolean skipRendering(BlockState state, BlockState adjacent, Direction side) {
        Direction facing = state.getValue(FACING);
        return gutter && side.getAxis() == facing.getAxis() && adjacent.is(this) && adjacent.getValue(FACING) == facing
                || super.skipRendering(state, adjacent, side);
    }

    @Override public BlockState mirror(BlockState state, Mirror mirror) {
        if (!gutter) return super.mirror(state, mirror);
        Direction woodenSide = state.getValue(FACING).getClockWise();
        return state.setValue(FACING, mirror.mirror(woodenSide).getCounterClockWise());
    }
}
