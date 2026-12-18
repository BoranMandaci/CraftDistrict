package com.craftdistrict.block;

//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
//?}
import net.minecraft.core.BlockPos;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class HospitalLabCountertopBlock extends CashRegisterBlock {
    public enum Design implements StringRepresentable {
        CENTRIFUGE("centrifuge", Shapes.or(box(2.5, 0, 2.45, 13.5, 1.25, 13.55),
                box(1.9, 1.25, 2, 14.1, 7.85, 14), box(2.65, 7.6, 7, 13.35, 15.35, 13.4))),
        TUBE_RACK("tube_rack", Shapes.or(box(1.95, 0, 3.8, 14.05, 3.5, 12.2),
                box(3.05, 3.5, 4.65, 12.95, 5.58, 11.35)));

        private final String id;
        private final VoxelShape[] shapes;

        Design(String id, VoxelShape shape) {
            this.id = id;
            this.shapes = RestaurantKitchenBlock.rotations(shape);
        }

        @Override
        public String getSerializedName() { return id; }
    }

    private final Design design;

    public HospitalLabCountertopBlock(Design design, Properties properties) {
        super(properties);
        this.design = design;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return design.shapes[RestaurantKitchenBlock.turn(state)];
    }

    //? if >=1.21 {
    public static final MapCodec<HospitalLabCountertopBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            StringRepresentable.fromEnum(Design::values).fieldOf("design").forGetter(block -> block.design),
            propertiesCodec()).apply(instance, HospitalLabCountertopBlock::new));
    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() { return CODEC; }
    //?}
}
