package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import static net.minecraft.world.level.block.state.properties.BlockStateProperties.OPEN;

public final class ChemicalStorageCabinetBlock extends MultiBlockDecorationBlock {
    private static final VoxelShape LOWER_CASE = Shapes.or(walls(2.05, 16),
            box(.47, 0, 7.46, 15.53, .92, 15.7), box(0, .92, 7.15, 16, 2.05, 16),
            shelf(8.86, 9.45), hinges(5.30),
            box(2.38, 2.05, 9.27, 4.96, 6.88, 11.65), box(6.2, 2.05, 10.85, 9.42, 6.41, 13.55),
            box(10.57, 2.05, 9.44, 13.67, 4.94, 11.84), box(2.65, 9.45, 9.4, 5.33, 14.57, 11.82),
            box(6.63, 9.45, 11.31, 9.77, 13.52, 13.73), box(11.38, 9.45, 9.85, 13.66, 12.73, 11.91));
    private static final VoxelShape UPPER_CASE = Shapes.or(walls(0, 14.8),
            shelf(0, .59), shelf(7.53, 8.12), box(0, 14.8, 7.15, 16, 16, 16), hinges(9.05),
            box(2.16, .59, 10.29, 5.08, 3.89, 12.95), box(6.49, .59, 9.37, 9.05, 5.74, 11.59),
            box(10.77, .59, 10.86, 13.59, 5.23, 13.46), box(3.05, 8.12, 10.68, 6.45, 13.05, 13.38),
            box(7.88, 8.12, 9.51, 10.2, 12.87, 11.73), box(11.78, 8.12, 11.06, 13.8, 11.62, 13.16));
    private static final VoxelShape[][] CLOSED = {
            RestaurantKitchenBlock.rotations(Shapes.or(LOWER_CASE, closedDoors(2.12, 16, 13.33, 16))),
            RestaurantKitchenBlock.rotations(Shapes.or(UPPER_CASE, closedDoors(0, 14.75, 0, 2.21)))
    };
    private static final VoxelShape[][] OPENED = {
            RestaurantKitchenBlock.rotations(Shapes.or(LOWER_CASE, openDoors(2.12, 16, 13.33, 16))),
            RestaurantKitchenBlock.rotations(Shapes.or(UPPER_CASE, openDoors(0, 14.75, 0, 2.21)))
    };

    private static VoxelShape walls(double minY, double maxY) {
        return Shapes.or(box(0, minY, 7.15, 1.16, maxY, 16), box(14.84, minY, 7.15, 16, maxY, 16),
                box(1.16, minY, 15.22, 14.84, maxY, 16));
    }

    private static VoxelShape shelf(double bottom, double top) {
        return box(1.16, bottom, 7.53, 14.84, top, 15.22);
    }

    private static VoxelShape hinges(double bottom) {
        return Shapes.or(box(.67, bottom, 6.93, 1.19, bottom + 1.1, 7.46),
                box(14.81, bottom, 6.93, 15.33, bottom + 1.1, 7.46));
    }

    private static VoxelShape closedDoors(double bottom, double top, double handleBottom, double handleTop) {
        return Shapes.or(box(.92, bottom, 6.64, 15.08, top, 7.13),
                box(7.43, handleBottom, 6.29, 7.71, handleTop, 6.64),
                box(8.29, handleBottom, 6.29, 8.57, handleTop, 6.64));
    }

    private static VoxelShape openDoors(double bottom, double top, double handleBottom, double handleTop) {
        return Shapes.or(box(.41, bottom, .07, .90, top, 7.15), box(15.10, bottom, .07, 15.59, top, 7.15),
                box(.06, handleBottom, .36, .41, handleTop, .64),
                box(15.59, handleBottom, .36, 15.94, handleTop, .64));
    }

    public ChemicalStorageCabinetBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(OPEN, false));
    }

    @Override protected void addPartProperties(StateDefinition.Builder<Block, BlockState> builder) {
        super.addPartProperties(builder);
        builder.add(OPEN);
    }

    @Override protected Direction getExtensionDirection(BlockState state) { return Direction.UP; }

    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return DecorationSupport.isPlaced(state, level, pos)
                || GymEquipmentBlock.supported(level, structureOrigin(state, pos).below(), Direction.UP);
    }

    @Override public BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
                                            LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        boolean lower = state.getValue(PRIMARY);
        if (side == (lower ? Direction.UP : Direction.DOWN)
                && neighbor != stateForPart(state, lower ? 1 : 0)
                && !isRemovingLinkedStructure(state, level, pos)) return Blocks.AIR.defaultBlockState();
        return super.updateShape(state, side, neighbor, level, pos, neighborPos);
    }

    private InteractionResult toggle(Level level, BlockPos pos, Player player) {
        return CabinetInteraction.toggleLinked(this, level, pos, player, SoundEvents.IRON_DOOR_OPEN, SoundEvents.IRON_DOOR_CLOSE);
    }

    //? if >=1.21 {
    @Override public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        return toggle(level, pos, player);
    }
    //?} else {
    /*@Override public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player,
                                           InteractionHand hand, BlockHitResult hit) {
        return hand == InteractionHand.MAIN_HAND ? toggle(level, pos, player) : InteractionResult.PASS;
    }
    *///?}

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return (state.getValue(OPEN) ? OPENED : CLOSED)[partIndex(state)][RestaurantKitchenBlock.turn(state)];
    }

    //? if >=1.21 {
    public static final MapCodec<ChemicalStorageCabinetBlock> CODEC = simpleCodec(ChemicalStorageCabinetBlock::new);
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
