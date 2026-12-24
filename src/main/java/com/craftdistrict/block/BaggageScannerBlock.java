package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** A linked X-ray tunnel and infeed/outfeed conveyor beds. */
public final class BaggageScannerBlock extends MultiBlockDecorationBlock {
    public static final IntegerProperty PART = IntegerProperty.create("part", 0, 7);
    public static final BooleanProperty EXTENDED = BooleanProperty.create("extended");
    private static final BlockPos[] OFFSETS = {
            BlockPos.ZERO, new BlockPos(0, 0, -1), new BlockPos(0, 0, 1),
            new BlockPos(0, 1, 0), new BlockPos(0, 0, -2), new BlockPos(0, 0, 2),
            new BlockPos(0, 1, -1), new BlockPos(0, 1, 1)
    };
    private static final VoxelShape[][] LONG_SHAPES = createShapes(true);
    private static final VoxelShape[][] SHORT_SHAPES = createShapes(false);

    public BaggageScannerBlock(Properties properties) {
        super(properties);
        // Existing fixtures stay inside their original footprint until picked up and placed again.
        registerDefaultState(defaultBlockState().setValue(EXTENDED, false));
    }

    private static VoxelShape[][] createShapes(boolean extended) {
        int start = extended ? -8 : 0, end = extended ? 24 : 16;
        int front = extended ? -32 : -16, rear = extended ? 48 : 32;
        VoxelShape body = Shapes.or(
                box(.55, 0, start + .45, 15.45, 11.1, end - .45),
                box(.35, 10.1, start, 3.05, 22.55, end),
                box(12.95, 10.1, start, 15.65, 22.55, end),
                box(.35, 22.55, start, 15.65, 27.65, end),
                box(.7, 8.75, front, 15.3, 11.15, start),
                box(.7, 8.75, end, 15.3, 11.15, rear));
        for (int z : new int[]{front + 3, start - 4, end + 2, rear - 4}) {
            body = Shapes.or(body, box(1.15, 0, z, 2.9, 8.75, z + 2),
                    box(13.1, 0, z, 14.85, 8.75, z + 2));
        }
        VoxelShape[][] result = new VoxelShape[extended ? 8 : 4][];
        for (int index = 0; index < result.length; index++) {
            BlockPos offset = OFFSETS[index];
            VoxelShape section = Shapes.join(body.move(-offset.getX(), -offset.getY(), -offset.getZ()),
                    Shapes.block(), BooleanOp.AND);
            result[index] = RestaurantKitchenBlock.rotations(section);
        }
        return result;
    }

    @Override protected void addPartProperties(StateDefinition.Builder<Block, BlockState> builder) {
        super.addPartProperties(builder);
        builder.add(PART, EXTENDED);
    }
    @Override protected int partCount() { return 8; }
    @Override protected int partCount(BlockState state) { return state.getValue(EXTENDED) ? 8 : 4; }
    @Override protected int partIndex(BlockState state) {
        return Math.min(state.getValue(PART), partCount(state) - 1);
    }
    @Override protected BlockState getPlacementState(BlockPlaceContext context) {
        BlockState state = super.getPlacementState(context);
        return state == null ? null : state.setValue(EXTENDED, true);
    }
    @Override protected BlockState stateForPart(BlockState state, int index) {
        return super.stateForPart(state, index).setValue(PART, index);
    }
    @Override protected BlockPos partOffset(BlockState state, int index) {
        BlockPos offset = OFFSETS[index];
        return BlockPos.ZERO.relative(state.getValue(FACING), -offset.getZ()).above(offset.getY());
    }
    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        if (DecorationSupport.isPlaced(state, level, pos)) return true;
        BlockPos origin = structureOrigin(state, pos);
        int reach = state.getValue(EXTENDED) ? 2 : 1;
        for (int index = -reach; index <= reach; index++) {
            BlockPos floor = origin.relative(state.getValue(FACING), index).below();
            if (!GymEquipmentBlock.supported(level, floor, Direction.UP)) return false;
        }
        return true;
    }
    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        VoxelShape[][] shapes = state.getValue(EXTENDED) ? LONG_SHAPES : SHORT_SHAPES;
        return shapes[partIndex(state)][RestaurantKitchenBlock.turn(state)];
    }
    @Override public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return getShape(state, level, pos, context);
    }

    //? if >=1.21 {
    public static final MapCodec<BaggageScannerBlock> CODEC = simpleCodec(BaggageScannerBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
