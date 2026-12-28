package com.craftdistrict.client;

import com.craftdistrict.CraftDistrict;
import com.craftdistrict.assembly.AssemblyCatalog;
import com.craftdistrict.block.AssemblyStationBlock;
import com.craftdistrict.block.DiningTableBlock;
import com.craftdistrict.block.FireDispatchDeskBlock;
import com.craftdistrict.block.HoldingCellBedBlock;
import com.craftdistrict.block.HospitalBedBlock;
import com.craftdistrict.block.HospitalEquipmentBlock;
import com.craftdistrict.block.HospitalBedsideCabinetBlock;
import com.craftdistrict.block.MedicalPrivacyCurtainBlock;
import com.craftdistrict.block.HospitalTreatmentTableBlock;
import com.craftdistrict.block.HospitalTreatmentCartBlock;
import com.craftdistrict.block.HospitalWideBlock;
import com.craftdistrict.block.HospitalRadiologyBlock;
import com.craftdistrict.block.HospitalClinicalBlock;
import com.craftdistrict.block.HospitalUtilityBlock;
import com.craftdistrict.block.NurseStationCounterBlock;
import com.craftdistrict.block.HospitalDepartmentSignBlock;
import com.craftdistrict.block.SurgicalTableBlock;
import com.craftdistrict.block.SurgicalCeilingLightBlock;
import com.craftdistrict.block.MedicalImagingDisplayBlock;
import com.craftdistrict.block.ModularDiningTableBlock;
import com.craftdistrict.block.ModularMovingDoorBlock;
import com.craftdistrict.block.MultiBlockDecorationBlock;
import com.craftdistrict.block.OfficeChairBlock;
import com.craftdistrict.block.OfficeGlassDoorBlock;
import com.craftdistrict.block.PoliceHoldingCellDoorBlock;
import com.craftdistrict.block.PoliceArmoryCabinetBlock;
import com.craftdistrict.block.PoliceTabletopWeaponBlock;
import com.craftdistrict.block.RestaurantSeatBlock;
import com.craftdistrict.block.RestaurantServingCartBlock;
import com.craftdistrict.block.SlidingEntranceBlock;
import com.craftdistrict.block.SupermarketSelfCheckoutBlock;
import com.craftdistrict.registry.CraftDistrictBlocks;
import com.craftdistrict.registry.DecorationCollection;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Event-only debris sampling; no particle ticking, world scans, or server changes. */
public final class DecorationBreakParticles {
    private static final int MAX_TARGETED_FRAGMENTS = 12;
    private static final int MAX_OFFICE_CHAIR_FRAGMENTS = 6;
    private static final int MAX_COMPACT_FRAGMENTS = 6;
    private Level lastLevel;
    private Block lastBlock;
    private long lastOrigin;
    private long lastPosition;
    private long lastTick;
    private long nextHitTick = Long.MIN_VALUE;

    public static boolean handles(BlockState state) {
        return CraftDistrict.MOD_ID.equals(BuiltInRegistries.BLOCK.getKey(state.getBlock()).getNamespace())
                && (state.getBlock() instanceof AssemblyStationBlock
                    || AssemblyCatalog.isDecoration(state.getBlock().asItem()));
    }

    public static boolean strongReduction(BlockState state) {
        Block block = state.getBlock();
        return block instanceof DiningTableBlock || block instanceof ModularDiningTableBlock
                || block instanceof RestaurantSeatBlock
                || block instanceof RestaurantServingCartBlock
                || block instanceof com.craftdistrict.block.OfficeFurnitureBlock
                || block instanceof com.craftdistrict.block.OfficeBookshelfBlock
                || block instanceof com.craftdistrict.block.OfficeTurnstileBlock
                || block instanceof com.craftdistrict.block.OfficeBadgeReaderBlock
                || block instanceof com.craftdistrict.block.OfficeCubicleBlock
                || block instanceof com.craftdistrict.block.OfficePropBlock
                || block instanceof com.craftdistrict.block.OfficeSpeakerBlock
                || block instanceof com.craftdistrict.block.OfficePlanterBlock
                || block instanceof com.craftdistrict.block.OfficeConnectedBlock
                || block instanceof com.craftdistrict.block.AcousticDividerBlock
                || block instanceof com.craftdistrict.block.OfficeBoardBlock
                || block instanceof com.craftdistrict.block.OfficeMagazineRackBlock
                || block instanceof com.craftdistrict.block.OfficeKitchenetteCounterBlock
                || block instanceof com.craftdistrict.block.OfficeWallUnitBlock
                || block instanceof com.craftdistrict.block.OfficeGlassPartitionBlock
                || block instanceof OfficeGlassDoorBlock
                || block instanceof AssemblyStationBlock || block instanceof HoldingCellBedBlock
                || block instanceof HospitalBedBlock || block instanceof HospitalEquipmentBlock
                || block instanceof HospitalBedsideCabinetBlock || block instanceof MedicalPrivacyCurtainBlock
                || block instanceof HospitalTreatmentTableBlock || block instanceof HospitalTreatmentCartBlock
                || block instanceof HospitalWideBlock || block instanceof HospitalUtilityBlock
                || block instanceof HospitalRadiologyBlock
                || block instanceof HospitalClinicalBlock || block instanceof HospitalClinicalBlock.Autoclave
                || block instanceof NurseStationCounterBlock || block instanceof HospitalDepartmentSignBlock
                || block instanceof SurgicalTableBlock || block instanceof SurgicalCeilingLightBlock
                || block instanceof MedicalImagingDisplayBlock
                || block instanceof com.craftdistrict.block.PharmacyFixtureBlock
                || block instanceof com.craftdistrict.block.PillCountingStationBlock
                || block instanceof com.craftdistrict.block.PharmacyAccessoryBlock
                || block instanceof com.craftdistrict.block.CasinoMachineBlock
                || block instanceof com.craftdistrict.block.CasinoDecorationBlock
                || block instanceof com.craftdistrict.block.BigSixWheelBlock
                || block instanceof FireDispatchDeskBlock || block instanceof SupermarketSelfCheckoutBlock
                || state.is(CraftDistrictBlocks.Police.BLUE_CHAIR.get())
                || state.is(CraftDistrictBlocks.Restaurant.STAINLESS_STEEL_PREP_TABLE.get())
                || state.is(CraftDistrictBlocks.Restaurant.KITCHEN_SINK_STATION.get())
                || state.is(CraftDistrictBlocks.Restaurant.FOOD_PICKUP_COUNTER.get());
    }

    public static boolean focusedReduction(BlockState state) {
        if (!CraftDistrict.MOD_ID.equals(BuiltInRegistries.BLOCK.getKey(state.getBlock()).getNamespace())) return false;
        var collections = AssemblyCatalog.collectionsFor(state.getBlock().asItem());
        return collections.contains(DecorationCollection.SPORTS) || collections.contains(DecorationCollection.GAME)
                || collections.contains(DecorationCollection.SCHOOL)
                || collections.contains(DecorationCollection.FACTORY)
                || collections.contains(DecorationCollection.MUSIC)
                || state.is(CraftDistrictBlocks.Mall.ESCALATOR.get())
                || state.is(CraftDistrictBlocks.Mall.ESCALATOR_LANDING.get())
                || state.is(CraftDistrictBlocks.Mall.MOVING_WALKWAY.get())
                || state.is(CraftDistrictBlocks.Mall.WALL_TELEVISION_DISPLAY.get())
                || state.is(CraftDistrictBlocks.Mall.GLASS_RAILING.get())
                || state.is(CraftDistrictBlocks.Mall.MALL_SEATING.get())
                || state.getBlock() instanceof com.craftdistrict.block.MallIslandBlock
                || state.is(CraftDistrictBlocks.Mall.BAGGAGE_XRAY_SCANNER.get())
                || state.getBlock() instanceof com.craftdistrict.block.MallDisplayBlock
                || state.getBlock() instanceof com.craftdistrict.block.MallDisplayBlock.RoundRack
                || state.getBlock() instanceof com.craftdistrict.block.MallDisplayBlock.Wide
                || state.getBlock() instanceof com.craftdistrict.block.MallDisplayBlock.Boxes
                || state.getBlock() instanceof com.craftdistrict.block.MassageChairBlock
                || state.getBlock() instanceof PoliceArmoryCabinetBlock
                || state.getBlock() instanceof PoliceTabletopWeaponBlock
                || state.is(CraftDistrictBlocks.Hotel.THREE_BLOCK_ELEVATOR_DOOR.get())
                || state.is(CraftDistrictBlocks.Hotel.MODERN_BATHTUB.get())
                || state.is(CraftDistrictBlocks.Hospital.MORGUE_DRAWER.get())
                || state.is(CraftDistrictBlocks.Hospital.AUTOPSY_TABLE.get())
                || state.is(CraftDistrictBlocks.Hospital.BENCHTOP_CENTRIFUGE.get())
                || state.is(CraftDistrictBlocks.Hospital.SAMPLE_TUBE_RACK.get())
                || state.is(CraftDistrictBlocks.Hospital.SAMPLE_REFRIGERATOR.get())
                || state.is(CraftDistrictBlocks.Restaurant.CAFE_MENU_SCREEN.get())
                || state.is(CraftDistrictBlocks.Bank.ATM_MACHINE.get())
                || state.is(CraftDistrictBlocks.Bank.LOGO_SIGN.get())
                || state.is(CraftDistrictBlocks.Bank.TELLER_COUNTER.get())
                || state.is(CraftDistrictBlocks.Bank.TELLER_SECURITY_GLASS.get())
                || state.is(CraftDistrictBlocks.Bank.COMPUTER_WORKSTATION.get())
                || state.is(CraftDistrictBlocks.Bank.CASH_TRANSPORT_TROLLEY.get())
                || state.is(CraftDistrictBlocks.Bank.KEY_RACK.get())
                || state.is(CraftDistrictBlocks.Bank.CONSULTATION_DESK.get())
                || state.is(CraftDistrictBlocks.Bank.DOCUMENT_CABINET.get())
                || state.is(CraftDistrictBlocks.Casino.CHIP_PLAQUES.get())
                || state.is(CraftDistrictBlocks.Casino.SCATTERED_CHIPS.get())
                || state.is(CraftDistrictBlocks.Casino.CHIP_PILE.get())
                || state.is(CraftDistrictBlocks.Casino.SMALL_CHANDELIER.get())
                || state.is(CraftDistrictBlocks.Casino.RING_CHANDELIER.get())
                || state.is(CraftDistrictBlocks.Casino.GRAND_CHANDELIER.get());
    }

    public boolean allowHit(long tick) {
        if (tick < nextHitTick) return false;
        nextHitTick = tick + 3;
        return true;
    }

    private static boolean hotelReduction(BlockState state) {
        return state.is(CraftDistrictBlocks.Hotel.WRITING_DESK.get())
                || state.is(CraftDistrictBlocks.Hotel.MINI_FRIDGE.get())
                || state.is(CraftDistrictBlocks.Hotel.MASSAGE_TABLE.get())
                || state.is(CraftDistrictBlocks.Hotel.SWIMMING_POOL_LADDER.get())
                || state.is(CraftDistrictBlocks.Hotel.SUN_LOUNGER.get())
                || state.is(CraftDistrictBlocks.Hotel.LAUNDRY_BASKET.get())
                || state.is(CraftDistrictBlocks.Hotel.HAND_DRYER.get())
                || state.is(CraftDistrictBlocks.Hotel.URINAL.get())
                || state.is(CraftDistrictBlocks.Hotel.RESTROOM_TRASH_BIN.get())
                || state.is(CraftDistrictBlocks.Hotel.PUBLIC_SINK_COUNTER.get())
                || state.is(CraftDistrictBlocks.Hotel.HEATED_TOWEL_RACK.get())
                || state.is(CraftDistrictBlocks.Hotel.SHOWER_BASE.get())
                || state.is(CraftDistrictBlocks.Hotel.SHOWER_BASE_PLAIN.get())
                || state.is(CraftDistrictBlocks.Hotel.VANITY_SINK.get());
    }

    /** Partner-removal effects share an origin; repeated breaks at the same position remain valid. */
    public boolean duplicate(Level level, long tick, BlockState state, BlockPos pos) {
        long origin = origin(state, pos).asLong();
        long age = tick - lastTick;
        if (lastLevel == level && lastBlock == state.getBlock() && lastOrigin == origin
                && lastPosition != pos.asLong() && age >= 0 && age <= 2
                // Partner effects can arrive before the client sees the structure removal.
                && (lastBlock instanceof SlidingEntranceBlock
                    || (lastBlock instanceof MultiBlockDecorationBlock || state.is(CraftDistrictBlocks.School.CLASSROOM_DOOR.get()))
                        && focusedReduction(state)
                    || !level.getBlockState(BlockPos.of(lastPosition)).is(lastBlock))) return true;
        lastLevel = level;
        lastBlock = state.getBlock();
        lastOrigin = origin;
        lastPosition = pos.asLong();
        lastTick = tick;
        return false;
    }

    private static BlockPos origin(BlockState state, BlockPos pos) {
        if (state.getBlock() instanceof MultiBlockDecorationBlock block) return block.structureOrigin(state, pos);
        if (state.getBlock() instanceof HoldingCellBedBlock) {
            if (state.getValue(HoldingCellBedBlock.LEGACY_LAYOUT)) return state.getValue(HoldingCellBedBlock.PRIMARY)
                    ? pos : pos.relative(state.getValue(BedBlock.FACING).getCounterClockWise());
            return state.getValue(BedBlock.PART) == BedPart.HEAD
                    ? pos.relative(state.getValue(BedBlock.FACING).getOpposite()) : pos;
        }
        if (state.getBlock() instanceof HospitalBedBlock) return state.getValue(BedBlock.PART) == BedPart.HEAD
                ? pos.relative(state.getValue(BedBlock.FACING).getOpposite()) : pos;
        if ((state.getBlock() instanceof PoliceHoldingCellDoorBlock || state.getBlock() instanceof OfficeGlassDoorBlock
                || state.getBlock() instanceof SlidingEntranceBlock || state.is(CraftDistrictBlocks.School.CLASSROOM_DOOR.get()))
                && state.getValue(BlockStateProperties.DOUBLE_BLOCK_HALF) == DoubleBlockHalf.UPPER) return pos.below();
        return pos;
    }

    @FunctionalInterface
    public interface FragmentConsumer {
        void accept(double x, double y, double z, double vx, double vy, double vz);
    }

    public static void sample(VoxelShape shape, FragmentConsumer output) {
        shape.forAllBoxes(new Grid(output));
    }

    public static void sample(BlockState state, VoxelShape shape, FragmentConsumer output) {
        Block block = state.getBlock();
        boolean compact = block instanceof SlidingEntranceBlock || block instanceof ModularMovingDoorBlock || hotelReduction(state);
        boolean focused = focusedReduction(state);
        if (!focused && !compact && !strongReduction(state)) {
            sample(shape, output);
            return;
        }
        Grid grid = new Grid(output);
        grid.countOnly = true;
        shape.forAllBoxes(grid);
        if (grid.candidates == 0) return;
        // Assembly Station previously used the full vanilla burst. Other targets
        // already used the one-in-three sampler; reduce that count by about 80%.
        int previous = block instanceof AssemblyStationBlock ? grid.vanillaCandidates : grid.candidates;
        int maximum = compact ? MAX_COMPACT_FRAGMENTS
                : block instanceof OfficeChairBlock ? MAX_OFFICE_CHAIR_FRAGMENTS : MAX_TARGETED_FRAGMENTS;
        int minimum = 3;
        if (focused) {
            var bounds = shape.bounds();
            double width = Math.min(1, bounds.getXsize());
            double height = Math.min(1, bounds.getYsize());
            double depth = Math.min(1, bounds.getZsize());
            maximum = 1 + Mth.ceil(2 * (width * height + width * depth + height * depth));
            minimum = 1;
        }
        grid.limit = Math.min(grid.candidates, Math.min(maximum, Math.max(minimum, (previous + 4) / 5)));
        grid.accumulator = grid.candidates / 2;
        grid.countOnly = false;
        grid.rowPhase = 0;
        shape.forAllBoxes(grid);
    }

    private static final class Grid implements Shapes.DoubleLineConsumer {
        private final FragmentConsumer output;
        private int rowPhase;
        private boolean countOnly;
        private int candidates;
        private int vanillaCandidates;
        private int limit = Integer.MAX_VALUE;
        private int accumulator;

        private Grid(FragmentConsumer output) { this.output = output; }

        @Override public void consume(double x, double y, double z, double X, double Y, double Z) {
            double width = Math.min(1, X - x), height = Math.min(1, Y - y), depth = Math.min(1, Z - z);
            int nx = Math.max(2, Mth.ceil(width / .25));
            int ny = Math.max(2, Mth.ceil(height / .25));
            int nz = Math.max(2, Mth.ceil(depth / .25));
            if (countOnly) {
                int rows = nx * ny;
                vanillaCandidates += rows * nz;
                candidates += rows / 3 * nz;
                for (int row = 0; row < rows % 3; row++) {
                    if (rowPhase < nz) candidates += 1 + (nz - 1 - rowPhase) / 3;
                    rowPhase = (rowPhase + 1) % 3;
                }
                return;
            }
            for (int i = 0; i < nx; i++) {
                double fx = (i + .5) / nx;
                for (int j = 0; j < ny; j++) {
                    double fy = (j + .5) / ny;
                    // Rotate the retained Z sample between rows instead of keeping one flat layer.
                    for (int k = rowPhase; k < nz; k += 3) {
                        if (limit < candidates) {
                            accumulator += limit;
                            if (accumulator < candidates) continue;
                            accumulator -= candidates;
                        }
                        double fz = (k + .5) / nz;
                        output.accept(x + fx * width, y + fy * height, z + fz * depth,
                                fx - .5, fy - .5, fz - .5);
                    }
                    rowPhase = (rowPhase + 1) % 3;
                }
            }
        }
    }
}
