package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
//?}
import com.craftdistrict.entity.Seating;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
//? if <1.21 {
/*import net.minecraft.world.InteractionHand;
*///?}
import net.minecraft.world.InteractionResult;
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
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Modular public-space island. Both modules join at the deck; only planters join at the raised rim. */
public abstract class MallIslandBlock extends RotatableDecorationBlock {
    public enum Link implements StringRepresentable {
        NONE, SEAT, PLANTER;
        @Override public String getSerializedName() { return name().toLowerCase(java.util.Locale.ROOT); }
    }

    private static final Direction[] SIDES = {Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST};
    private static final EnumProperty<Link> NORTH = EnumProperty.create("north", Link.class);
    private static final EnumProperty<Link> EAST = EnumProperty.create("east", Link.class);
    private static final EnumProperty<Link> SOUTH = EnumProperty.create("south", Link.class);
    private static final EnumProperty<Link> WEST = EnumProperty.create("west", Link.class);
    private static final VoxelShape[][] SEAT_SHAPES = new VoxelShape[16][4];
    private static final VoxelShape[][] PLANTER_COLLISION = new VoxelShape[16][16];
    private static final VoxelShape[][] PLANTER_OUTLINE = new VoxelShape[16][16];

    static {
        VoxelShape[] pads = RestaurantKitchenBlock.rotations(box(2.2,7.5,1.4,13.8,8.65,11.1));
        VoxelShape cornerPad = box(2.4,7.5,2.4,13.6,8.65,13.6);
        VoxelShape foliage = box(1.3,12.1,1.3,14.7,20.6,14.7);
        VoxelShape[] rims = new VoxelShape[16];
        for (int joined = 0; joined < rims.length; joined++) rims[joined] = footprint(joined, 1.6, 7.5, 12.1);
        for (int base = 0; base < 16; base++) {
            VoxelShape deck = footprint(base, .25, 0, 7.5);
            if (isCorner(base)) java.util.Arrays.fill(SEAT_SHAPES[base], Shapes.or(deck, cornerPad).optimize());
            else for (int turn = 0; turn < 4; turn++) SEAT_SHAPES[base][turn] = Shapes.or(deck, pads[turn]).optimize();
            for (int joined = 0; joined < 16; joined++) {
                if ((joined & ~base) != 0) continue;
                VoxelShape planter = Shapes.or(deck, rims[joined]).optimize();
                PLANTER_COLLISION[base][joined] = planter;
                PLANTER_OUTLINE[base][joined] = Shapes.or(planter, foliage).optimize();
            }
        }
    }

    private static boolean isCorner(int mask) {
        return mask == 3 || mask == 6 || mask == 9 || mask == 12;
    }

    private static VoxelShape footprint(int mask, double inset, double y, double top) {
        double x = (mask & 8) != 0 ? 0 : inset, z = (mask & 1) != 0 ? 0 : inset;
        double X = (mask & 2) != 0 ? 16 : 16-inset, Z = (mask & 4) != 0 ? 16 : 16-inset;
        double bevel = inset < 1 ? 2.2 : 1.5;
        boolean front = (mask & 1) == 0, back = (mask & 4) == 0;
        double left = (mask & 8) == 0 ? bevel : 0, right = (mask & 2) == 0 ? bevel : 0;
        VoxelShape shape = box(x,y,front ? z+bevel : z,X,top,back ? Z-bevel : Z);
        if (front) shape = Shapes.or(shape, box(x+left,y,z,X-right,top,z+bevel*.45),
                box(x+left*.45,y,z+bevel*.45,X-right*.45,top,z+bevel));
        if (back) shape = Shapes.or(shape, box(x+left*.45,y,Z-bevel,X-right*.45,top,Z-bevel*.45),
                box(x+left,y,Z-bevel*.45,X-right,top,Z));
        return shape.optimize();
    }

    protected MallIslandBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(NORTH, Link.NONE).setValue(EAST, Link.NONE)
                .setValue(SOUTH, Link.NONE).setValue(WEST, Link.NONE));
    }

    protected abstract Link kind();

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(NORTH, EAST, SOUTH, WEST);
    }

    private static EnumProperty<Link> property(Direction side) {
        return switch (side) { case NORTH -> NORTH; case EAST -> EAST; case SOUTH -> SOUTH; case WEST -> WEST;
            default -> throw new IllegalArgumentException("Non-horizontal island connection"); };
    }

    private static Link link(BlockState state) { return state.getBlock() instanceof MallIslandBlock island ? island.kind() : Link.NONE; }

    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return DecorationSupport.isPlaced(state, level, pos) || level.getBlockState(pos.below()).isFaceSturdy(level, pos.below(), Direction.UP);
    }

    @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        BlockPos pos = context.getClickedPos();
        if (!canSurvive(state, context.getLevel(), pos)) return null;
        Direction clicked = context.getClickedFace();
        if (kind() == Link.SEAT && clicked.getAxis().isHorizontal()) {
            BlockState neighbor = context.getLevel().getBlockState(pos.relative(clicked.getOpposite()));
            if (link(neighbor) == Link.PLANTER) state = state.setValue(FACING, clicked);
            else if (link(neighbor) == Link.SEAT && neighbor.getValue(FACING).getAxis() != clicked.getAxis())
                state = state.setValue(FACING, neighbor.getValue(FACING));
        }
        for (Direction side : SIDES) state = state.setValue(property(side), link(context.getLevel().getBlockState(pos.relative(side))));
        return state;
    }

    @Override public BlockState updateShape(BlockState state, Direction side, BlockState neighbor, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (side == Direction.DOWN && !neighbor.isFaceSturdy(level, neighborPos, Direction.UP)) return Blocks.AIR.defaultBlockState();
        return side.getAxis().isHorizontal() ? state.setValue(property(side), link(neighbor)) : state;
    }

    @Override public BlockState rotate(BlockState state, Rotation rotation) {
        BlockState result = super.rotate(state, rotation);
        for (Direction side : SIDES) result = result.setValue(property(rotation.rotate(side)), state.getValue(property(side)));
        return result;
    }

    @Override public BlockState mirror(BlockState state, Mirror mirror) {
        BlockState result = super.rotate(state, mirror.getRotation(state.getValue(FACING)));
        for (Direction side : SIDES) result = result.setValue(property(mirror.mirror(side)), state.getValue(property(side)));
        return result;
    }

    private static int mask(BlockState state, boolean plantsOnly) {
        int mask = 0;
        for (int i = 0; i < 4; i++) {
            Link link = state.getValue(property(SIDES[i]));
            if (plantsOnly ? link == Link.PLANTER : link != Link.NONE) mask |= 1 << i;
        }
        return mask;
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        int base = mask(state, false);
        return kind() == Link.SEAT ? SEAT_SHAPES[base][RestaurantKitchenBlock.turn(state)] : PLANTER_OUTLINE[base][mask(state,true)];
    }

    @Override public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        int base = mask(state, false);
        return kind() == Link.SEAT ? SEAT_SHAPES[base][RestaurantKitchenBlock.turn(state)] : PLANTER_COLLISION[base][mask(state,true)];
    }

    public static final class Seat extends MallIslandBlock implements SittableBlock {
        public Seat(Properties properties) { super(properties); }
        @Override protected Link kind() { return Link.SEAT; }
        @Override public double seatHeight() { return 8.65 / 16; }
        @Override public double forwardOffset() { return 1.7 / 16; }
        @Override public double forwardOffset(BlockState state) { return isCorner(mask(state, false)) ? 0 : forwardOffset(); }

        //? if >=1.21 {
        public static final MapCodec<Seat> CODEC = simpleCodec(Seat::new);
        @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
        @Override public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
            return Seating.sit(state, level, pos, player);
        }
        //?} else {
        /*@Override public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
            return hand == InteractionHand.MAIN_HAND ? Seating.sit(state, level, pos, player) : InteractionResult.PASS;
        }
        *///?}

        @Override public void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement, boolean moving) {
            if (!replacement.is(this) || replacement.getValue(FACING) != state.getValue(FACING)) Seating.removeAt(level, pos);
            super.onRemove(state, level, pos, replacement, moving);
        }
    }

    public static final class Planter extends MallIslandBlock {
        public Planter(Properties properties) { super(properties); }
        @Override protected Link kind() { return Link.PLANTER; }
        //? if >=1.21 {
        public static final MapCodec<Planter> CODEC = simpleCodec(Planter::new);
        @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
        //?}
    }
}
