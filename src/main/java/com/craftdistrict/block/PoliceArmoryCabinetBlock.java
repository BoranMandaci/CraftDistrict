package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Locale;

public final class PoliceArmoryCabinetBlock extends WideTallDecorationBlock {
    private static final class Housing {
        static final VoxelShape SHAPE = Shapes.or(
                box(.65, 0, 2.05, 31.35, 1.78, 15.28),
                box(.8, 1.78, 2.85, 2.25, 30.48, 15.02),
                box(29.75, 1.78, 2.85, 31.2, 30.48, 15.02),
                box(2.25, 1.78, 13.88, 29.75, 30.48, 15.02),
                box(1.16, 29.38, 2.41, 30.84, 30.48, 3.18),
                box(.65, 30.48, 2.28, 31.35, 32, 15.28));
    }

    public enum Design implements StringRepresentable {
        MIXED(Shapes.or(
                box(15.52, 1.78, 4.3, 16.48, 28.96, 13.88),
                box(16.48, 10.56, 3.98, 29.75, 11.32, 13.88),
                box(16.48, 20.36, 3.98, 29.75, 21.12, 13.88),
                box(3.3, 1.78, 5.65, 14.8, 3.25, 13.88),
                box(3.3, 22.6, 9.72, 15.52, 23.44, 13.88),
                box(18.12, 1.78, 5.2, 28.64, 7.05, 12.67))),
        PISTOLS(Shapes.or(
                box(2.25, 3.4, 3.92, 29.75, 4.18, 13.88),
                box(2.25, 12.0, 3.92, 29.75, 12.78, 13.88),
                box(2.25, 20.6, 3.92, 29.75, 21.38, 13.88))),
        RIFLES(Shapes.or(
                box(2.25, 1.78, 5.36, 29.75, 3.34, 13.88),
                box(2.25, 22.6, 9.72, 29.75, 23.44, 13.88)));

        private final VoxelShape[][] parts;

        Design(VoxelShape fixtures) {
            VoxelShape cabinet = Shapes.or(Housing.SHAPE, fixtures);
            parts = new VoxelShape[4][];
            for (int part = 0; part < parts.length; part++) {
                int x = part % 2, y = part / 2;
                VoxelShape cell = Shapes.join(cabinet, Shapes.block().move(x, y, 0), BooleanOp.AND);
                parts[part] = RestaurantKitchenBlock.rotations(cell.move(-x, -y, 0));
            }
        }

        @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }
    }

    private final Design design;

    public PoliceArmoryCabinetBlock(Design design, Properties properties) {
        super(properties);
        this.design = design;
    }

    @Override public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return DecorationSupport.isPlaced(state, level, pos)
                || GymEquipmentBlock.supported(level, pos.below(1 + partIndex(state) / 2), Direction.UP);
    }

    @Override public BlockState updateShape(BlockState state, Direction side, BlockState neighbor,
                                            LevelAccessor level, BlockPos pos, BlockPos otherPos) {
        int part = partIndex(state);
        Direction right = state.getValue(FACING).getClockWise();
        Direction sidePart = part % 2 == 0 ? right : right.getOpposite();
        Direction verticalPart = part < 2 ? Direction.UP : Direction.DOWN;
        int linked = side == sidePart ? part ^ 1 : side == verticalPart ? part ^ 2 : -1;
        if (linked >= 0 && neighbor != stateForPart(state, linked)
                && !isRemovingLinkedStructure(state, level, pos)) return Blocks.AIR.defaultBlockState();
        return super.updateShape(state, side, neighbor, level, pos, otherPos);
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return design.parts[partIndex(state)][RestaurantKitchenBlock.turn(state)];
    }

    //? if >=1.21 {
    public static final MapCodec<PoliceArmoryCabinetBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            StringRepresentable.fromEnum(Design::values).fieldOf("design").forGetter((PoliceArmoryCabinetBlock block) -> block.design),
            propertiesCodec()).apply(instance, PoliceArmoryCabinetBlock::new));
    @Override protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
