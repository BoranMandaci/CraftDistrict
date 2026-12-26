package com.craftdistrict.block;

import com.craftdistrict.entity.Seating;
//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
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

/** Static stadium seats with the shared sixteen-colour wrench palette. */
public final class StadiumSeatBlock extends DyeableDecorationBlock implements SittableBlock {
    public enum Design implements StringRepresentable {
        STANDARD(2.32, 0x3269B1), VIP(9, 0xA73539), DUGOUT(9, 0x45494E);
        final double height;
        final int color;
        Design(double height, int color) { this.height = height / 16; this.color = color; }
        @Override public String getSerializedName() { return name().toLowerCase(java.util.Locale.ROOT); }
    }

    private static final VoxelShape[][] SHAPES = {
            RestaurantKitchenBlock.rotations(Shapes.or(
                    box(1,0,1,15,2.32,12.1),
                    box(1.4,2.32,10.75,14.6,4.15,13.25), box(1.55,4.15,11.86,14.45,6.9,14.36),
                    box(2,6.9,12.97,14,9.1,15.28), box(2.8,9.1,13.89,13.2,10.71,15.95)).optimize()),
            RestaurantKitchenBlock.rotations(Shapes.or(
                    box(2.5,0,4.2,4.8,.66,11.5), box(11.2,0,4.2,13.5,.66,11.5),
                    box(2.95,.55,7,4.35,7,9), box(11.65,.55,7,13.05,7,9),
                    box(1.6,7,1.75,14.4,9,12.2),
                    box(.55,9,2.15,3.25,12.55,11.5), box(12.75,9,2.15,15.45,12.55,11.5),
                    box(2.25,9,9.32,13.75,11.62,12.09), box(2.05,11.62,10.57,13.95,14.76,13.39),
                    box(2.5,14.76,11.87,13.5,17.9,14.69), box(3.2,17.9,13.17,12.8,20.03,15.57),
                    box(4,20.03,14.05,12,20.86,15.92)).optimize()),
            RestaurantKitchenBlock.rotations(Shapes.or(
                    box(4.9,0,4.9,11.1,.55,12.75), box(6.35,.55,7,9.65,7,10.5),
                    box(0,7,5.6,16,7.7,12.2), box(1.4,7.35,1.65,14.6,7.7,5.6),
                    box(.85,7.7,1.65,15.15,9,11.9), box(3.4,7.35,1.05,12.6,8.9,1.65),
                    box(.85,9,1.65,3.1,9.78,6.6), box(12.9,9,1.65,15.15,9.78,6.6),
                    box(1.15,9,6.6,3.1,9.32,11.9), box(12.9,9,6.6,14.85,9.32,11.9),
                    box(1.18,8.08,9.07,14.82,11.05,11.8), box(1.05,11.05,9.9,14.95,13.76,12.91),
                    box(1.6,13.76,11.09,14.4,15.58,13.68), box(2.3,15.58,11.98,13.7,17.42,14.46),
                    box(2.45,17.42,12.84,13.55,18.22,14.81),
                    box(2.65,18.22,13.19,13.35,20.67,15.77), box(3.4,20.67,14.23,12.6,20.99,15.76)).optimize())
    };
    private final Design design;

    public StadiumSeatBlock(Design design, Properties properties) { super(properties); this.design = design; }
    public int defaultColor() { return design.color; }
    @Override public String colorMenuPrefix() { return "screen.craftdistrict.stadium_seat_color."; }
    @Override public double seatHeight() { return design.height; }
    @Override public double forwardOffset() { return (design == Design.STANDARD ? 3.0 : 3.5) / 16; }
    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES[design.ordinal()][RestaurantKitchenBlock.turn(state)];
    }
    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return DecorationSupport.isPlaced(state, level, pos) || level.getBlockState(pos.below()).isFaceSturdy(level, pos.below(), Direction.UP);
    }
    @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        return state != null && canSurvive(state, context.getLevel(), context.getClickedPos()) ? state : null;
    }
    @Override public BlockState updateShape(BlockState state, Direction direction, BlockState neighbor, LevelAccessor level,
                                            BlockPos pos, BlockPos neighborPos) {
        return direction == Direction.DOWN && !canSurvive(state, level, pos) ? Blocks.AIR.defaultBlockState() : state;
    }
    //? if >=1.21 {
    @Override public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        return Seating.sit(state, level, pos, player);
    }
    public static final MapCodec<StadiumSeatBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            StringRepresentable.fromEnum(Design::values).fieldOf("design").forGetter((StadiumSeatBlock b) -> b.design),
            propertiesCodec()).apply(instance, StadiumSeatBlock::new));
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?} else {
    /*@Override public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        InteractionResult result = super.use(state, level, pos, player, hand, hit);
        return result.consumesAction() || hand != InteractionHand.MAIN_HAND ? result : Seating.sit(state, level, pos, player);
    }
    *///?}
    @Override public void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement, boolean moving) {
        if (!replacement.is(this) || replacement.getValue(FACING) != state.getValue(FACING)) Seating.removeAt(level, pos);
        super.onRemove(state, level, pos, replacement, moving);
    }
}
