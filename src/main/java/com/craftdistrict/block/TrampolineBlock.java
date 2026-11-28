package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class TrampolineBlock extends MultiBlockDecorationBlock {
    // Part zero retains the original single-block trampoline in saved worlds.
    private static final IntegerProperty PART = IntegerProperty.create("part", 0, 4);
    private static final double MAX_BOUNCE_SPEED = .76;
    private static final double DECK_TOP = 5.52;

    // All contact with the collision shape is with the deck, including its padded rim.
    private static final VoxelShape LEGACY_DECK = Shapes.or(
            box(3.30, 4.38, .95, 12.70, DECK_TOP, 2.00), box(2.02, 4.38, 2.00, 13.98, DECK_TOP, 3.25),
            box(.90, 4.38, 3.25, 15.10, DECK_TOP, 12.75), box(2.02, 4.38, 12.75, 13.98, DECK_TOP, 14.00),
            box(3.30, 4.38, 14.00, 12.70, DECK_TOP, 15.05));
    private static final VoxelShape LEGACY_OUTLINE = Shapes.or(LEGACY_DECK,
            box(2.15, 0, 2.30, 4.42, 4.38, 4.55), box(11.58, 0, 2.30, 13.85, 4.38, 4.55),
            box(2.15, 0, 11.45, 4.42, 4.38, 13.70), box(11.58, 0, 11.45, 13.85, 4.38, 13.70));

    public TrampolineBlock(Properties properties) {
        super(properties);
    }

    @Override protected void addPartProperties(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(PART);
    }

    @Override protected BlockState getPlacementState(BlockPlaceContext context) {
        return super.getPlacementState(context).setValue(PART, 1);
    }

    private static boolean legacy(BlockState state) {
        return state.getValue(PART) == 0;
    }

    @Override protected int partCount(BlockState state) {
        return legacy(state) ? 1 : 4;
    }

    @Override protected int partIndex(BlockState state) {
        return Math.max(0, state.getValue(PART) - 1);
    }

    @Override protected BlockState stateForPart(BlockState state, int index) {
        return legacy(state) ? state : state.setValue(PART, index + 1);
    }

    @Override protected BlockPos partOffset(BlockState state, int index) {
        Direction facing = state.getValue(FACING);
        return BlockPos.ZERO.relative(facing.getClockWise(), index % 2).relative(facing.getOpposite(), index / 2);
    }

    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return DecorationSupport.isPlaced(state, level, pos)
                || GymEquipmentBlock.supported(level, pos.below(), Direction.UP);
    }

    @Override public BlockState updateShape(BlockState state, Direction direction, BlockState neighbor,
                                            LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (!legacy(state) && direction.getAxis().isHorizontal()) {
            int part = partIndex(state);
            Direction facing = state.getValue(FACING);
            Direction across = facing.getClockWise();
            Direction row = part < 2 ? facing.getOpposite() : facing;
            Direction column = part % 2 == 0 ? across : across.getOpposite();
            int partner = direction == row ? part ^ 2 : direction == column ? part ^ 1 : -1;
            if (partner >= 0 && neighbor != stateForPart(state, partner)
                    && !isRemovingLinkedStructure(state, level, pos)) {
                return Blocks.AIR.defaultBlockState();
            }
        }
        return super.updateShape(state, direction, neighbor, level, pos, neighborPos);
    }

    @Override public BlockState mirror(BlockState state, Mirror mirror) {
        BlockState mirrored = super.mirror(state, mirror);
        return mirror == Mirror.NONE || legacy(state) ? mirrored : stateForPart(mirrored, partIndex(state) ^ 1);
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return legacy(state) ? LEGACY_OUTLINE
                : OutdoorSportsShapes.TRAMPOLINE_OUTLINE[partIndex(state)][RestaurantKitchenBlock.turn(state)];
    }

    @Override public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return legacy(state) ? LEGACY_DECK
                : OutdoorSportsShapes.TRAMPOLINE_DECK[partIndex(state)][RestaurantKitchenBlock.turn(state)];
    }

    @Override public void fallOn(Level level, BlockState state, BlockPos pos, Entity entity, float distance) {
        if (canBounce(entity)) {
            entity.causeFallDamage(distance, 0, level.damageSources().fall());
        } else {
            super.fallOn(level, state, pos, entity, distance);
        }
    }

    @Override public void updateEntityAfterFallOn(BlockGetter level, Entity entity) {
        if (!entity.onGround() || !canBounce(entity)) {
            super.updateEntityAfterFallOn(level, entity);
            return;
        }

        // Like slime, reflect each downward landing on both sides, including small rebounds.
        Vec3 velocity = entity.getDeltaMovement();
        if (velocity.y < 0) {
            entity.setDeltaMovement(velocity.x, Math.min(-velocity.y, MAX_BOUNCE_SPEED), velocity.z);
        }
    }

    private static boolean canBounce(Entity entity) {
        return entity instanceof Player && !entity.isSuppressingBounce();
    }

    //? if >=1.21 {
    public static final MapCodec<TrampolineBlock> CODEC = simpleCodec(TrampolineBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
