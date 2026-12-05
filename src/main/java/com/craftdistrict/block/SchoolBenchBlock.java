package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
//?}
import com.craftdistrict.entity.Seating;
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
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** A single corridor bench with one independently usable seat per half. */
public final class SchoolBenchBlock extends MultiBlockDecorationBlock implements SittableBlock {
    private static final double SEAT_TOP = 8.60;
    private static final VoxelShape[][] SHAPES = {half(true), half(false)};

    public SchoolBenchBlock(Properties properties) { super(properties); }

    private static VoxelShape[] half(boolean first) {
        double legMin = first ? 1.62 : 12.5;
        double legMax = first ? 3.5 : 14.38;
        double seatMin = first ? .67 : 0;
        double seatMax = first ? 16 : 15.33;
        double armMin = first ? .86 : 12.84;
        double armMax = first ? 3.16 : 15.14;
        return RestaurantKitchenBlock.rotations(Shapes.or(
                box(seatMin, 6.55, 3.1, seatMax, SEAT_TOP, 12.82),
                box(legMin, 0, 3.55, legMax, 6.55, 5.37),
                box(legMin, 0, 11.0, legMax, 6.55, 13.13),
                box(legMin, 3.10, 5.37, legMax, 4.16, 11.0),
                box(first ? 1.62 : 12.88, SEAT_TOP, 3.85, first ? 3.12 : 14.38, 10.95, 5.29),
                box(armMin, 10.95, 3.47, armMax, 11.72, 13.08),
                box(seatMin, SEAT_TOP, 11.05, seatMax, 11.08, 13.38),
                box(seatMin, 11.08, 11.72, seatMax, 13.45, 14.34),
                box(seatMin, 13.45, 12.76, seatMax, 15.82, 15.25)));
    }

    @Override protected Direction getExtensionDirection(BlockState state) { return state.getValue(FACING).getClockWise(); }

    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return DecorationSupport.isPlaced(state, level, pos)
                || GymEquipmentBlock.supported(level, pos.below(), Direction.UP);
    }

    @Override public BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
                                            LevelAccessor level, BlockPos pos, BlockPos otherPos) {
        boolean first = state.getValue(PRIMARY);
        Direction extension = getExtensionDirection(state);
        if (side == (first ? extension : extension.getOpposite())
                && neighbor != stateForPart(state, first ? 1 : 0)
                && !isRemovingLinkedStructure(state, level, pos)) return Blocks.AIR.defaultBlockState();
        return super.updateShape(state, side, neighbor, level, pos, otherPos);
    }

    @Override public BlockState mirror(BlockState state, Mirror mirror) {
        BlockState mirrored = super.mirror(state, mirror);
        return mirror == Mirror.NONE ? mirrored : stateForPart(mirrored, 1 - partIndex(state));
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES[partIndex(state)][RestaurantKitchenBlock.turn(state)];
    }

    @Override public double seatHeight() { return SEAT_TOP / 16; }
    @Override public double forwardOffset() { return 1.92 / 16; }

    //? if >=1.21 {
    @Override public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        return Seating.sit(state, level, pos, player);
    }
    //?} else {
    /*@Override public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player,
                                           InteractionHand hand, BlockHitResult hit) {
        return hand == InteractionHand.MAIN_HAND ? Seating.sit(state, level, pos, player) : InteractionResult.PASS;
    }
    *///?}

    @Override public void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement, boolean moving) {
        if (!replacement.is(this) || replacement.getValue(FACING) != state.getValue(FACING)) Seating.removeAt(level, pos);
        super.onRemove(state, level, pos, replacement, moving);
    }

    //? if >=1.21 {
    public static final MapCodec<SchoolBenchBlock> CODEC = simpleCodec(SchoolBenchBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
