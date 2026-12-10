package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** The wider version uses the same moving-door transaction and access checks. */
public final class HotelTripleElevatorDoorBlock extends HotelElevatorDoorsBlock {
    private static final int WIDTH = 3;
    private static final IntegerProperty PART = IntegerProperty.create("part", 0, WIDTH * 2 - 1);
    private static final VoxelShape[][] OPEN_SHAPES = openShapes();

    public HotelTripleElevatorDoorBlock(Properties properties) { super(properties); }

    @Override protected void addPartProperties(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(PART, BlockStateProperties.OPEN);
    }

    @Override protected int partCount() { return WIDTH * 2; }
    @Override protected int partIndex(BlockState state) { return state.getValue(PART); }
    @Override protected BlockState stateForPart(BlockState state, int index) { return state.setValue(PART, index); }

    @Override protected BlockPos partOffset(BlockState state, int index) {
        return BlockPos.ZERO.relative(state.getValue(FACING).getClockWise(), index % WIDTH).above(index / WIDTH);
    }

    @Override public BlockState mirror(BlockState state, Mirror mirror) {
        int part = partIndex(state);
        return mirror == Mirror.NONE ? state : state.setValue(FACING, mirror.mirror(state.getValue(FACING)))
                .setValue(PART, part / WIDTH * WIDTH + WIDTH - 1 - part % WIDTH);
    }

    @Override protected VoxelShape[] openShapes(BlockState state) { return OPEN_SHAPES[partIndex(state)]; }

    private static VoxelShape[][] openShapes() {
        VoxelShape[][] shapes = new VoxelShape[WIDTH * 2][];
        for (int part = 0; part < shapes.length; part++) {
            VoxelShape edge = part < WIDTH ? box(0, 0, 13.5, 16, .375, 16) : box(0, 14.75, 13.5, 16, 16, 16);
            VoxelShape jamb = switch (part % WIDTH) {
                case 0 -> box(0, 0, 13.5, 4, 16, 16);
                case 2 -> box(12, 0, 13.5, 16, 16, 16);
                default -> Shapes.empty();
            };
            shapes[part] = RestaurantKitchenBlock.rotations(Shapes.or(edge, jamb));
        }
        return shapes;
    }

    //? if >=1.21 {
    public static final MapCodec<HotelTripleElevatorDoorBlock> CODEC = simpleCodec(HotelTripleElevatorDoorBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
