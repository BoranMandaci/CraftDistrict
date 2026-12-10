package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
//?} else {
/*import net.minecraft.world.InteractionHand;
*///?}
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import static com.craftdistrict.block.GameFixtureShapes.packed;

/** One section owns the saved bag position and runs its bounded, server-side transition. */
public final class PunchMachineBlock extends GameFixtureBlock.Indexed {
    private static final int BAG_PART = 2;
    private static final int TALL_START = 4;
    private static final int OPEN_POSE = 12;
    private static final int PHASE_COUNT = 2 * OPEN_POSE;
    private static final int PHASES_PER_ANGLE = 3;
    private static final int OPEN_ANGLE = OPEN_POSE / PHASES_PER_ANGLE;
    private static final double PIVOT_Z = 4.75;
    private static final double LEGACY_PIVOT_Y = 25.70;
    private static final double TALL_PIVOT_Y = 32.37;
    private static final IntegerProperty PART = IntegerProperty.create("part", 0, 9);
    private static final IntegerProperty PHASE = IntegerProperty.create("phase", 0, PHASE_COUNT - 1);
    private static final VoxelShape PLATFORM = box(.72, 0, 1.12, 15.28, 1.88, 31.12);
    private static final GameFixtureShapes.Layout LEGACY_BODY = packed(1, 2, 2, Shapes.or(
            PLATFORM,
            box(1.96, 1.88, 20.38, 14.04, 26.82, 30.56),
            box(.62, 26.38, 2.15, 15.38, 31.92, 30.92)),
            Shapes.or(box(3.12, 17.08, 19.88, 12.88, 24.28, 20.52), mount(LEGACY_PIVOT_Y, 26.38)));
    private static final GameFixtureShapes.Layout TALL_BODY = packed(1, 2, 2, 2, Shapes.or(
            PLATFORM,
            box(1.96, 1.88, 20.38, 14.04, 33.49, 30.56),
            box(.62, 33.05, 2.15, 15.38, 38.59, 30.92)),
            Shapes.or(box(3.12, 21.08, 19.88, 12.88, 28.28, 20.52), mount(TALL_PIVOT_Y, 33.05)));
    private static final GameFixtureShapes.Layout[] LEGACY_POSES = poses(LEGACY_BODY, LEGACY_PIVOT_Y, 1.64);
    private static final GameFixtureShapes.Layout[] TALL_POSES = poses(TALL_BODY, TALL_PIVOT_Y, 2.63);

    public PunchMachineBlock(Properties properties) {
        super(LEGACY_BODY, properties);
        registerDefaultState(defaultBlockState().setValue(PHASE, 0));
    }

    @Override protected IntegerProperty partProperty() { return PART; }

    @Override protected int firstPart(BlockState state) {
        return state.getValue(PART) >= TALL_START ? TALL_START : 0;
    }

    @Override protected BlockState getPlacementState(BlockPlaceContext context) {
        return super.getPlacementState(context).setValue(PART, TALL_START);
    }

    @Override protected void addPartProperties(StateDefinition.Builder<Block, BlockState> builder) {
        super.addPartProperties(builder);
        builder.add(PHASE);
    }

    @Override protected boolean matchesStructurePart(BlockState actual, BlockState expected) {
        return actual.is(this) && actual.getValue(FACING) == expected.getValue(FACING)
                && actual.getValue(PART).equals(expected.getValue(PART));
    }

    @Override protected GameFixtureShapes.Layout layout(BlockState state) {
        boolean tall = firstPart(state) == TALL_START;
        if (partIndex(state) != BAG_PART) return tall ? TALL_BODY : LEGACY_BODY;
        int phase = state.getValue(PHASE);
        int pose = (Math.min(phase, PHASE_COUNT - phase) + PHASES_PER_ANGLE / 2) / PHASES_PER_ANGLE;
        return (tall ? TALL_POSES : LEGACY_POSES)[pose];
    }

    private static VoxelShape mount(double pivotY, double hood) {
        return box(6.19, pivotY - .40, PIVOT_Z - .46, 9.81, hood, PIVOT_Z + .51);
    }

    private static GameFixtureShapes.Layout[] poses(GameFixtureShapes.Layout body, double pivotY, double extension) {
        // The same five legal baked angles cover both sweeps of the saved phase counter.
        GameFixtureShapes.Layout[] poses = new GameFixtureShapes.Layout[OPEN_ANGLE + 1];
        for (int step = 0; step <= OPEN_ANGLE; step++) {
            double angle = Math.PI * step / (2 * OPEN_ANGLE);
            double y = pivotY - 16, sin = Math.sin(angle), cos = Math.cos(angle);
            VoxelShape bag = Shapes.or(section(y, sin, cos, 0, extension + 2.60, .74),
                    section(y, sin, cos, extension + 2.60, extension + 4.23, 1.37),
                    section(y, sin, cos, extension + 4.23, extension + 6.68, 2.04),
                    section(y, sin, cos, extension + 6.68, extension + 7.76, 1.49));
            bag = Shapes.join(bag, Shapes.block(), BooleanOp.AND);
            VoxelShape[] bagShapes = RestaurantKitchenBlock.rotations(bag);
            VoxelShape[][] outline = body.outline().clone();
            outline[BAG_PART] = new VoxelShape[bagShapes.length];
            for (int turn = 0; turn < bagShapes.length; turn++) {
                outline[BAG_PART][turn] = Shapes.or(body.outline()[BAG_PART][turn], bagShapes[turn]).optimize();
            }
            // The flexible bag is selectable, while collision remains on the cabinet and platform.
            poses[step] = new GameFixtureShapes.Layout(body.width(), body.depth(), body.upperRows(), body.topRows(),
                    body.collision(), outline);
        }
        return poses;
    }

    private static VoxelShape section(double y, double sin, double cos, double from, double to, double radius) {
        return box(8 - radius, y - to * sin - radius * cos, PIVOT_Z + from * cos - radius * sin,
                8 + radius, y - from * sin + radius * cos, PIVOT_Z + to * cos + radius * sin);
    }

    private InteractionResult toggle(Level level, BlockPos pos, Player player) {
        BlockState state = level.getBlockState(pos);
        if (player.isSpectator() || !state.is(this) || !isStructureComplete(state, level, pos)) {
            return InteractionResult.PASS;
        }
        BlockPos owner = structureOrigin(state, pos).offset(partOffset(state, BAG_PART));
        BlockState current = level.getBlockState(owner);
        int phase = current.getValue(PHASE);
        if (level instanceof ServerLevel server && (phase == 0 || phase == OPEN_POSE)) {
            advance(server, owner, current, phase + 1);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    private void advance(ServerLevel level, BlockPos pos, BlockState current, int phase) {
        BlockState next = current.setValue(PHASE, phase);
        if (level.setBlock(pos, next, Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE)
                && level.getBlockState(pos) == next && phase != 0 && phase != OPEN_POSE
                && !level.getBlockTicks().hasScheduledTick(pos, this)) {
            level.scheduleTick(pos, this, 1);
        }
    }

    @Override public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (partIndex(state) != BAG_PART) return;
        int phase = state.getValue(PHASE);
        if (phase != 0 && phase != OPEN_POSE) advance(level, pos, state, (phase + 1) % PHASE_COUNT);
    }

    //? if >=1.21 {
    @Override public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        return toggle(level, pos, player);
    }

    public static final MapCodec<PunchMachineBlock> CODEC = simpleCodec(PunchMachineBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?} else {
    /*@Override public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player,
                                            InteractionHand hand, BlockHitResult hit) {
        return hand == InteractionHand.MAIN_HAND ? toggle(level, pos, player) : InteractionResult.PASS;
    }
    *///?}
}
