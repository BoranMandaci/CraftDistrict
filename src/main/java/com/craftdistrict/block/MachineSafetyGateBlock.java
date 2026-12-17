package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Two linked levels and two narrow leaves that swing within the doorway. */
public final class MachineSafetyGateBlock extends MultiBlockDecorationBlock {
    private static final BooleanProperty OPEN = BlockStateProperties.OPEN;
    private static final VoxelShape POSTS = Shapes.or(box(0, 0, 7.27, 1.44, 16, 8.73),
            box(14.56, 0, 7.27, 16, 16, 8.73));
    private static final VoxelShape CLOSED = Shapes.or(POSTS, box(1.44, .42, 7.60, 14.56, 16, 8.40));
    private static final VoxelShape OPEN_LEAVES = Shapes.or(POSTS, box(1.06, .42, 8.35, 1.86, 16, 14.97),
            box(14.14, .42, 8.35, 14.94, 16, 14.97));
    private static final VoxelShape HEADER = box(1.44, 15.55, 7.59, 14.56, 16, 8.41);
    private static final VoxelShape[] CLOSED_SHAPES = RestaurantKitchenBlock.rotations(CLOSED);
    private static final VoxelShape[] OPEN_SHAPES = RestaurantKitchenBlock.rotations(OPEN_LEAVES);
    private static final VoxelShape[] CLOSED_TOP_SHAPES = RestaurantKitchenBlock.rotations(Shapes.or(CLOSED, HEADER));
    private static final VoxelShape[] OPEN_TOP_SHAPES = RestaurantKitchenBlock.rotations(Shapes.or(OPEN_LEAVES, HEADER));

    //? if >=1.21 {
    public static final MapCodec<MachineSafetyGateBlock> CODEC = simpleCodec(MachineSafetyGateBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}

    public MachineSafetyGateBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(OPEN, false));
    }

    @Override protected void addPartProperties(StateDefinition.Builder<Block, BlockState> builder) {
        super.addPartProperties(builder);
        builder.add(OPEN);
    }

    @Override protected BlockPos partOffset(BlockState state, int index) { return BlockPos.ZERO.above(index); }

    @Override protected Direction getPlacementFacing(BlockPlaceContext context) {
        Direction facing = super.getPlacementFacing(context);
        Direction side = context.getClickedFace();
        BlockPos pos = context.getClickedPos();
        if (side.getAxis().isHorizontal() && fenceAt(context.getLevel(), pos.relative(side.getOpposite())))
            return facing.getAxis() == side.getAxis() ? facing.getClockWise() : facing;
        int parallel = fenceCount(context.getLevel(), pos, facing.getClockWise());
        int perpendicular = fenceCount(context.getLevel(), pos, facing);
        return perpendicular > parallel ? facing.getClockWise() : facing;
    }

    private static boolean fenceAt(LevelReader level, BlockPos pos) {
        return level.hasChunkAt(pos) && FactoryLineBlock.isSafetyFence(level.getBlockState(pos));
    }

    private static int fenceCount(LevelReader level, BlockPos pos, Direction side) {
        return (fenceAt(level, pos.relative(side)) ? 1 : 0)
                + (fenceAt(level, pos.relative(side.getOpposite())) ? 1 : 0);
    }

    static boolean connects(BlockState state, Direction side) {
        return state.getBlock() instanceof MachineSafetyGateBlock && side.getAxis() != state.getValue(FACING).getAxis();
    }

    static boolean supportsFence(BlockState state) {
        return state.getBlock() instanceof MachineSafetyGateBlock && !state.getValue(PRIMARY);
    }

    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos floor = structureOrigin(state, pos).below();
        return DecorationSupport.isPlaced(state, level, pos) || GymEquipmentBlock.supported(level, floor, Direction.UP);
    }

    @Override public void setPlacedBy(Level level, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (!level.isClientSide && state.getValue(PRIMARY) && isStructureComplete(state, level, pos)) {
            BlockPos top = pos.above();
            level.getBlockState(top).updateNeighbourShapes(level, top, Block.UPDATE_CLIENTS);
        }
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        int turn = RestaurantKitchenBlock.turn(state);
        if (state.getValue(PRIMARY)) return (state.getValue(OPEN) ? OPEN_SHAPES : CLOSED_SHAPES)[turn];
        return (state.getValue(OPEN) ? OPEN_TOP_SHAPES : CLOSED_TOP_SHAPES)[turn];
    }

    //? if >=1.21 {
    @Override public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        return toggle(state, level, pos, player);
    }
    //?} else {
    /*@Override public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player,
                                           net.minecraft.world.InteractionHand hand, BlockHitResult hit) {
        return toggle(state, level, pos, player);
    }
    *///?}

    private InteractionResult toggle(BlockState state, Level level, BlockPos pos, Player player) {
        BlockPos base = structureOrigin(state, pos);
        BlockPos top = base.above();
        if (player.isSpectator() || !level.mayInteract(player, base) || !level.mayInteract(player, top)
                || !isStructureComplete(state, level, pos)) return InteractionResult.PASS;
        if (level.isClientSide) return InteractionResult.SUCCESS;
        BlockState lower = stateForPart(state, 0);
        BlockState upper = stateForPart(state, 1);
        boolean open = !state.getValue(OPEN);
        BlockState changedLower = lower.setValue(OPEN, open);
        BlockState changedUpper = upper.setValue(OPEN, open);
        if (!level.isUnobstructed(changedLower, base, CollisionContext.empty())
                || !level.isUnobstructed(changedUpper, top, CollisionContext.empty())) return InteractionResult.PASS;
        if (!DoorStateUpdates.commit(level, new BlockPos[]{base, top}, new BlockState[]{lower, upper},
                new BlockState[]{changedLower, changedUpper})) return InteractionResult.PASS;
        changedUpper.updateNeighbourShapes(level, top, Block.UPDATE_CLIENTS);
        level.playSound(null, base, open ? SoundEvents.IRON_DOOR_OPEN : SoundEvents.IRON_DOOR_CLOSE,
                SoundSource.BLOCKS, .68F, 1.1F);
        return InteractionResult.CONSUME;
    }
}
