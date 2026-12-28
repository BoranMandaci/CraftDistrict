package com.craftdistrict.registry;

import com.craftdistrict.CraftDistrict;
import com.craftdistrict.block.FactoryFixtureBlock;
import com.craftdistrict.block.GlassRailingBlock;
import com.craftdistrict.block.MallSeatingBlock;
import com.craftdistrict.block.MallIslandBlock;
import com.craftdistrict.block.ConveyorEndStopBlock;
import com.craftdistrict.block.DoorbellBlock;
import com.craftdistrict.block.FactoryLineBlock;
import com.craftdistrict.block.IndustrialPipeBlock;
import com.craftdistrict.block.CasinoHangingFixtureBlock;
import com.craftdistrict.block.CasinoTabletopBlock;
import com.craftdistrict.block.HotelSingleElevatorDoorBlock;
import com.craftdistrict.block.HotelTripleElevatorDoorBlock;
import com.craftdistrict.block.SmallCasinoChandelierBlock;
import com.craftdistrict.block.CollectionAccentBlock;
import com.craftdistrict.block.ClassicArcadeBlock;
import com.craftdistrict.block.GamingChairBlock;
import com.craftdistrict.block.DriveThruMenuBoardBlock;
import com.craftdistrict.block.DriveThruSpeakerBlock;
import com.craftdistrict.block.BankAtmBlock;
import com.craftdistrict.block.BankDecorationBlock;
import com.craftdistrict.block.BankFloorFurnitureBlock;
import com.craftdistrict.block.BankLineBlock;
import com.craftdistrict.block.BankSmallDecorationBlock;
import com.craftdistrict.block.CashDrawerBlock;
import com.craftdistrict.block.DocumentCabinetBlock;
import com.craftdistrict.block.PrivacyGlassPartitionBlock;
import com.craftdistrict.block.ReinforcedVaultWallBlock;
import com.craftdistrict.block.WideDecorationBlock;
import com.craftdistrict.block.SchoolBoardBlock;
import com.craftdistrict.block.SchoolBenchBlock;
import com.craftdistrict.block.DrinkingFountainBlock;
import com.craftdistrict.block.ProjectionScreenBlock;
import com.craftdistrict.block.SchoolChairBlock;
import com.craftdistrict.block.ChemicalStorageCabinetBlock;
import com.craftdistrict.block.SchoolFurnitureBlock;
import com.craftdistrict.block.LaboratoryCounterBlock;
import com.craftdistrict.block.LaboratorySinkBlock;
import com.craftdistrict.block.SchoolDisplayBlock;
import com.craftdistrict.block.SolarSystemModelBlock;
import com.craftdistrict.block.SchoolPropBlock;
import com.craftdistrict.block.SchoolStorageBlock;
import com.craftdistrict.block.SchoolWideBlock;
import com.craftdistrict.block.StudentDeskBlock;
import com.craftdistrict.block.NestingShoppingCartBlock;
import com.craftdistrict.block.FastFoodMenuScreenBlock;
import com.craftdistrict.block.MicroscopeBlock;
import com.craftdistrict.block.HospitalLabCountertopBlock;
import com.craftdistrict.block.HospitalAutopsyTableBlock;
import com.craftdistrict.block.HospitalSampleRefrigeratorBlock;
import com.craftdistrict.block.MorgueDrawerBlock;
import com.craftdistrict.block.EmergencyMedicalRackBlock;
import com.craftdistrict.block.StockRackBlock;
import com.craftdistrict.block.TableclothTableBlock;
import com.craftdistrict.block.CasinoMachineBlock;
import com.craftdistrict.block.CasinoDecorationBlock;
import com.craftdistrict.block.CasinoStoolBlock;
import com.craftdistrict.block.CasinoTableBlock;
import com.craftdistrict.block.CasinoSeatBlock;
import com.craftdistrict.block.CasinoCashierCounterBlock;
import com.craftdistrict.block.CasinoInteriorPropBlock;
import com.craftdistrict.block.CasinoChandelierBlock;
import com.craftdistrict.block.CasinoVipDividerBlock;
import com.craftdistrict.block.CasinoVipBoothBlock;
import com.craftdistrict.block.VaultDoorBlock;
import com.craftdistrict.block.CollectionDoorBlock;
import com.craftdistrict.block.SlidingEntranceBlock;
import com.craftdistrict.block.ModularMovingDoorBlock;
import com.craftdistrict.block.BarDoorBlock;
import com.craftdistrict.block.RotaryEntranceBlock;
import com.craftdistrict.block.SecretBookshelfDoorBlock;
import com.craftdistrict.block.VaultStorageBlock;
import com.craftdistrict.block.DepositBoxShelfBlock;
import com.craftdistrict.block.VaultValuablesBlock;
import com.craftdistrict.block.VaultLockboxBlock;
import com.craftdistrict.block.BigSixWheelBlock;
import com.craftdistrict.block.TallDecorationBlock;
import com.craftdistrict.block.WideTallDecorationBlock;
import com.craftdistrict.block.CashRegisterBlock;
import com.craftdistrict.block.DishwasherBlock;
import com.craftdistrict.block.FirstAidCabinetBlock;
import com.craftdistrict.block.DoughPreparationTableBlock;
import com.craftdistrict.block.DoughSheeterBlock;
import com.craftdistrict.block.FlourSacksBlock;
import com.craftdistrict.block.PastryTrayBlock;
import com.craftdistrict.block.BakeryBreadStackBlock;
import com.craftdistrict.block.IndustrialDoughMixerBlock;
import com.craftdistrict.block.BakerySignageBlock;
import com.craftdistrict.block.BakeryTrayRackBlock;
import com.craftdistrict.block.RefrigeratedDisplayBlock;
import com.craftdistrict.block.BakeryWallToolBlock;
import com.craftdistrict.block.BreadSlicerBlock;
import com.craftdistrict.block.PoliceEntranceBlock;
import com.craftdistrict.block.PoliceWaitingBenchBlock;
import com.craftdistrict.block.PoliceWorkroomBlock;
import com.craftdistrict.block.PoliceDispatchBlock;
import com.craftdistrict.block.OfficeChairBlock;
import com.craftdistrict.block.PoliceInvestigationBoardBlock;
import com.craftdistrict.block.PoliceInterrogationBlock;
import com.craftdistrict.block.PoliceFingerprintBlock;
import com.craftdistrict.block.PoliceInterrogationChairBlock;
import com.craftdistrict.block.PoliceSecurityPropBlock;
import com.craftdistrict.block.PoliceSecurityCameraBlock;
import com.craftdistrict.block.PoliceOfficeSecurityBlock;
import com.craftdistrict.block.SecurityScannerBlock;
import com.craftdistrict.block.CommercialExpansionBlock;
import com.craftdistrict.block.QueueBarrierBlock;
import com.craftdistrict.block.RestaurantHostStandBlock;
import com.craftdistrict.block.PoliceHoldingCellDoorBlock;
import com.craftdistrict.block.HoldingCellBedBlock;
import com.craftdistrict.block.HospitalBedBlock;
import com.craftdistrict.block.HospitalWideBlock;
import com.craftdistrict.block.PharmacyFixtureBlock;
import com.craftdistrict.block.DumbbellRackBlock;
import com.craftdistrict.block.FootballGoalNetBlock;
import com.craftdistrict.block.FootballGoalPostBlock;
import com.craftdistrict.block.BasketballHoopBlock;
import com.craftdistrict.block.SportsNetBlock;
import com.craftdistrict.block.SportsPostBlock;
import com.craftdistrict.block.SportsDisplayBlock;
import com.craftdistrict.block.TrampolineBlock;
import com.craftdistrict.block.GymEquipmentBlock;
import com.craftdistrict.block.StadiumSeatBlock;
import com.craftdistrict.block.StadiumAdvertisingBoardBlock;
import com.craftdistrict.block.PlayerLockerBlock;
import com.craftdistrict.block.LockerRoomIslandBlock;
import com.craftdistrict.block.GameFixtureBlock;
import com.craftdistrict.block.GameTableBlock;
import com.craftdistrict.block.BilliardCueRackBlock;
import com.craftdistrict.block.BowlingBallBlock;
import com.craftdistrict.block.MachineSafetyGateBlock;
import com.craftdistrict.block.MetalDrumBlock;
import com.craftdistrict.block.BowlingBallReturnBlock;
import com.craftdistrict.block.BowlingPinsBlock;
import com.craftdistrict.block.BowlingSurfaceBlock;
import com.craftdistrict.block.ArcadePrizeShelfBlock;
import com.craftdistrict.block.DiscoBallBlock;
import com.craftdistrict.block.WhackAMoleBlock;
import com.craftdistrict.block.PunchMachineBlock;
import com.craftdistrict.block.BoardGameShelfBlock;
import com.craftdistrict.block.GymFloorPropBlock;
import com.craftdistrict.block.GymLockersBlock;
import com.craftdistrict.block.GymMachineBlock;
import com.craftdistrict.block.GymMirrorBlock;
import com.craftdistrict.block.KettlebellRackBlock;
import com.craftdistrict.block.HotelReceptionCounterBlock;
import com.craftdistrict.block.HotelBackCabinetBlock;
import com.craftdistrict.block.HotelDecorationBlock;
import com.craftdistrict.block.HotelTallBlock;
import com.craftdistrict.block.HotelLobbySofaBlock;
import com.craftdistrict.block.HotelLobbyArmchairBlock;
import com.craftdistrict.block.HotelCoffeeTableBlock;
import com.craftdistrict.block.HotelLuggageCartBlock;
import com.craftdistrict.block.HotelGuestBedBlock;
import com.craftdistrict.block.HotelHeadboardBlock;
import com.craftdistrict.block.HotelBedsideCabinetBlock;
import com.craftdistrict.block.HotelRoomLightBlock;
import com.craftdistrict.block.HotelRoomSeatBlock;
import com.craftdistrict.block.HotelFootBenchBlock;
import com.craftdistrict.block.HotelWritingDeskBlock;
import com.craftdistrict.block.HotelWardrobeBlock;
import com.craftdistrict.block.HotelAccessoryBlock;
import com.craftdistrict.block.HotelAirConditionerBlock;
import com.craftdistrict.block.HotelMediaBlock;
import com.craftdistrict.block.HotelRoomApplianceBlock;
import com.craftdistrict.block.HotelCurtainsBlock;
import com.craftdistrict.block.HotelFullLengthMirrorBlock;
import com.craftdistrict.block.HotelRoomRugBlock;
import com.craftdistrict.block.HotelBathroomAccessoryBlock;
import com.craftdistrict.block.HotelVanitySinkBlock;
import com.craftdistrict.block.HotelBathtubBlock;
import com.craftdistrict.block.ModernBathtubBlock;
import com.craftdistrict.block.HotelShowerEnclosureBlock;
import com.craftdistrict.block.HotelBathrobeHookBlock;
import com.craftdistrict.block.HotelVanityMirrorBlock;
import com.craftdistrict.block.HotelBathroomBinBlock;
import com.craftdistrict.item.VanityArrangementBlockItem;
import com.craftdistrict.item.ShowerFixtureBlockItem;
import com.craftdistrict.item.ShoppingCartBlockItem;
import com.craftdistrict.item.EscalatorBlockItem;
import com.craftdistrict.item.EscalatorLandingBlockItem;
import com.craftdistrict.block.EscalatorBlock;
import com.craftdistrict.block.EscalatorLandingBlock;
import com.craftdistrict.block.MallDisplayBlock;
import com.craftdistrict.block.MusicInstrumentBlock;
import com.craftdistrict.block.MovingWalkwayBlock;
import com.craftdistrict.block.WallTelevisionDisplayBlock;
import com.craftdistrict.block.MassageChairBlock;
import com.craftdistrict.block.BaggageScannerBlock;
import com.craftdistrict.block.HotelFixedShowerPanelBlock;
import com.craftdistrict.block.HotelShowerFixtureBlock;
import com.craftdistrict.block.HotelShowerFloorBlock;
import com.craftdistrict.block.HotelToiletBlock;
import com.craftdistrict.block.HotelRoomDoorBlock;
import com.craftdistrict.block.HotelCorridorWallBlock;
import com.craftdistrict.block.HotelElevatorDoorsBlock;
import com.craftdistrict.block.HotelServiceBlock;
import com.craftdistrict.block.HotelCleaningCabinetBlock;
import com.craftdistrict.block.IroningBoardBlock;
import com.craftdistrict.block.HotelJacuzziBlock;
import com.craftdistrict.block.HotelRestroomBlock;
import com.craftdistrict.block.HotelPoolFixtureBlock;
import com.craftdistrict.block.PoolsideShowerBlock;
import com.craftdistrict.block.PoolOverflowDrainBlock;
import com.craftdistrict.block.SwimmingPoolLadderBlock;
import com.craftdistrict.block.HotelSunLoungerBlock;
import com.craftdistrict.block.RestroomSpaWideBlock;
import com.craftdistrict.block.RestroomSpaModuleBlock;
import com.craftdistrict.block.RestroomSpaDecorationBlock;
import com.craftdistrict.block.SaunaBenchBlock;
import com.craftdistrict.block.RoomNumberPlaqueBlock;
import com.craftdistrict.block.PharmacyGlassDisplayBlock;
import com.craftdistrict.block.PharmacyCabinetBlock;
import com.craftdistrict.block.PillCountingStationBlock;
import com.craftdistrict.block.PharmacyAccessoryBlock;
import com.craftdistrict.block.PharmacyKioskBlock;
import com.craftdistrict.block.HospitalRadiologyBlock;
import com.craftdistrict.block.HospitalClinicalBlock;
import com.craftdistrict.block.HospitalUtilityBlock;
import com.craftdistrict.block.OverbedTableBlock;
import com.craftdistrict.block.HospitalEquipmentBlock;
import com.craftdistrict.block.MedicalSupplyCabinetBlock;
import com.craftdistrict.block.SterileEquipmentCabinetBlock;
import com.craftdistrict.block.HospitalBedsideCabinetBlock;
import com.craftdistrict.block.MedicalPrivacyCurtainBlock;
import com.craftdistrict.block.HospitalWheelchairBlock;
import com.craftdistrict.block.HospitalTreatmentTableBlock;
import com.craftdistrict.block.HospitalTreatmentCartBlock;
import com.craftdistrict.block.NurseStationCounterBlock;
import com.craftdistrict.block.HospitalDepartmentSignBlock;
import com.craftdistrict.block.SurgicalTableBlock;
import com.craftdistrict.block.SurgicalCeilingLightBlock;
import com.craftdistrict.block.MedicalImagingDisplayBlock;
import com.craftdistrict.block.PoliceDetentionStructureBlock;
import com.craftdistrict.block.PoliceDetentionPropBlock;
import com.craftdistrict.block.OneWayGlassBlock;
import com.craftdistrict.block.PoliceArmoryRackBlock;
import com.craftdistrict.block.PoliceArmoryPropBlock;
import com.craftdistrict.block.PoliceArmoryCabinetBlock;
import com.craftdistrict.block.PoliceTabletopWeaponBlock;
import com.craftdistrict.block.FireStationBlock;
import com.craftdistrict.block.FireExtinguisherBlock;
import com.craftdistrict.block.FireRescuePropBlock;
import com.craftdistrict.block.FireRescueRackBlock;
import com.craftdistrict.block.RescueStretcherBlock;
import com.craftdistrict.block.FireDepartmentSignBlock;
import com.craftdistrict.block.FireAlarmControlPanelBlock;
import com.craftdistrict.block.FireStationPoleBlock;
import com.craftdistrict.block.FireDispatchDeskBlock;
import com.craftdistrict.block.FireWallFixtureBlock;
import com.craftdistrict.block.FireIncidentBoardBlock;
import com.craftdistrict.block.FireLockerBenchBlock;
import com.craftdistrict.block.SupermarketDecorationBlock;
import com.craftdistrict.block.SupermarketGondolaBlock;
import com.craftdistrict.block.SupermarketColdBlock;
import com.craftdistrict.block.SupermarketDairyBlock;
import com.craftdistrict.block.SupermarketCheckoutBlock;
import com.craftdistrict.block.SupermarketShoppingPropBlock;
import com.craftdistrict.block.SupermarketShoppingCartBlock;
import com.craftdistrict.block.SupermarketSelfCheckoutBlock;
import com.craftdistrict.block.SupermarketStorePropBlock;
import com.craftdistrict.block.CeilingLightBlock;
import com.craftdistrict.block.SurfaceLightBlock;
import com.craftdistrict.block.ExpansionLightBlock;
import com.craftdistrict.block.MultiMountLightBlock;
import com.craftdistrict.block.TallLightBlock;
import com.craftdistrict.block.ConnectedLightBlock;
import com.craftdistrict.block.HangingStringLightsBlock;
import com.craftdistrict.block.UnderCabinetLightBlock;
import com.craftdistrict.block.WallLightBlock;
import com.craftdistrict.block.FluorescentLightBlock;
import com.craftdistrict.block.ExitSignBlock;
import com.craftdistrict.block.ModularLedPanelBlock;
import com.craftdistrict.block.PullDownFireAlarmBlock;
import com.craftdistrict.block.EvidenceStorageRackBlock;
import com.craftdistrict.block.AdministrativeDeskBlock;
import com.craftdistrict.block.IceMerchandiserBlock;
import com.craftdistrict.block.WantedPostersBlock;
import com.craftdistrict.block.TrackLightBlock;
import com.craftdistrict.block.FloorLightBlock;
import com.craftdistrict.block.OpenSignBlock;
import com.craftdistrict.block.DiningTableBlock;
import com.craftdistrict.block.ModularDiningTableBlock;
import com.craftdistrict.block.RestaurantSeatBlock;
import com.craftdistrict.block.ConnectedRestaurantSeatBlock;
import com.craftdistrict.block.RestaurantKitchenBlock;
import com.craftdistrict.block.KitchenExhaustHoodBlock;
import com.craftdistrict.block.KitchenExhaustDuctBlock;
import com.craftdistrict.block.RestaurantServiceCounterBlock;
import com.craftdistrict.block.RestaurantServicePropBlock;
import com.craftdistrict.block.RestaurantServiceWallBlock;
import com.craftdistrict.block.RestaurantServingCartBlock;
import com.craftdistrict.block.RestaurantStorageCabinetBlock;
import com.craftdistrict.block.RestaurantStoragePropBlock;
import com.craftdistrict.block.RestaurantStorageWallBlock;
import com.craftdistrict.block.CommercialPizzaOvenBlock;
import com.craftdistrict.block.KitchenTrashBinBlock;
import com.craftdistrict.block.KitchenOrderDisplayBlock;
import com.craftdistrict.block.StainlessSteelPrepTableBlock;
import com.craftdistrict.block.AssemblyStationBlock;
import com.craftdistrict.block.OfficeFurnitureBlock;
import com.craftdistrict.block.OfficeKitchenetteCounterBlock;
import com.craftdistrict.block.OfficeWallUnitBlock;
import com.craftdistrict.block.OfficeGlassPartitionBlock;
import com.craftdistrict.block.OfficeGlassDoorBlock;
import com.craftdistrict.block.OfficeModularFurnitureBlock;
import com.craftdistrict.block.OfficeTurnstileBlock;
import com.craftdistrict.block.OfficeTurnstileFixtureBlock;
import com.craftdistrict.block.OfficeTurnstileSideBarrierBlock;
import com.craftdistrict.block.OfficeBookshelfBlock;
import com.craftdistrict.block.OfficeBadgeReaderBlock;
import com.craftdistrict.block.OfficeCubicleBlock;
import com.craftdistrict.block.OfficePropBlock;
import com.craftdistrict.block.OfficeConnectedBlock;
import com.craftdistrict.block.ConferenceTableBlock;
import com.craftdistrict.block.AcousticDividerBlock;
import com.craftdistrict.block.OfficeBoardBlock;
import com.craftdistrict.block.OfficeMagazineRackBlock;
import com.craftdistrict.block.OfficeLoungeSofaBlock;
import com.craftdistrict.block.OfficeSpeakerBlock;
import com.craftdistrict.block.OfficePlanterBlock;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BedItem;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.Supplier;

public final class CraftDistrictBlocks {
    private static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(CraftDistrict.MOD_ID, Registries.BLOCK);

    private CraftDistrictBlocks() {
    }

    public static void register() {
        Bakery.initialize();
        Police.initialize();
        FireStation.initialize();
        Supermarket.initialize();
        Lighting.initialize();
        Restaurant.initialize();
        Office.initialize();
        Hospital.initialize();
        Pharmacy.initialize();
        Hotel.initialize();
        Survival.initialize();
        Casino.initialize();
        Doors.initialize();
        Bank.initialize();
        Sports.initialize();
        Game.initialize();
        School.initialize();
        Factory.initialize();
        Mall.initialize();
        Music.initialize();
        BLOCKS.register();
    }

    private static <T extends Block> RegistrySupplier<T> register(String id, Supplier<T> factory) {
        RegistrySupplier<T> block = BLOCKS.register(id, factory);
        CraftDistrictItems.registerBlockItem(id, () -> block.get() instanceof DoorBlock
                ? new DoubleHighBlockItem(block.get(), new Item.Properties())
                : block.get() instanceof HoldingCellBedBlock || block.get() instanceof HospitalBedBlock
                ? new BedItem(block.get(), new Item.Properties())
                : block.get() instanceof HotelVanityMirrorBlock
                    || block.get() instanceof HotelBathroomAccessoryBlock accessory && accessory.isToiletries()
                ? new VanityArrangementBlockItem(block.get(), new Item.Properties())
                : block.get() instanceof HotelShowerFixtureBlock
                    || block.get() instanceof HotelShowerFloorBlock
                ? new ShowerFixtureBlockItem(block.get(), new Item.Properties())
                : block.get() instanceof NestingShoppingCartBlock
                ? new ShoppingCartBlockItem(block.get(), new Item.Properties())
                : block.get() instanceof EscalatorBlock
                ? new EscalatorBlockItem(block.get(), new Item.Properties())
                : block.get() instanceof EscalatorLandingBlock
                ? new EscalatorLandingBlockItem(block.get(), new Item.Properties())
                : new BlockItem(block.get(), new Item.Properties()));
        return block;
    }

    public static final class Music {
        public static final RegistrySupplier<MusicInstrumentBlock> GRAND_PIANO = register("grand_piano",
                () -> new MusicInstrumentBlock(MusicInstrumentBlock.Design.GRAND_PIANO, fixture(SoundType.WOOD)));
        public static final RegistrySupplier<MusicInstrumentBlock.Upright> UPRIGHT_PIANO = register("upright_piano",
                () -> new MusicInstrumentBlock.Upright(fixture(SoundType.WOOD)));
        public static final RegistrySupplier<MusicInstrumentBlock.Bench> PIANO_BENCH = register("piano_bench",
                () -> new MusicInstrumentBlock.Bench(fixture(SoundType.WOOL)));
        public static final RegistrySupplier<MusicInstrumentBlock.DrumKit> DRUM_KIT = register("drum_kit",
                () -> new MusicInstrumentBlock.DrumKit(fixture(SoundType.METAL)));
        public static final RegistrySupplier<MusicInstrumentBlock.Guitar> ELECTRIC_GUITAR = register("electric_guitar",
                () -> new MusicInstrumentBlock.Guitar(fixture(SoundType.WOOD)));
        public static final RegistrySupplier<MusicInstrumentBlock.Guitar> ACOUSTIC_GUITAR = register("acoustic_guitar",
                () -> new MusicInstrumentBlock.Guitar(fixture(SoundType.WOOD)));

        private static BlockBehaviour.Properties fixture(SoundType sound) {
            return BlockBehaviour.Properties.of().sound(sound).strength(1.4F).noOcclusion().pushReaction(PushReaction.BLOCK);
        }

        private static void initialize() { }
    }

    public static final class Mall {
        public static final RegistrySupplier<EscalatorBlock> ESCALATOR = register("escalator",
                () -> new EscalatorBlock(BlockBehaviour.Properties.of().sound(SoundType.METAL)
                        .strength(2).noOcclusion().pushReaction(PushReaction.BLOCK)));
        public static final RegistrySupplier<EscalatorLandingBlock> ESCALATOR_LANDING = register("escalator_landing",
                () -> new EscalatorLandingBlock(BlockBehaviour.Properties.of().sound(SoundType.METAL)
                        .strength(2).noOcclusion().pushReaction(PushReaction.BLOCK)));
        public static final RegistrySupplier<BaggageScannerBlock> BAGGAGE_XRAY_SCANNER = register("baggage_xray_scanner",
                () -> new BaggageScannerBlock(BlockBehaviour.Properties.of().sound(SoundType.METAL)
                        .strength(2).noOcclusion().pushReaction(PushReaction.BLOCK)));
        public static final RegistrySupplier<MassageChairBlock> MASSAGE_CHAIR = register("massage_chair",
                () -> new MassageChairBlock(fixture(SoundType.WOOL)));
        public static final RegistrySupplier<MallDisplayBlock.Wide> CLOTHING_RACK = register("clothing_rack",
                () -> new MallDisplayBlock.Wide(MallDisplayBlock.Wide.Design.CLOTHING_RACK, fixture(SoundType.METAL)));
        public static final RegistrySupplier<MallDisplayBlock.RoundRack> ROUND_CLOTHING_RACK = register("round_clothing_rack",
                () -> new MallDisplayBlock.RoundRack(fixture(SoundType.METAL)));
        public static final RegistrySupplier<MallDisplayBlock.Wide> FOLDED_CLOTHES_DISPLAY = register("folded_clothes_display",
                () -> new MallDisplayBlock.Wide(MallDisplayBlock.Wide.Design.FOLDED_CLOTHES, fixture(SoundType.WOOD)));
        public static final RegistrySupplier<MallDisplayBlock> DISPLAY_MANNEQUIN = register("display_mannequin",
                () -> new MallDisplayBlock(MallDisplayBlock.Design.MANNEQUIN, fixture(SoundType.WOOL)));
        public static final RegistrySupplier<MallDisplayBlock.Wide> SHOE_DISPLAY = register("shoe_display",
                () -> new MallDisplayBlock.Wide(MallDisplayBlock.Wide.Design.SHOES, fixture(SoundType.WOOD)));
        public static final RegistrySupplier<MallDisplayBlock.Wide> HANDBAG_DISPLAY = register("handbag_display",
                () -> new MallDisplayBlock.Wide(MallDisplayBlock.Wide.Design.HANDBAGS, fixture(SoundType.WOOD)));
        public static final RegistrySupplier<MallDisplayBlock> FITTING_ROOM_MIRROR = register("fitting_room_mirror",
                () -> new MallDisplayBlock(MallDisplayBlock.Design.MIRROR, fixture(SoundType.GLASS)));
        public static final RegistrySupplier<MallDisplayBlock.Wide> PHONE_DISPLAY_TABLE = register("phone_display_table",
                () -> new MallDisplayBlock.Wide(MallDisplayBlock.Wide.Design.PHONES, fixture(SoundType.WOOD)));
        public static final RegistrySupplier<MallDisplayBlock.Wide> LAPTOP_DISPLAY_TABLE = register("laptop_display_table",
                () -> new MallDisplayBlock.Wide(MallDisplayBlock.Wide.Design.LAPTOPS, fixture(SoundType.WOOD)));
        public static final RegistrySupplier<MallDisplayBlock> HEADPHONE_DISPLAY = register("headphone_display",
                () -> new MallDisplayBlock(MallDisplayBlock.Design.HEADPHONES, fixture(SoundType.WOOD)));
        public static final RegistrySupplier<MallDisplayBlock.Boxes> ELECTRONICS_BOXES = register("electronics_boxes",
                () -> new MallDisplayBlock.Boxes(BlockBehaviour.Properties.of().sound(SoundType.WOOL).strength(.6F).noOcclusion()));
        public static final RegistrySupplier<MallDisplayBlock> WATCH_DISPLAY = register("watch_display",
                () -> new MallDisplayBlock(MallDisplayBlock.Design.WATCHES, fixture(SoundType.METAL)));
        public static final RegistrySupplier<MallDisplayBlock.Wide> COSMETICS_SHELF = register("cosmetics_shelf",
                () -> new MallDisplayBlock.Wide(MallDisplayBlock.Wide.Design.SHELF, fixture(SoundType.WOOD)));
        public static final RegistrySupplier<MallDisplayBlock> EYEWEAR_DISPLAY = register("eyewear_display",
                () -> new MallDisplayBlock(MallDisplayBlock.Design.EYEWEAR, fixture(SoundType.METAL)));
        public static final RegistrySupplier<MallDisplayBlock.Wide> TOY_STORE_SHELF = register("toy_store_shelf",
                () -> new MallDisplayBlock.Wide(MallDisplayBlock.Wide.Design.SHELF, fixture(SoundType.WOOD)));
        public static final RegistrySupplier<MallDisplayBlock.Wide> TOY_STORE_SHELF_2 = register("toy_store_shelf_2",
                () -> new MallDisplayBlock.Wide(MallDisplayBlock.Wide.Design.SHELF, fixture(SoundType.WOOD)));
        public static final RegistrySupplier<MallDisplayBlock.Wide> KEYBOARD_MOUSE_DISPLAY = register("keyboard_mouse_display",
                () -> new MallDisplayBlock.Wide(MallDisplayBlock.Wide.Design.KEYBOARDS, fixture(SoundType.WOOD)));
        public static final RegistrySupplier<MallDisplayBlock.Wide> JEWELRY_DISPLAY = register("jewelry_display",
                () -> new MallDisplayBlock.Wide(MallDisplayBlock.Wide.Design.JEWELRY, fixture(SoundType.GLASS)));
        public static final RegistrySupplier<MallDisplayBlock.Wide> BOOK_DISPLAY = register("book_display",
                () -> new MallDisplayBlock.Wide(MallDisplayBlock.Wide.Design.BOOKS, fixture(SoundType.WOOD)));
        public static final RegistrySupplier<MallDisplayBlock.Wide> SPORTS_EQUIPMENT_SHELF = register("sports_equipment_shelf",
                () -> new MallDisplayBlock.Wide(MallDisplayBlock.Wide.Design.SPORTS, fixture(SoundType.METAL)));
        public static final RegistrySupplier<MallDisplayBlock.Wide> TELEVISION_DISPLAY = register("television_display",
                () -> new MallDisplayBlock.Wide(MallDisplayBlock.Wide.Design.TELEVISIONS, fixture(SoundType.WOOD)));
        public static final RegistrySupplier<MallDisplayBlock.Wide> BALL_RACK = register("ball_rack",
                () -> new MallDisplayBlock.Wide(MallDisplayBlock.Wide.Design.BALLS, fixture(SoundType.METAL)));
        public static final RegistrySupplier<WallTelevisionDisplayBlock> WALL_TELEVISION_DISPLAY = register("wall_television_display",
                () -> new WallTelevisionDisplayBlock(fixture(SoundType.METAL)));
        public static final RegistrySupplier<MovingWalkwayBlock> MOVING_WALKWAY = register("moving_walkway",
                () -> new MovingWalkwayBlock(BlockBehaviour.Properties.of().sound(SoundType.METAL)
                        .strength(2).noOcclusion().pushReaction(PushReaction.BLOCK)));

        public static final RegistrySupplier<MallDisplayBlock.Wide> LUGGAGE_DISPLAY = register("luggage_display",
                () -> new MallDisplayBlock.Wide(MallDisplayBlock.Wide.Design.LUGGAGE, fixture(SoundType.WOOD)));
        public static final RegistrySupplier<MallDisplayBlock.Wide> CAMERA_DISPLAY = register("camera_display",
                () -> new MallDisplayBlock.Wide(MallDisplayBlock.Wide.Design.CAMERAS, fixture(SoundType.WOOD)));
        public static final RegistrySupplier<MallDisplayBlock.Wide> GAMING_CONSOLE_DISPLAY = register("gaming_console_display",
                () -> new MallDisplayBlock.Wide(MallDisplayBlock.Wide.Design.CONSOLES, fixture(SoundType.WOOD)));
        public static final RegistrySupplier<MallDisplayBlock.Wide> VIDEO_GAME_SHELF = register("video_game_shelf",
                () -> new MallDisplayBlock.Wide(MallDisplayBlock.Wide.Design.VIDEO_GAMES, fixture(SoundType.METAL)));
        public static final RegistrySupplier<MallDisplayBlock.Wide> HAT_DISPLAY = register("hat_display",
                () -> new MallDisplayBlock.Wide(MallDisplayBlock.Wide.Design.HATS, fixture(SoundType.METAL)));
        public static final RegistrySupplier<MallDisplayBlock.Wide> TIE_DISPLAY = register("tie_display",
                () -> new MallDisplayBlock.Wide(MallDisplayBlock.Wide.Design.TIES, fixture(SoundType.WOOD)));
        public static final RegistrySupplier<MallDisplayBlock.Wide> HOME_TEXTILE_SHELF = register("home_textile_shelf",
                () -> new MallDisplayBlock.Wide(MallDisplayBlock.Wide.Design.HOME_TEXTILES, fixture(SoundType.WOOD)));
        public static final RegistrySupplier<MallDisplayBlock.Wide> GIFT_SHOP_SHELF = register("gift_shop_shelf",
                () -> new MallDisplayBlock.Wide(MallDisplayBlock.Wide.Design.GIFTS, fixture(SoundType.WOOD)));
        public static final RegistrySupplier<GlassRailingBlock> GLASS_RAILING = register("glass_railing",
                () -> new GlassRailingBlock(fixture(SoundType.GLASS)));
        public static final RegistrySupplier<MallSeatingBlock> MALL_SEATING = register("mall_seating",
                () -> new MallSeatingBlock(fixture(SoundType.WOOD)));
        public static final RegistrySupplier<MallDisplayBlock.PhotoBooth> PHOTO_BOOTH = register("photo_booth",
                () -> new MallDisplayBlock.PhotoBooth(fixture(SoundType.METAL)));
        public static final RegistrySupplier<MallIslandBlock.Seat> MALL_ISLAND_SEATING = register("mall_island_seating",
                () -> new MallIslandBlock.Seat(fixture(SoundType.WOOD)));
        public static final RegistrySupplier<MallIslandBlock.Planter> MALL_ISLAND_PLANTER = register("mall_island_planter",
                () -> new MallIslandBlock.Planter(fixture(SoundType.WOOD)));

        private static BlockBehaviour.Properties fixture(SoundType sound) {
            return BlockBehaviour.Properties.of().sound(sound).strength(1.4F).noOcclusion().pushReaction(PushReaction.BLOCK);
        }

        private static void initialize() { }
    }

    public static final class Factory {
        public static final RegistrySupplier<FactoryLineBlock> BELT_CONVEYOR =
                line("belt_conveyor", FactoryLineBlock.Design.BELT);
        public static final RegistrySupplier<FactoryLineBlock> ROLLER_CONVEYOR =
                line("roller_conveyor", FactoryLineBlock.Design.ROLLER);
        public static final RegistrySupplier<FactoryFixtureBlock> HYDRAULIC_PRESS =
                fixture("hydraulic_press", FactoryFixtureBlock.Design.PRESS);
        public static final RegistrySupplier<FactoryFixtureBlock> INDUSTRIAL_ROBOT_ARM =
                fixture("industrial_robot_arm", FactoryFixtureBlock.Design.ROBOT);
        public static final RegistrySupplier<FactoryFixtureBlock> INDUSTRIAL_CONTROL_PANEL =
                fixture("industrial_control_panel", FactoryFixtureBlock.Design.CONSOLE);
        public static final RegistrySupplier<FactoryFixtureBlock> STACKABLE_PARTS_BIN =
                fixture("stackable_parts_bin", FactoryFixtureBlock.Design.BIN);
        public static final RegistrySupplier<FactoryLineBlock> MACHINE_SAFETY_FENCE =
                line("machine_safety_fence", FactoryLineBlock.Design.FENCE);
        public static final RegistrySupplier<IndustrialPipeBlock> INDUSTRIAL_PIPE =
                register("industrial_pipe", () -> new IndustrialPipeBlock(metal()));
        public static final RegistrySupplier<IndustrialPipeBlock.Fitting> HANDWHEEL_VALVE =
                register("handwheel_valve", () -> new IndustrialPipeBlock.Fitting(metal()));
        public static final RegistrySupplier<IndustrialPipeBlock.Gauge> PRESSURE_GAUGE =
                register("pressure_gauge", () -> new IndustrialPipeBlock.Gauge(metal()));
        public static final RegistrySupplier<FactoryFixtureBlock> INDUSTRIAL_PUMP =
                fixture("industrial_pump", FactoryFixtureBlock.Design.PUMP);
        public static final RegistrySupplier<FactoryFixtureBlock> AIR_COMPRESSOR =
                fixture("air_compressor", FactoryFixtureBlock.Design.COMPRESSOR);
        public static final RegistrySupplier<FactoryFixtureBlock> VERTICAL_TANK =
                fixture("vertical_tank", FactoryFixtureBlock.Design.TANK);
        public static final RegistrySupplier<FactoryFixtureBlock> ELECTRICAL_PANEL =
                fixture("electrical_panel", FactoryFixtureBlock.Design.ELECTRICAL_PANEL);
        public static final RegistrySupplier<ModularMovingDoorBlock> INDUSTRIAL_ROLLER_SHUTTER =
                register("industrial_roller_shutter", () -> new ModularMovingDoorBlock(ModularMovingDoorBlock.Design.ROLLER_SHUTTER,
                        metal().pushReaction(PushReaction.BLOCK)));
        public static final RegistrySupplier<FactoryFixtureBlock> PALLET_JACK = fixture("pallet_jack", FactoryFixtureBlock.Design.PALLET_JACK);
        public static final RegistrySupplier<FactoryFixtureBlock> FORKLIFT = fixture("forklift", FactoryFixtureBlock.Design.FORKLIFT);
        public static final RegistrySupplier<FactoryFixtureBlock> PACKING_STATION = fixture("packing_station", FactoryFixtureBlock.Design.PACKING_STATION);
        public static final RegistrySupplier<ConveyorEndStopBlock> CONVEYOR_END_STOP = register("conveyor_end_stop",
                () -> new ConveyorEndStopBlock(metal().pushReaction(PushReaction.BLOCK)));
        public static final RegistrySupplier<MachineSafetyGateBlock> MACHINE_SAFETY_GATE = register("machine_safety_gate",
                () -> new MachineSafetyGateBlock(metal().pushReaction(PushReaction.BLOCK)));
        public static final RegistrySupplier<FactoryFixtureBlock> INDUSTRIAL_MAINTENANCE_BENCH =
                fixture("industrial_maintenance_bench", FactoryFixtureBlock.Design.MAINTENANCE_BENCH);
        public static final RegistrySupplier<MetalDrumBlock> METAL_DRUM = register("metal_drum",
                () -> new MetalDrumBlock(metal().pushReaction(PushReaction.BLOCK)));
        public static final RegistrySupplier<FactoryFixtureBlock> TOOL_CABINET =
                fixture("tool_cabinet", FactoryFixtureBlock.Design.TOOL_CABINET);

        private static RegistrySupplier<FactoryLineBlock> line(String id, FactoryLineBlock.Design design) {
            return register(id, () -> FactoryLineBlock.create(design, metal()));
        }

        private static RegistrySupplier<FactoryFixtureBlock> fixture(String id, FactoryFixtureBlock.Design design) {
            return register(id, () -> FactoryFixtureBlock.create(design, metal().pushReaction(PushReaction.BLOCK)));
        }

        private static BlockBehaviour.Properties metal() {
            return BlockBehaviour.Properties.of().sound(SoundType.METAL).strength(2).noOcclusion();
        }

        private static void initialize() { }
    }

    public static final class Doors {
        public static final RegistrySupplier<CollectionDoorBlock> FIRE_EXIT = door("fire_exit_door", CollectionDoorBlock.Design.FIRE_EXIT);
        public static final RegistrySupplier<CollectionDoorBlock> VENTILATED_UTILITY = door("ventilated_utility_door", CollectionDoorBlock.Design.VENTILATED_UTILITY);
        public static final RegistrySupplier<CollectionDoorBlock> MESH_SECURITY = door("mesh_security_door", CollectionDoorBlock.Design.MESH_SECURITY);
        public static final RegistrySupplier<CollectionDoorBlock> ORNATE_WOODEN = door("ornate_wooden_door", CollectionDoorBlock.Design.ORNATE_WOODEN);
        public static final RegistrySupplier<CollectionDoorBlock> COLD_STORAGE = door("cold_storage_door", CollectionDoorBlock.Design.COLD_STORAGE);
        public static final RegistrySupplier<CollectionDoorBlock> KITCHEN_SERVICE = door("kitchen_service_door", CollectionDoorBlock.Design.KITCHEN_SERVICE);
        public static final RegistrySupplier<CollectionDoorBlock> INDUSTRIAL_RIVETED = door("industrial_riveted_door", CollectionDoorBlock.Design.INDUSTRIAL_RIVETED);
        public static final RegistrySupplier<CollectionDoorBlock> RUSTIC_WOODEN = door("rustic_wooden_door", CollectionDoorBlock.Design.RUSTIC_WOODEN);
        public static final RegistrySupplier<SlidingEntranceBlock> AUTOMATIC_GLASS_SLIDING = register("automatic_glass_sliding_door",
                () -> new SlidingEntranceBlock(SlidingEntranceBlock.Design.GLASS, BlockBehaviour.Properties.of().strength(3).sound(SoundType.METAL).noOcclusion().dynamicShape()));
        public static final RegistrySupplier<SlidingEntranceBlock> HOSPITAL_SLIDING = register("hospital_sliding_door",
                () -> new SlidingEntranceBlock(SlidingEntranceBlock.Design.HOSPITAL, BlockBehaviour.Properties.of().strength(3).sound(SoundType.METAL).noOcclusion().dynamicShape()));
        public static final RegistrySupplier<ModularMovingDoorBlock> INDUSTRIAL_SLIDING = moving("industrial_sliding_door", ModularMovingDoorBlock.Design.INDUSTRIAL);
        public static final RegistrySupplier<ModularMovingDoorBlock> SOLID_GARAGE = moving("solid_garage_door", ModularMovingDoorBlock.Design.SOLID_GARAGE);
        public static final RegistrySupplier<ModularMovingDoorBlock> WINDOWED_GARAGE = moving("windowed_garage_door", ModularMovingDoorBlock.Design.WINDOWED_GARAGE);
        public static final RegistrySupplier<BarDoorBlock> BAR = register("bar_door",
                () -> new BarDoorBlock(BlockBehaviour.Properties.of().strength(2.5F).sound(SoundType.WOOD).noOcclusion().dynamicShape()));
        public static final RegistrySupplier<CollectionDoorBlock> CLASSIC_WHITE_PANEL = door("classic_white_panel_door", CollectionDoorBlock.Design.CLASSIC_WHITE_PANEL);
        public static final RegistrySupplier<CollectionDoorBlock> MODERN_INTERIOR = door("modern_interior_door", CollectionDoorBlock.Design.MODERN_INTERIOR);
        public static final RegistrySupplier<CollectionDoorBlock> CRAFTSMAN_FRONT = door("craftsman_front_door", CollectionDoorBlock.Design.CRAFTSMAN_FRONT);
        public static final RegistrySupplier<DoorbellBlock> DOORBELL = register("doorbell",
                () -> new DoorbellBlock(BlockBehaviour.Properties.of().strength(0.8F).sound(SoundType.METAL)
                        .noOcclusion().noCollission()));
        public static final RegistrySupplier<CollectionDoorBlock> COTTAGE = door("cottage_door", CollectionDoorBlock.Design.COTTAGE);
        public static final RegistrySupplier<CollectionDoorBlock> FRENCH_GLASS = door("french_glass_door", CollectionDoorBlock.Design.FRENCH_GLASS);
        public static final RegistrySupplier<RotaryEntranceBlock> GLASS_REVOLVING = register("glass_revolving_door",
                () -> new RotaryEntranceBlock(BlockBehaviour.Properties.of().strength(4).sound(SoundType.METAL)
                        .pushReaction(net.minecraft.world.level.material.PushReaction.BLOCK).noOcclusion().dynamicShape()));
        public static final RegistrySupplier<SecretBookshelfDoorBlock> SECRET_BOOKSHELF = register("secret_bookshelf_door",
                () -> new SecretBookshelfDoorBlock(BlockBehaviour.Properties.of().strength(1.5F).sound(SoundType.WOOD)
                        .pushReaction(net.minecraft.world.level.material.PushReaction.BLOCK)));
        private static RegistrySupplier<ModularMovingDoorBlock> moving(String id, ModularMovingDoorBlock.Design design) {
            return register(id, () -> new ModularMovingDoorBlock(design, BlockBehaviour.Properties.of().strength(5).sound(SoundType.METAL)
                    .pushReaction(net.minecraft.world.level.material.PushReaction.BLOCK).noOcclusion()));
        }

        private static RegistrySupplier<CollectionDoorBlock> door(String id, CollectionDoorBlock.Design design) {
            boolean wood = design.wooden();
            return register(id, () -> new CollectionDoorBlock(design, BlockBehaviour.Properties.of().strength(wood ? 3 : 5)
                    .sound(wood ? SoundType.WOOD : SoundType.METAL).noOcclusion()));
        }
        private static void initialize() { }
    }

    public static final class Bank {
        public static final RegistrySupplier<BankAtmBlock> ATM_MACHINE = register("atm_machine",
                () -> new BankAtmBlock(metal().strength(3.0F)));
        public static final RegistrySupplier<BankDecorationBlock> LOGO_SIGN = register("bank_logo_sign",
                () -> new BankDecorationBlock(BankDecorationBlock.Design.LOGO_SIGN, metal().strength(1.0F)));
        public static final RegistrySupplier<BankLineBlock> TELLER_COUNTER = register("bank_teller_counter",
                () -> new BankLineBlock(BankLineBlock.Design.COUNTER,
                        BlockBehaviour.Properties.of().strength(2.5F).sound(SoundType.WOOD).noOcclusion()));
        public static final RegistrySupplier<BankLineBlock> TELLER_SECURITY_GLASS = register("teller_security_glass",
                () -> new BankLineBlock(BankLineBlock.Design.SECURITY_GLASS, metal().strength(1.1F).sound(SoundType.GLASS)));
        public static final RegistrySupplier<BankDecorationBlock> COMPUTER_WORKSTATION = register("computer_workstation",
                () -> new BankDecorationBlock.Workstation(metal().strength(1.0F)));
        public static final RegistrySupplier<CashDrawerBlock> CASH_DRAWER = register("cash_drawer",
                () -> new CashDrawerBlock(metal().strength(1.5F)));
        public static final RegistrySupplier<ReinforcedVaultWallBlock> REINFORCED_VAULT_WALL = register("reinforced_vault_wall",
                () -> new ReinforcedVaultWallBlock(BlockBehaviour.Properties.of().strength(4.5F).sound(SoundType.METAL)));
        public static final RegistrySupplier<BankFloorFurnitureBlock> CASH_TRANSPORT_TROLLEY = register("cash_transport_trolley",
                () -> new BankFloorFurnitureBlock(BankFloorFurnitureBlock.Design.CASH_TROLLEY, metal().pushReaction(PushReaction.BLOCK)));
        public static final RegistrySupplier<BankSmallDecorationBlock> COIN_ROLL_TRAY = register("coin_roll_tray",
                () -> new BankSmallDecorationBlock(BankSmallDecorationBlock.Design.COIN_ROLL_TRAY, metal().strength(.8F)));
        public static final RegistrySupplier<BankSmallDecorationBlock> KEY_RACK = register("key_rack",
                () -> new BankSmallDecorationBlock(BankSmallDecorationBlock.Design.KEY_RACK, metal().strength(1F)));
        public static final RegistrySupplier<BankFloorFurnitureBlock> CONSULTATION_DESK = register("bank_consultation_desk",
                () -> new BankFloorFurnitureBlock(BankFloorFurnitureBlock.Design.CONSULTATION_DESK,
                        BlockBehaviour.Properties.of().strength(2.5F).sound(SoundType.WOOD).noOcclusion().pushReaction(PushReaction.BLOCK)));
        public static final RegistrySupplier<PrivacyGlassPartitionBlock> PRIVACY_GLASS_PARTITION = register("privacy_glass_partition",
                () -> new PrivacyGlassPartitionBlock(metal().strength(1.1F).sound(SoundType.GLASS).pushReaction(PushReaction.BLOCK)));
        public static final RegistrySupplier<DocumentCabinetBlock> DOCUMENT_CABINET = register("document_cabinet",
                () -> new DocumentCabinetBlock(metal().strength(2.5F).pushReaction(PushReaction.BLOCK)));

        private static BlockBehaviour.Properties metal() {
            return BlockBehaviour.Properties.of().strength(2.0F).sound(SoundType.METAL).noOcclusion();
        }
        private Bank() { }
        private static void initialize() { }
    }

    public static final class Sports {
        public static final RegistrySupplier<GymEquipmentBlock.Treadmill> TREADMILL =
                register("treadmill", () -> new GymEquipmentBlock.Treadmill(properties().sound(SoundType.METAL)));
        public static final RegistrySupplier<GymEquipmentBlock.ResizedPair> EXERCISE_BIKE =
                register("exercise_bike", () -> new GymEquipmentBlock.ResizedPair(GymEquipmentBlock.ResizedPair.Design.EXERCISE_BIKE, properties()));
        public static final RegistrySupplier<GymEquipmentBlock> ROWING_MACHINE =
                paired("rowing_machine", GymEquipmentBlock.Design.ROWING_MACHINE, SoundType.METAL);
        public static final RegistrySupplier<GymEquipmentBlock> BENCH_PRESS =
                paired("bench_press", GymEquipmentBlock.Design.BENCH_PRESS, SoundType.METAL);
        public static final RegistrySupplier<GymEquipmentBlock.SquatRack> SQUAT_RACK =
                register("squat_rack", () -> new GymEquipmentBlock.SquatRack(properties()));
        public static final RegistrySupplier<GymEquipmentBlock.CableMachine> CABLE_MACHINE =
                register("cable_machine", () -> new GymEquipmentBlock.CableMachine(properties().strength(2.5F)));
        public static final RegistrySupplier<DumbbellRackBlock> DUMBBELL_RACK =
                register("dumbbell_rack", () -> new DumbbellRackBlock(properties()));
        public static final RegistrySupplier<GymEquipmentBlock.ResizedPair> WEIGHT_PLATE_RACK =
                register("weight_plate_rack", () -> new GymEquipmentBlock.ResizedPair(GymEquipmentBlock.ResizedPair.Design.WEIGHT_PLATE_RACK, properties()));
        public static final RegistrySupplier<GymEquipmentBlock> PUNCHING_BAG =
                paired("punching_bag", GymEquipmentBlock.Design.PUNCHING_BAG, SoundType.WOOL);
        public static final RegistrySupplier<GymEquipmentBlock> STANDING_PUNCHING_BAG =
                paired("standing_punching_bag", GymEquipmentBlock.Design.STANDING_PUNCHING_BAG, SoundType.WOOL);
        public static final RegistrySupplier<GymMirrorBlock> GYM_MIRROR =
                register("gym_mirror", () -> new GymMirrorBlock(properties().strength(.6F).sound(SoundType.GLASS)));
        public static final RegistrySupplier<GymMachineBlock> STAIR_CLIMBER =
                register("stair_climber", () -> new GymMachineBlock.StairClimber(properties()));
        public static final RegistrySupplier<GymMachineBlock> ELLIPTICAL_TRAINER =
                machine("elliptical_trainer", GymMachineBlock.Design.ELLIPTICAL_TRAINER);
        public static final RegistrySupplier<GymMachineBlock> PULL_UP_RACK =
                machine("pull_up_rack", GymMachineBlock.Design.PULL_UP_RACK);
        public static final RegistrySupplier<GymMachineBlock> LEG_PRESS_MACHINE =
                machine("leg_press_machine", GymMachineBlock.Design.LEG_PRESS_MACHINE);
        public static final RegistrySupplier<GymMachineBlock> LAT_PULLDOWN_MACHINE =
                machine("lat_pulldown_machine", GymMachineBlock.Design.LAT_PULLDOWN_MACHINE);
        public static final RegistrySupplier<KettlebellRackBlock> KETTLEBELL_RACK =
                register("kettlebell_rack", () -> new KettlebellRackBlock(properties()));
        public static final RegistrySupplier<GymEquipmentBlock> YOGA_MAT = register("yoga_mat",
                () -> new GymEquipmentBlock(GymEquipmentBlock.Design.YOGA_MAT, properties().strength(.3F).sound(SoundType.WOOL)));
        public static final RegistrySupplier<GymFloorPropBlock> FLOOR_DUMBBELLS = register("floor_dumbbells",
                () -> new GymFloorPropBlock(GymFloorPropBlock.Design.FLOOR_DUMBBELLS, properties()));
        public static final RegistrySupplier<GymEquipmentBlock> BARBELL_ON_FLOOR =
                paired("barbell_on_floor", GymEquipmentBlock.Design.BARBELL_ON_FLOOR, SoundType.METAL);
        public static final RegistrySupplier<GymFloorPropBlock> ROLLED_YOGA_MAT_STACK = register("rolled_yoga_mat_stack",
                () -> new GymFloorPropBlock(GymFloorPropBlock.Design.ROLLED_YOGA_MAT_STACK, properties().strength(.4F).sound(SoundType.WOOL)));
        public static final RegistrySupplier<GymFloorPropBlock> EXERCISE_BALL = register("exercise_ball",
                () -> new GymFloorPropBlock(GymFloorPropBlock.Design.EXERCISE_BALL, properties().strength(.4F).sound(SoundType.WOOL)));
        public static final RegistrySupplier<GymLockersBlock> GYM_LOCKERS =
                register("gym_lockers", () -> new GymLockersBlock(properties()));
        public static final RegistrySupplier<StadiumSeatBlock> STADIUM_SEAT =
                register("stadium_seat", () -> new StadiumSeatBlock(StadiumSeatBlock.Design.STANDARD, properties().sound(SoundType.METAL)));
        public static final RegistrySupplier<StadiumSeatBlock> VIP_STADIUM_SEAT =
                register("vip_stadium_seat", () -> new StadiumSeatBlock(StadiumSeatBlock.Design.VIP, properties().sound(SoundType.WOOL)));
        public static final RegistrySupplier<StadiumSeatBlock> DUGOUT_SEAT =
                register("dugout_seat", () -> new StadiumSeatBlock(StadiumSeatBlock.Design.DUGOUT, properties().sound(SoundType.WOOL)));
        public static final RegistrySupplier<StadiumAdvertisingBoardBlock> ADVERTISING_BOARD =
                register("advertising_board", () -> new StadiumAdvertisingBoardBlock(properties().sound(SoundType.METAL)));
        public static final RegistrySupplier<PlayerLockerBlock> PLAYER_LOCKER =
                register("player_locker", () -> new PlayerLockerBlock(properties().sound(SoundType.WOOD)));
        public static final RegistrySupplier<PlayerLockerBlock> EMPTY_PLAYER_LOCKER =
                register("empty_player_locker", () -> new PlayerLockerBlock(properties().sound(SoundType.WOOD)));
        public static final RegistrySupplier<LockerRoomIslandBlock> LOCKER_ROOM_ISLAND =
                register("locker_room_island", () -> new LockerRoomIslandBlock(properties().sound(SoundType.WOOD)));
        public static final RegistrySupplier<FootballGoalPostBlock> FOOTBALL_GOAL_POST =
                register("football_goal_post", () -> new FootballGoalPostBlock(properties().strength(1.5F)));
        public static final RegistrySupplier<FootballGoalNetBlock> FOOTBALL_GOAL_NET =
                register("football_goal_net", () -> new FootballGoalNetBlock(properties().strength(.3F).sound(SoundType.WOOL)));
        public static final RegistrySupplier<GymFloorPropBlock> FOOTBALL =
                register("football", () -> new GymFloorPropBlock(GymFloorPropBlock.Design.FOOTBALL, properties().strength(.4F).sound(SoundType.WOOL)));
        public static final RegistrySupplier<GymFloorPropBlock> BASKETBALL =
                register("basketball", () -> new GymFloorPropBlock(GymFloorPropBlock.Design.BASKETBALL, properties().strength(.4F).sound(SoundType.WOOL)));
        public static final RegistrySupplier<Block> GYM_RUBBER_FLOORING =
                register("gym_rubber_flooring", () -> new Block(BlockBehaviour.Properties.of()
                        .mapColor(MapColor.COLOR_BLACK).strength(.8F).sound(SoundType.WOOL)));
        public static final RegistrySupplier<BasketballHoopBlock> BASKETBALL_HOOP =
                register("basketball_hoop", () -> new BasketballHoopBlock(properties()));
        public static final RegistrySupplier<SportsPostBlock> BASKETBALL_POLE =
                register("basketball_pole", () -> new SportsPostBlock(SportsPostBlock.Design.BASKETBALL, properties()));
        public static final RegistrySupplier<SportsPostBlock> SPORTS_NET_POST =
                register("sports_net_post", () -> new SportsPostBlock(SportsPostBlock.Design.NET, properties()));
        public static final RegistrySupplier<SportsNetBlock> SPORTS_NET =
                register("sports_net", () -> new SportsNetBlock(properties().strength(.3F).sound(SoundType.WOOL)));
        public static final RegistrySupplier<GymFloorPropBlock> VOLLEYBALL =
                register("volleyball", () -> new GymFloorPropBlock(GymFloorPropBlock.Design.VOLLEYBALL,
                        properties().strength(.4F).sound(SoundType.WOOL)));
        public static final RegistrySupplier<GymFloorPropBlock> TENNIS_RACKET =
                register("tennis_racket", () -> new GymFloorPropBlock(GymFloorPropBlock.Design.TENNIS_RACKET, properties().strength(.6F)));
        public static final RegistrySupplier<GymFloorPropBlock> TENNIS_BALL =
                register("tennis_ball", () -> new GymFloorPropBlock(GymFloorPropBlock.Design.TENNIS_BALL,
                        properties().strength(.3F).sound(SoundType.WOOL)));
        public static final RegistrySupplier<GymEquipmentBlock> ARCHERY_TARGET =
                paired("archery_target", GymEquipmentBlock.Design.ARCHERY_TARGET, SoundType.WOOD);
        public static final RegistrySupplier<GymFloorPropBlock> BOW_STAND =
                register("bow_stand", () -> new GymFloorPropBlock(GymFloorPropBlock.Design.BOW_STAND,
                        properties().strength(1F).sound(SoundType.WOOD)));
        public static final RegistrySupplier<GymFloorPropBlock> ARROW_RACK =
                register("arrow_rack", () -> new GymFloorPropBlock(GymFloorPropBlock.Design.ARROW_RACK,
                        properties().strength(1F).sound(SoundType.WOOD)));
        public static final RegistrySupplier<GymFloorPropBlock> GOLF_HOLE_AND_FLAG =
                register("golf_hole_and_flag", () -> new GymFloorPropBlock(GymFloorPropBlock.Design.GOLF_HOLE_AND_FLAG,
                        properties().strength(.35F).sound(SoundType.WOOL).noCollission()));
        public static final RegistrySupplier<GymFloorPropBlock> GOLF_BAG_AND_CLUBS =
                register("golf_bag_and_clubs", () -> new GymFloorPropBlock(GymFloorPropBlock.Design.GOLF_BAG_AND_CLUBS,
                        properties().strength(.6F).sound(SoundType.WOOL)));
        public static final RegistrySupplier<GymFloorPropBlock> SKATEBOARD =
                register("skateboard", () -> new GymFloorPropBlock(GymFloorPropBlock.Design.SKATEBOARD,
                        properties().strength(.7F).sound(SoundType.WOOD)));
        public static final RegistrySupplier<GymEquipmentBlock> BICYCLE =
                paired("bicycle", GymEquipmentBlock.Design.BICYCLE, SoundType.METAL);
        public static final RegistrySupplier<SportsDisplayBlock> TROPHY_DISPLAY =
                register("trophy_display", () -> new SportsDisplayBlock(SportsDisplayBlock.Design.TROPHY_DISPLAY,
                        properties().sound(SoundType.WOOD)));
        public static final RegistrySupplier<SportsDisplayBlock> REFEREE_CHAIR =
                register("referee_chair", () -> new SportsDisplayBlock(SportsDisplayBlock.Design.REFEREE_CHAIR, properties()));
        public static final RegistrySupplier<GymFloorPropBlock> AMERICAN_FOOTBALL =
                register("american_football", () -> new GymFloorPropBlock(GymFloorPropBlock.Design.AMERICAN_FOOTBALL,
                        properties().strength(.4F).sound(SoundType.WOOL)));
        public static final RegistrySupplier<GymFloorPropBlock> BASEBALL_EQUIPMENT =
                register("baseball_equipment", () -> new GymFloorPropBlock(GymFloorPropBlock.Design.BASEBALL_EQUIPMENT,
                        properties().strength(.7F).sound(SoundType.WOOD)));
        public static final RegistrySupplier<TrampolineBlock> TRAMPOLINE =
                register("trampoline", () -> new TrampolineBlock(properties().strength(1.2F)));

        private static RegistrySupplier<GymEquipmentBlock> paired(String id, GymEquipmentBlock.Design design, SoundType sound) {
            return register(id, () -> new GymEquipmentBlock(design, properties().sound(sound)));
        }

        private static RegistrySupplier<GymMachineBlock> machine(String id, GymMachineBlock.Design design) {
            return register(id, () -> new GymMachineBlock(design, properties()));
        }

        private static BlockBehaviour.Properties properties() {
            return BlockBehaviour.Properties.of().strength(1.8F).sound(SoundType.METAL).noOcclusion().pushReaction(PushReaction.BLOCK);
        }

        private Sports() { }
        private static void initialize() { }
    }

    public static final class Game {
        public static final RegistrySupplier<GameTableBlock.Narrow> FOOSBALL_TABLE = register("foosball_table",
                () -> new GameTableBlock.Foosball(properties()));
        public static final RegistrySupplier<GameTableBlock.Wide> BILLIARD_TABLE = register("billiard_table",
                () -> new GameTableBlock.Wide(GameTableBlock.Wide.Design.BILLIARD, properties()));
        public static final RegistrySupplier<BilliardCueRackBlock> BILLIARD_CUE_RACK = register("billiard_cue_rack",
                () -> new BilliardCueRackBlock(properties().strength(.85F)));
        public static final RegistrySupplier<GameTableBlock.Wide> TABLE_TENNIS_TABLE = register("table_tennis_table",
                () -> new GameTableBlock.Wide(GameTableBlock.Wide.Design.TABLE_TENNIS, properties()));
        public static final RegistrySupplier<GameTableBlock.Narrow> AIR_HOCKEY_TABLE = register("air_hockey_table",
                () -> new GameTableBlock.AirHockey(properties().sound(SoundType.METAL)));
        public static final RegistrySupplier<CollectionAccentBlock> DART_BOARD = register("dart_board",
                () -> new CollectionAccentBlock(CollectionAccentBlock.Design.DART_BOARD, properties().strength(.65F)));
        public static final RegistrySupplier<CollectionAccentBlock> CHESS_BOARD = register("chess_board",
                () -> new CollectionAccentBlock(CollectionAccentBlock.Design.CHESS_BOARD, properties().strength(.65F)));
        public static final RegistrySupplier<CollectionAccentBlock> CHECKERS_BOARD = register("checkers_board",
                () -> new CollectionAccentBlock(CollectionAccentBlock.Design.CHECKERS_BOARD, properties().strength(.65F)));
        public static final RegistrySupplier<CollectionAccentBlock> BACKGAMMON_BOARD = register("backgammon_board",
                () -> new CollectionAccentBlock(CollectionAccentBlock.Design.BACKGAMMON_BOARD, properties().strength(.65F)));
        public static final RegistrySupplier<CollectionAccentBlock> STACKING_TOWER = register("stacking_tower",
                () -> new CollectionAccentBlock(CollectionAccentBlock.Design.STACKING_TOWER, properties().strength(.55F)));
        public static final RegistrySupplier<BoardGameShelfBlock> BOARD_GAME_SHELF = register("board_game_shelf",
                () -> new BoardGameShelfBlock(properties()));
        public static final RegistrySupplier<CollectionAccentBlock> FOUR_IN_A_ROW = register("four_in_a_row",
                () -> new CollectionAccentBlock(CollectionAccentBlock.Design.FOUR_IN_A_ROW, properties().strength(.95F)));
        public static final RegistrySupplier<CollectionAccentBlock> DOMINO_SET = register("domino_set",
                () -> new CollectionAccentBlock(CollectionAccentBlock.Design.DOMINO_SET, properties().strength(.55F).sound(SoundType.STONE)));
        public static final RegistrySupplier<GameFixtureBlock.Cabinet> CLAW_MACHINE = register("claw_machine",
                () -> new GameFixtureBlock.Cabinet(GameFixtureBlock.Cabinet.Design.CLAW, properties().sound(SoundType.METAL)));
        public static final RegistrySupplier<GameFixtureBlock.Racing> RACING_ARCADE_MACHINE = register("racing_arcade_machine",
                () -> new GameFixtureBlock.Racing(properties().sound(SoundType.METAL)));
        public static final RegistrySupplier<GameFixtureBlock.Dance> DANCE_ARCADE_MACHINE = register("dance_arcade_machine",
                () -> new GameFixtureBlock.Dance(properties().sound(SoundType.METAL)));
        public static final RegistrySupplier<GameFixtureBlock.Cabinet> COIN_PUSHER_MACHINE = register("coin_pusher_machine",
                () -> new GameFixtureBlock.Cabinet(GameFixtureBlock.Cabinet.Design.COIN_PUSHER, properties().sound(SoundType.METAL)));
        public static final RegistrySupplier<GameFixtureBlock.Table> SHUFFLEBOARD_TABLE = register("shuffleboard_table",
                () -> new GameFixtureBlock.Table(GameFixtureBlock.Table.Design.SHUFFLEBOARD, properties()));
        public static final RegistrySupplier<GameFixtureBlock.Table> TABLETOP_RPG_TABLE = register("tabletop_rpg_table",
                () -> new GameFixtureBlock.Table(GameFixtureBlock.Table.Design.TABLETOP_RPG, properties()));
        public static final RegistrySupplier<CollectionAccentBlock> HORIZONTAL_GAME_CONSOLE = register("horizontal_game_console",
                () -> new CollectionAccentBlock(CollectionAccentBlock.Design.HORIZONTAL_GAME_CONSOLE, hardwareProperties()));
        public static final RegistrySupplier<CollectionAccentBlock> UPRIGHT_GAME_CONSOLE = register("upright_game_console",
                () -> new CollectionAccentBlock(CollectionAccentBlock.Design.UPRIGHT_GAME_CONSOLE, hardwareProperties()));
        public static final RegistrySupplier<CollectionAccentBlock> TOWER_GAME_CONSOLE = register("tower_game_console",
                () -> new CollectionAccentBlock(CollectionAccentBlock.Design.TOWER_GAME_CONSOLE, hardwareProperties()));
        public static final RegistrySupplier<CollectionAccentBlock> VR_HEADSET = register("vr_headset",
                () -> new CollectionAccentBlock(CollectionAccentBlock.Design.VR_HEADSET, hardwareProperties()));
        public static final RegistrySupplier<CollectionAccentBlock> HANDHELD_CONSOLE = register("handheld_console",
                () -> new CollectionAccentBlock(CollectionAccentBlock.Design.HANDHELD_CONSOLE, hardwareProperties()));
        public static final RegistrySupplier<CollectionAccentBlock> GAMING_PC_TOWER = register("gaming_pc_tower",
                () -> new CollectionAccentBlock(CollectionAccentBlock.Design.GAMING_PC_TOWER, hardwareProperties()));
        public static final RegistrySupplier<GameTableBlock.PcSetup> GAMING_PC_SETUP = register("gaming_pc_setup",
                () -> new GameTableBlock.PcSetup(hardwareProperties()));
        public static final RegistrySupplier<GamingChairBlock> GAMING_CHAIR = register("gaming_chair",
                () -> new GamingChairBlock(properties().strength(1.15F).sound(SoundType.WOOL)));
        public static final RegistrySupplier<GameFixtureBlock.Basketball> BASKETBALL_ARCADE_MACHINE = register("basketball_arcade_machine",
                () -> new GameFixtureBlock.Basketball(properties().sound(SoundType.METAL)));
        public static final RegistrySupplier<GameFixtureBlock.CardTable> CARD_GAME_TABLE = register("card_game_table",
                () -> new GameFixtureBlock.CardTable(properties()));
        public static final RegistrySupplier<ClassicArcadeBlock> CLASSIC_ARCADE_MACHINE = register("classic_arcade_machine",
                () -> new ClassicArcadeBlock(properties().sound(SoundType.METAL)));
        public static final RegistrySupplier<BowlingBallBlock> BOWLING_BALL = register("bowling_ball",
                () -> new BowlingBallBlock(properties().strength(.65F).sound(SoundType.STONE)));
        public static final RegistrySupplier<BowlingPinsBlock> BOWLING_PINS = register("bowling_pins",
                () -> new BowlingPinsBlock(properties().strength(.8F)));
        public static final RegistrySupplier<BowlingBallReturnBlock> BOWLING_BALL_RETURN = register("bowling_ball_return",
                () -> new BowlingBallReturnBlock(properties().sound(SoundType.METAL)));
        public static final RegistrySupplier<OfficeBookshelfBlock> BOWLING_SHOE_RACK = register("bowling_shoe_rack",
                () -> new OfficeBookshelfBlock(properties()));
        public static final RegistrySupplier<BowlingSurfaceBlock> BOWLING_LANE = register("bowling_lane",
                () -> new BowlingSurfaceBlock(false, BlockBehaviour.Properties.of().strength(1.7F).sound(SoundType.WOOD)));
        public static final RegistrySupplier<BowlingSurfaceBlock> BOWLING_GUTTER = register("bowling_gutter",
                () -> new BowlingSurfaceBlock(true, BlockBehaviour.Properties.of().strength(1.7F).sound(SoundType.METAL)));
        public static final RegistrySupplier<ArcadePrizeShelfBlock> ARCADE_PRIZE_SHELF = register("arcade_prize_shelf",
                () -> new ArcadePrizeShelfBlock(properties()));
        public static final RegistrySupplier<WhackAMoleBlock> WHACK_A_MOLE_MACHINE = register("whack_a_mole_machine",
                () -> new WhackAMoleBlock(properties().sound(SoundType.METAL)));
        public static final RegistrySupplier<PunchMachineBlock> PUNCH_MACHINE = register("punch_machine",
                () -> new PunchMachineBlock(properties().sound(SoundType.METAL).pushReaction(PushReaction.BLOCK)));
        public static final RegistrySupplier<DiscoBallBlock> DISCO_BALL = register("disco_ball",
                () -> new DiscoBallBlock(properties().strength(.9F).sound(SoundType.GLASS).lightLevel(DiscoBallBlock::lightLevel)));

        private static BlockBehaviour.Properties hardwareProperties() {
            return properties().strength(1.05F).sound(SoundType.METAL);
        }

        private static BlockBehaviour.Properties properties() {
            return BlockBehaviour.Properties.of().strength(1.9F).sound(SoundType.WOOD).noOcclusion().pushReaction(PushReaction.BLOCK);
        }

        private Game() { }
        private static void initialize() { }
    }

    public static final class School {
        public static final RegistrySupplier<StudentDeskBlock> STUDENT_DESK =
                register("student_desk", () -> new StudentDeskBlock(properties(SoundType.WOOD)));
        public static final RegistrySupplier<SchoolChairBlock> STUDENT_CHAIR =
                register("student_chair", () -> new SchoolChairBlock(SchoolChairBlock.Style.STUDENT, properties(SoundType.WOOD)));
        public static final RegistrySupplier<SchoolChairBlock> TEACHER_CHAIR =
                register("teacher_chair", () -> new SchoolChairBlock(SchoolChairBlock.Style.TEACHER, properties(SoundType.WOOD)));
        public static final RegistrySupplier<SchoolWideBlock> TEACHER_DESK =
                register("teacher_desk", () -> new SchoolWideBlock(properties(SoundType.WOOD).pushReaction(PushReaction.BLOCK)));
        public static final RegistrySupplier<SchoolBoardBlock> CHALKBOARD =
                board("chalkboard", SchoolBoardBlock.Style.CHALKBOARD, SoundType.WOOD);
        public static final RegistrySupplier<SchoolBoardBlock> WHITEBOARD =
                board("whiteboard", SchoolBoardBlock.Style.WHITEBOARD, SoundType.METAL);
        public static final RegistrySupplier<SchoolBoardBlock> SMART_BOARD =
                board("smart_board", SchoolBoardBlock.Style.SMART_BOARD, SoundType.METAL);
        public static final RegistrySupplier<SchoolFurnitureBlock> TEACHER_LECTERN =
                furniture("teacher_lectern", SchoolFurnitureBlock.Design.TEACHER_LECTERN);
        public static final RegistrySupplier<SchoolPropBlock> SCHOOL_BACKPACK =
                prop("school_backpack", SchoolPropBlock.Design.BACKPACK, SoundType.WOOL);
        public static final RegistrySupplier<SchoolPropBlock> BOOK_STACK =
                prop("book_stack", SchoolPropBlock.Design.BOOK_STACK, SoundType.WOOL);
        public static final RegistrySupplier<SchoolPropBlock> GLOBE =
                prop("globe", SchoolPropBlock.Design.GLOBE, SoundType.METAL);
        public static final RegistrySupplier<SchoolStorageBlock> CLASSROOM_STORAGE_CABINET =
                storage("classroom_storage_cabinet", SchoolStorageBlock.Design.CABINET, SoundType.WOOD);
        public static final RegistrySupplier<SchoolStorageBlock> SCHOOL_LOCKER =
                storage("school_locker", SchoolStorageBlock.Design.LOCKER, SoundType.METAL);
        public static final RegistrySupplier<SchoolPropBlock> SCHOOL_BELL =
                prop("school_bell", SchoolPropBlock.Design.BELL, SoundType.METAL);
        public static final RegistrySupplier<CollectionDoorBlock> CLASSROOM_DOOR =
                Doors.door("classroom_door", CollectionDoorBlock.Design.CLASSROOM);
        public static final RegistrySupplier<SchoolDisplayBlock> WORLD_MAP_POSTER =
                display("world_map_poster", SchoolDisplayBlock.Design.WALL_POSTER, SoundType.WOOL, .3F);
        public static final RegistrySupplier<SchoolDisplayBlock> PERIODIC_TABLE_POSTER =
                display("periodic_table_poster", SchoolDisplayBlock.Design.WALL_POSTER, SoundType.WOOL, .3F);
        public static final RegistrySupplier<SchoolPropBlock> MATHEMATICS_POSTER =
                register("mathematics_poster", () -> new SchoolPropBlock(SchoolPropBlock.Design.MATHEMATICS_POSTER,
                        properties(SoundType.WOOL).strength(.3F)));
        public static final RegistrySupplier<SolarSystemModelBlock> SOLAR_SYSTEM_MODEL =
                register("solar_system_model", () -> new SolarSystemModelBlock(
                        properties(SoundType.METAL).pushReaction(PushReaction.BLOCK)));
        public static final RegistrySupplier<SchoolDisplayBlock> HUMAN_SKELETON_MODEL =
                display("human_skeleton_model", SchoolDisplayBlock.Design.SKELETON, SoundType.BONE_BLOCK, 1.5F);
        public static final RegistrySupplier<SchoolPropBlock> HUMAN_ANATOMY_MODEL =
                prop("human_anatomy_model", SchoolPropBlock.Design.HUMAN_ANATOMY, SoundType.STONE);
        public static final RegistrySupplier<LaboratoryCounterBlock> LABORATORY_WORKBENCH =
                register("laboratory_workbench", () -> new LaboratoryCounterBlock(properties(SoundType.METAL)));
        public static final RegistrySupplier<SchoolChairBlock> LABORATORY_STOOL =
                register("laboratory_stool", () -> new SchoolChairBlock(SchoolChairBlock.Style.LABORATORY,
                        properties(SoundType.METAL)));
        public static final RegistrySupplier<LaboratorySinkBlock> LABORATORY_SINK =
                register("laboratory_sink", () -> new LaboratorySinkBlock(
                        properties(SoundType.METAL).pushReaction(PushReaction.BLOCK)));
        public static final RegistrySupplier<SchoolPropBlock> TEST_TUBE_RACK =
                prop("test_tube_rack", SchoolPropBlock.Design.TEST_TUBE_RACK, SoundType.METAL);
        public static final RegistrySupplier<SchoolPropBlock> LABORATORY_GLASSWARE =
                prop("laboratory_glassware", SchoolPropBlock.Design.LABORATORY_GLASSWARE, SoundType.GLASS);
        public static final RegistrySupplier<ChemicalStorageCabinetBlock> CHEMICAL_STORAGE_CABINET =
                register("chemical_storage_cabinet", () -> new ChemicalStorageCabinetBlock(
                        properties(SoundType.METAL).pushReaction(PushReaction.BLOCK)));
        public static final RegistrySupplier<SchoolPropBlock> BUNSEN_BURNER =
                prop("bunsen_burner", SchoolPropBlock.Design.BUNSEN_BURNER, SoundType.METAL);
        public static final RegistrySupplier<SchoolDisplayBlock> BLANK_CANVAS =
                display("blank_canvas", SchoolDisplayBlock.Design.BLANK_CANVAS, SoundType.WOOD, 1.2F);
        public static final RegistrySupplier<SchoolPropBlock> PROJECTOR =
                prop("projector", SchoolPropBlock.Design.PROJECTOR, SoundType.METAL);
        public static final RegistrySupplier<ProjectionScreenBlock> PROJECTION_SCREEN =
                register("projection_screen", () -> new ProjectionScreenBlock(
                        properties(SoundType.WOOL).strength(.8F).pushReaction(PushReaction.BLOCK)));
        public static final RegistrySupplier<SchoolBenchBlock> SCHOOL_BENCH =
                register("school_bench", () -> new SchoolBenchBlock(
                        properties(SoundType.WOOD).pushReaction(PushReaction.BLOCK)));
        public static final RegistrySupplier<SchoolPropBlock> PAINT_SET =
                prop("paint_set", SchoolPropBlock.Design.PAINT_SET, SoundType.WOOD);
        public static final RegistrySupplier<DrinkingFountainBlock> DRINKING_FOUNTAIN =
                register("drinking_fountain", () -> new DrinkingFountainBlock(
                        properties(SoundType.METAL).pushReaction(PushReaction.BLOCK)));

        private static RegistrySupplier<SchoolPropBlock> prop(String id, SchoolPropBlock.Design design, SoundType sound) {
            return register(id, () -> new SchoolPropBlock(design, properties(sound)));
        }

        private static RegistrySupplier<SchoolStorageBlock> storage(String id, SchoolStorageBlock.Design design, SoundType sound) {
            return register(id, () -> new SchoolStorageBlock(design, properties(sound).pushReaction(PushReaction.BLOCK)));
        }

        private static RegistrySupplier<SchoolDisplayBlock> display(String id, SchoolDisplayBlock.Design design,
                                                                   SoundType sound, float strength) {
            return register(id, () -> new SchoolDisplayBlock(design,
                    properties(sound).strength(strength).pushReaction(PushReaction.BLOCK)));
        }

        private static RegistrySupplier<SchoolFurnitureBlock> furniture(String id, SchoolFurnitureBlock.Design design) {
            return register(id, () -> new SchoolFurnitureBlock(design, properties(SoundType.WOOD)));
        }

        private static RegistrySupplier<SchoolBoardBlock> board(String id, SchoolBoardBlock.Style style, SoundType sound) {
            return register(id, () -> new SchoolBoardBlock(style, properties(sound).pushReaction(PushReaction.BLOCK)));
        }

        private static BlockBehaviour.Properties properties(SoundType sound) {
            return BlockBehaviour.Properties.of().strength(1.5F).sound(sound).noOcclusion();
        }

        private static void initialize() {
        }
    }

    public static final class Casino {
        public static final RegistrySupplier<CasinoCashierCounterBlock> CASHIER_COUNTER = register("casino_cashier_counter",
                () -> new CasinoCashierCounterBlock(properties().sound(SoundType.WOOD)));
        public static final RegistrySupplier<CasinoInteriorPropBlock> CARPET = register("casino_carpet",
                () -> new CasinoInteriorPropBlock(CasinoInteriorPropBlock.Design.CARPET, properties().strength(.2F).sound(SoundType.WOOL)));
        public static final RegistrySupplier<CasinoChandelierBlock> CHANDELIER = register("casino_chandelier",
                () -> new CasinoChandelierBlock(chandelierProperties()));
        public static final RegistrySupplier<SmallCasinoChandelierBlock> SMALL_CHANDELIER = register("small_casino_chandelier",
                () -> new SmallCasinoChandelierBlock(chandelierProperties()));
        public static final RegistrySupplier<CasinoHangingFixtureBlock.Ring> RING_CHANDELIER = register("ring_chandelier",
                () -> new CasinoHangingFixtureBlock.Ring(chandelierProperties().pushReaction(PushReaction.BLOCK)));
        public static final RegistrySupplier<CasinoHangingFixtureBlock.Grand> GRAND_CHANDELIER = register("grand_casino_chandelier",
                () -> new CasinoHangingFixtureBlock.Grand(chandelierProperties().pushReaction(PushReaction.BLOCK)));
        public static final RegistrySupplier<CasinoVipDividerBlock> VIP_DIVIDER = register("casino_vip_divider",
                () -> new CasinoVipDividerBlock(properties()));
        public static final RegistrySupplier<CasinoVipBoothBlock> VIP_BOOTH = register("casino_vip_booth",
                () -> new CasinoVipBoothBlock(properties().sound(SoundType.WOOL)));
        public static final RegistrySupplier<CasinoInteriorPropBlock> CASH_COUNTING_MACHINE = register("casino_cash_counting_machine",
                () -> new CasinoInteriorPropBlock(CasinoInteriorPropBlock.Design.BILL_COUNTER, properties().strength(1.0F)));
        public static final RegistrySupplier<VaultDoorBlock> VAULT_DOOR = register("vault_door",
                () -> new VaultDoorBlock(properties().strength(5.0F)));
        public static final RegistrySupplier<VaultStorageBlock> VAULT_STORAGE = register("vault_storage",
                () -> new VaultStorageBlock(properties().strength(4.0F)));
        public static final RegistrySupplier<DepositBoxShelfBlock> DEPOSIT_BOX_SHELF = register("deposit_box_shelf",
                () -> new DepositBoxShelfBlock(properties().strength(3.0F)));
        public static final RegistrySupplier<VaultValuablesBlock> BANKNOTE_STACK = register("banknote_stack",
                () -> new VaultValuablesBlock(VaultValuablesBlock.Design.BANKNOTES, properties().strength(.3F).sound(SoundType.WOOL)));
        public static final RegistrySupplier<VaultValuablesBlock> MONEY_BAG_STACK = register("money_bag_stack",
                () -> new VaultValuablesBlock(VaultValuablesBlock.Design.BAGS, properties().strength(.6F).sound(SoundType.WOOL)));
        public static final RegistrySupplier<VaultValuablesBlock> GOLD_BAR_CRATE = register("gold_bar_crate",
                () -> new VaultValuablesBlock(VaultValuablesBlock.Design.GOLD_CRATE, properties().strength(1.5F).sound(SoundType.WOOD)));
        public static final RegistrySupplier<VaultLockboxBlock> LOCKBOX_CASE = register("lockbox_case",
                () -> new VaultLockboxBlock(properties().strength(2.5F)));
        public static final RegistrySupplier<CasinoTableBlock> ROULETTE_TABLE = register("roulette_table",
                () -> new CasinoTableBlock(CasinoTableBlock.Design.ROULETTE, properties().sound(SoundType.WOOD)));
        public static final RegistrySupplier<CasinoTableBlock> BLACKJACK_TABLE = register("blackjack_table",
                () -> new CasinoTableBlock(CasinoTableBlock.Design.BLACKJACK, properties().sound(SoundType.WOOD)));
        public static final RegistrySupplier<CasinoTableBlock> POKER_TABLE = register("poker_table",
                () -> new CasinoTableBlock(CasinoTableBlock.Design.POKER, properties().sound(SoundType.WOOD)));
        public static final RegistrySupplier<CasinoTableBlock> BACCARAT_TABLE = register("baccarat_table",
                () -> new CasinoTableBlock(CasinoTableBlock.Design.BACCARAT, properties().sound(SoundType.WOOD)));
        public static final RegistrySupplier<CasinoTableBlock> CRAPS_TABLE = register("craps_table",
                () -> new CasinoTableBlock(CasinoTableBlock.Design.CRAPS, properties().sound(SoundType.WOOD)));
        public static final RegistrySupplier<CasinoSeatBlock> GAMING_CHAIR = register("casino_gaming_chair",
                () -> new CasinoSeatBlock(CasinoSeatBlock.Style.GAMING_CHAIR, properties().sound(SoundType.WOOL)));
        public static final RegistrySupplier<CasinoSeatBlock> DEALER_STOOL = register("casino_dealer_stool",
                () -> new CasinoSeatBlock(CasinoSeatBlock.Style.DEALER_STOOL, properties().sound(SoundType.WOOL)));
        public static final RegistrySupplier<CasinoMachineBlock> CLASSIC_SLOT_MACHINE = register("classic_slot_machine",
                () -> new CasinoMachineBlock(CasinoMachineBlock.Design.CLASSIC, properties()));
        public static final RegistrySupplier<CasinoMachineBlock> MODERN_SLOT_MACHINE = register("modern_slot_machine",
                () -> new CasinoMachineBlock(CasinoMachineBlock.Design.MODERN, properties()));
        public static final RegistrySupplier<CasinoStoolBlock> SLOT_MACHINE_STOOL = register("slot_machine_stool",
                () -> new CasinoStoolBlock(properties().strength(1.0F).sound(SoundType.WOOL)));
        public static final RegistrySupplier<CasinoDecorationBlock> JACKPOT_DISPLAY = register("jackpot_display",
                () -> new CasinoDecorationBlock(CasinoDecorationBlock.Design.JACKPOT, properties()));
        public static final RegistrySupplier<BigSixWheelBlock> BIG_SIX_WHEEL = register("big_six_wheel",
                () -> new BigSixWheelBlock(properties().sound(SoundType.WOOD)));
        public static final RegistrySupplier<CasinoDecorationBlock> CHIP_STACK = register("casino_chip_stack",
                () -> new CasinoDecorationBlock(CasinoDecorationBlock.Design.CHIPS, properties().strength(.5F)));
        public static final RegistrySupplier<CasinoDecorationBlock> CARD_SHOE = register("card_shoe",
                () -> new CasinoDecorationBlock(CasinoDecorationBlock.Design.SHOE, properties().strength(.5F)));
        public static final RegistrySupplier<CasinoDecorationBlock> CHIP_RACK = register("casino_chip_rack",
                () -> new CasinoDecorationBlock(CasinoDecorationBlock.Design.RACK, properties().strength(.5F)));
        public static final RegistrySupplier<CasinoDecorationBlock> CARDS_AND_DICE = register("playing_cards_and_dice",
                () -> new CasinoDecorationBlock(CasinoDecorationBlock.Design.CARDS, properties().strength(.5F).sound(SoundType.WOOL)));
        public static final RegistrySupplier<CasinoTabletopBlock> SCATTERED_CHIPS =
                tabletop("scattered_casino_chips", CasinoTabletopBlock.Design.SCATTERED_CHIPS, SoundType.STONE);
        public static final RegistrySupplier<CasinoTabletopBlock> CHIP_PILE =
                tabletop("casino_chip_pile", CasinoTabletopBlock.Design.CHIP_PILE, SoundType.STONE);
        public static final RegistrySupplier<CasinoTabletopBlock> CHIP_PLAQUES =
                tabletop("high_value_chip_plaques", CasinoTabletopBlock.Design.PLAQUES, SoundType.STONE);
        public static final RegistrySupplier<CasinoTabletopBlock> CARD_DECK =
                tabletop("playing_card_deck", CasinoTabletopBlock.Design.CARD_DECK, SoundType.WOOL);
        public static final RegistrySupplier<CasinoTabletopBlock> FANNED_CARDS =
                tabletop("fanned_playing_cards", CasinoTabletopBlock.Design.FANNED_CARDS, SoundType.WOOL);
        public static final RegistrySupplier<CasinoTabletopBlock> FACE_UP_SPREAD =
                tabletop("face_up_card_spread", CasinoTabletopBlock.Design.FACE_UP_SPREAD, SoundType.WOOL);
        public static final RegistrySupplier<CasinoTabletopBlock> ROYAL_FLUSH =
                tabletop("royal_flush_display", CasinoTabletopBlock.Design.ROYAL_FLUSH, SoundType.WOOL);
        public static final RegistrySupplier<CasinoTabletopBlock> DISCARD_PILE =
                tabletop("card_discard_pile", CasinoTabletopBlock.Design.DISCARD_PILE, SoundType.WOOL);
        private static RegistrySupplier<CasinoTabletopBlock> tabletop(String id, CasinoTabletopBlock.Design design, SoundType sound) {
            return register(id, () -> new CasinoTabletopBlock(design, properties().strength(.35F).sound(sound)));
        }
        private static BlockBehaviour.Properties chandelierProperties() {
            return properties().lightLevel(state -> com.craftdistrict.lighting.LightControls.emission(state, 15));
        }
        private static BlockBehaviour.Properties properties() {
            return BlockBehaviour.Properties.of().strength(2.0F).sound(SoundType.METAL).noOcclusion();
        }
        private Casino() { }
        private static void initialize() { }
    }

    public static final class Hotel {
        public static final RegistrySupplier<HotelReceptionCounterBlock> RECEPTION_COUNTER = register("hotel_reception_counter",
                () -> new HotelReceptionCounterBlock(woodProperties()));
        public static final RegistrySupplier<HotelBackCabinetBlock> BACK_CABINET = register("reception_back_cabinet",
                () -> new HotelBackCabinetBlock(woodProperties()));
        public static final RegistrySupplier<HotelDecorationBlock> SERVICE_BELL = register("hotel_service_bell",
                () -> new HotelDecorationBlock(HotelDecorationBlock.Design.BELL, metalProperties().strength(.5F)));
        public static final RegistrySupplier<HotelDecorationBlock> KEY_CARD_ENCODER = register("key_card_encoder",
                () -> new HotelDecorationBlock(HotelDecorationBlock.Design.ENCODER, metalProperties().strength(.75F)));
        public static final RegistrySupplier<HotelLuggageCartBlock> LUGGAGE_CART = register("hotel_luggage_cart",
                () -> new HotelLuggageCartBlock(false, metalProperties()));
        public static final RegistrySupplier<HotelLuggageCartBlock> LUGGAGE_CART_LOADED = register("hotel_luggage_cart_loaded",
                () -> new HotelLuggageCartBlock(true, metalProperties()));
        public static final RegistrySupplier<HotelDecorationBlock> LUGGAGE_STACK = register("luggage_stack",
                () -> new HotelDecorationBlock(HotelDecorationBlock.Design.LUGGAGE_STACK, upholsteryProperties()));
        public static final RegistrySupplier<HotelLobbySofaBlock> LOBBY_SOFA = register("lobby_sofa",
                () -> new HotelLobbySofaBlock(upholsteryProperties()));
        public static final RegistrySupplier<HotelLobbyArmchairBlock> LOBBY_ARMCHAIR = register("lobby_armchair",
                () -> new HotelLobbyArmchairBlock(upholsteryProperties()));
        public static final RegistrySupplier<HotelCoffeeTableBlock> COFFEE_TABLE = register("lobby_coffee_table",
                () -> new HotelCoffeeTableBlock(
                        BlockBehaviour.Properties.of().strength(2.0F).sound(SoundType.STONE).noOcclusion()));
        public static final RegistrySupplier<HotelDecorationBlock> LOGO_SIGN = register("hotel_logo_sign",
                () -> new HotelDecorationBlock(HotelDecorationBlock.Design.LOGO_SIGN, metalProperties()));
        public static final RegistrySupplier<HotelTallBlock> BROCHURE_STAND = register("brochure_stand",
                () -> new HotelTallBlock(HotelTallBlock.Design.BROCHURE_STAND, woodProperties()));
        public static final RegistrySupplier<HotelGuestBedBlock> SINGLE_BED = register("hotel_single_bed",
                () -> new HotelGuestBedBlock(1, woodProperties()));
        public static final RegistrySupplier<HotelGuestBedBlock> DOUBLE_BED = register("hotel_double_bed",
                () -> new HotelGuestBedBlock(2, woodProperties()));
        public static final RegistrySupplier<HotelGuestBedBlock> KING_BED = register("hotel_king_bed",
                () -> new HotelGuestBedBlock(3, upholsteryProperties()));
        public static final RegistrySupplier<HotelHeadboardBlock> HEADBOARD = register("upholstered_headboard",
                () -> new HotelHeadboardBlock(upholsteryProperties()));
        public static final RegistrySupplier<HotelBedsideCabinetBlock> BEDSIDE_CABINET = register("hotel_bedside_cabinet",
                () -> new HotelBedsideCabinetBlock(woodProperties()));
        public static final RegistrySupplier<HotelRoomLightBlock> BEDSIDE_LAMP = register("hotel_bedside_lamp",
                () -> new HotelRoomLightBlock(false, metalProperties().lightLevel(state -> com.craftdistrict.lighting.LightControls.emission(state, 14))));
        public static final RegistrySupplier<HotelRoomLightBlock> READING_LIGHT = register("hotel_wall_reading_light",
                () -> new HotelRoomLightBlock(true, metalProperties().lightLevel(state -> com.craftdistrict.lighting.LightControls.emission(state, 14))));
        public static final RegistrySupplier<HotelFootBenchBlock> FOOT_BENCH = register("upholstered_foot_bench",
                () -> new HotelFootBenchBlock(upholsteryProperties()));
        public static final RegistrySupplier<HotelWritingDeskBlock> WRITING_DESK = register("hotel_writing_desk",
                () -> new HotelWritingDeskBlock(woodProperties()));
        public static final RegistrySupplier<HotelRoomSeatBlock> DESK_CHAIR = register("hotel_desk_chair",
                () -> new HotelRoomSeatBlock(false, upholsteryProperties()));
        public static final RegistrySupplier<HotelWardrobeBlock> WARDROBE = register("hotel_wardrobe",
                () -> new HotelWardrobeBlock(woodProperties()));
        public static final RegistrySupplier<HotelMediaBlock> WALL_TV = register("hotel_wall_tv",
                () -> new HotelMediaBlock(HotelMediaBlock.Design.WALL_TV, metalProperties()));
        public static final RegistrySupplier<HotelMediaBlock> STANDING_TV = register("hotel_standing_tv",
                () -> new HotelMediaBlock(HotelMediaBlock.Design.STANDING_TV, metalProperties()));
        public static final RegistrySupplier<HotelMediaBlock> TV_CONSOLE = register("hotel_tv_console",
                () -> new HotelMediaBlock(HotelMediaBlock.Design.CONSOLE, woodProperties()));
        public static final RegistrySupplier<HotelRoomApplianceBlock> MINI_FRIDGE = register("hotel_mini_fridge",
                () -> new HotelRoomApplianceBlock(HotelRoomApplianceBlock.Design.MINI_FRIDGE, metalProperties()));
        public static final RegistrySupplier<HotelRoomApplianceBlock> ROOM_SAFE = register("hotel_room_safe",
                () -> new HotelRoomApplianceBlock(HotelRoomApplianceBlock.Design.SAFE, metalProperties()));
        public static final RegistrySupplier<HotelAccessoryBlock> TELEPHONE = register("hotel_telephone",
                () -> new HotelAccessoryBlock(HotelAccessoryBlock.Design.TELEPHONE, metalProperties().strength(.75F)));
        public static final RegistrySupplier<HotelAccessoryBlock> KETTLE_SET = register("hotel_kettle_cups_set",
                () -> new HotelAccessoryBlock(HotelAccessoryBlock.Design.KETTLE_SET, metalProperties()));
        public static final RegistrySupplier<HotelAccessoryBlock> SERVICE_TRAY = register("room_service_tray",
                () -> new HotelAccessoryBlock(HotelAccessoryBlock.Design.SERVICE_TRAY, woodProperties()));
        public static final RegistrySupplier<HotelAirConditionerBlock> AC_UNIT = register("hotel_wall_ac_unit",
                () -> new HotelAirConditionerBlock(metalProperties()));
        public static final RegistrySupplier<HotelAccessoryBlock> THERMOSTAT = register("room_thermostat",
                () -> new HotelAccessoryBlock(HotelAccessoryBlock.Design.THERMOSTAT, metalProperties().strength(.5F)));
        public static final RegistrySupplier<HotelCurtainsBlock> CURTAINS = register("hotel_curtains",
                () -> new HotelCurtainsBlock(upholsteryProperties()));
        public static final RegistrySupplier<HotelFullLengthMirrorBlock> MIRROR = register("full_length_mirror",
                () -> new HotelFullLengthMirrorBlock(woodProperties()));
        public static final RegistrySupplier<HotelRoomRugBlock> RUG = register("hotel_room_rug",
                () -> new HotelRoomRugBlock(upholsteryProperties().strength(.2F)));
        public static final RegistrySupplier<HotelVanitySinkBlock> VANITY_SINK = register("hotel_vanity_sink",
                () -> new HotelVanitySinkBlock(woodProperties()));
        public static final RegistrySupplier<HotelVanityMirrorBlock> VANITY_MIRROR = register("hotel_vanity_mirror",
                () -> new HotelVanityMirrorBlock(metalProperties()));
        public static final RegistrySupplier<HotelShowerEnclosureBlock> SHOWER_ENCLOSURE = register("hotel_glass_shower_enclosure",
                () -> new HotelShowerEnclosureBlock(metalProperties().sound(SoundType.GLASS)));
        public static final RegistrySupplier<HotelShowerEnclosureBlock> FIXED_SHOWER_GLASS = register("hotel_fixed_shower_glass_panel",
                () -> new HotelFixedShowerPanelBlock(metalProperties().sound(SoundType.GLASS)));
        public static final RegistrySupplier<HotelShowerFixtureBlock> SHOWER_FIXTURE = register("hotel_shower_head_controls",
                () -> new HotelShowerFixtureBlock(metalProperties()));
        public static final RegistrySupplier<HotelShowerFloorBlock> SHOWER_BASE = register("hotel_shower_floor_base",
                () -> new HotelShowerFloorBlock(true, metalProperties().sound(SoundType.STONE)));
        public static final RegistrySupplier<HotelShowerFloorBlock> SHOWER_BASE_PLAIN = register("hotel_shower_floor_base_plain",
                () -> new HotelShowerFloorBlock(false, metalProperties().sound(SoundType.STONE)));
        public static final RegistrySupplier<HotelBathtubBlock> BATHTUB = register("hotel_bathtub",
                () -> new HotelBathtubBlock(metalProperties().sound(SoundType.STONE)));
        public static final RegistrySupplier<ModernBathtubBlock> MODERN_BATHTUB = register("modern_bathtub",
                () -> new ModernBathtubBlock(metalProperties().sound(SoundType.STONE).pushReaction(PushReaction.BLOCK)));
        public static final RegistrySupplier<HotelToiletBlock> TOILET = register("hotel_toilet",
                () -> new HotelToiletBlock(metalProperties().sound(SoundType.STONE)));
        public static final RegistrySupplier<HotelBathroomAccessoryBlock> PAPER_HOLDER = register("hotel_toilet_paper_holder",
                () -> new HotelBathroomAccessoryBlock(HotelBathroomAccessoryBlock.Design.PAPER_HOLDER, metalProperties()));
        public static final RegistrySupplier<HotelBathroomAccessoryBlock> TOWEL_RAIL = register("hotel_towel_rail",
                () -> new HotelBathroomAccessoryBlock(HotelBathroomAccessoryBlock.Design.TOWEL_RAIL, metalProperties()));
        public static final RegistrySupplier<HotelBathroomAccessoryBlock> TOWEL_STACK = register("hotel_folded_towel_stack",
                () -> new HotelBathroomAccessoryBlock(HotelBathroomAccessoryBlock.Design.TOWEL_STACK, upholsteryProperties()));
        public static final RegistrySupplier<HotelBathrobeHookBlock> BATHROBE_HOOK = register("hotel_bathrobe_hook",
                () -> new HotelBathrobeHookBlock(upholsteryProperties()));
        public static final RegistrySupplier<HotelBathroomAccessoryBlock> TOILETRIES = register("hotel_toiletries_tray",
                () -> new HotelBathroomAccessoryBlock(HotelBathroomAccessoryBlock.Design.TOILETRIES, metalProperties().strength(.5F)));
        public static final RegistrySupplier<HotelBathroomAccessoryBlock> HAIR_DRYER = register("hotel_wall_hair_dryer",
                () -> new HotelBathroomAccessoryBlock(HotelBathroomAccessoryBlock.Design.HAIR_DRYER, metalProperties()));
        public static final RegistrySupplier<HotelBathroomBinBlock> TRASH_BIN = register("hotel_bathroom_trash_bin",
                () -> new HotelBathroomBinBlock(metalProperties()));
        public static final RegistrySupplier<HotelRoomDoorBlock> ROOM_DOOR = register("hotel_room_door",
                () -> new HotelRoomDoorBlock(woodProperties()));
        public static final RegistrySupplier<RoomNumberPlaqueBlock> ROOM_NUMBER_PLAQUE = register("room_number_plaque",
                () -> new RoomNumberPlaqueBlock(metalProperties().strength(.75F)));
        public static final RegistrySupplier<HotelElevatorDoorsBlock> ELEVATOR_DOORS = register("elevator_double_doors",
                () -> new HotelElevatorDoorsBlock(metalProperties()));
        public static final RegistrySupplier<HotelSingleElevatorDoorBlock> ELEVATOR_DOOR = register("elevator_door",
                () -> new HotelSingleElevatorDoorBlock(metalProperties().pushReaction(PushReaction.BLOCK)));
        public static final RegistrySupplier<HotelTripleElevatorDoorBlock> THREE_BLOCK_ELEVATOR_DOOR = register("three_block_elevator_door",
                () -> new HotelTripleElevatorDoorBlock(metalProperties().pushReaction(PushReaction.BLOCK)));
        public static final RegistrySupplier<HotelCorridorWallBlock> ELEVATOR_CALL_PANEL = register("elevator_call_panel",
                () -> new HotelCorridorWallBlock(HotelCorridorWallBlock.Design.CALL_PANEL, metalProperties().strength(.75F)));
        public static final RegistrySupplier<RoomNumberPlaqueBlock> ELEVATOR_INDICATOR = register("elevator_floor_indicator",
                () -> new RoomNumberPlaqueBlock(HotelCorridorWallBlock.Design.INDICATOR, metalProperties().strength(.75F)));
        public static final RegistrySupplier<RoomNumberPlaqueBlock> DIRECTIONAL_SIGN = register("corridor_directional_sign",
                () -> new RoomNumberPlaqueBlock(HotelCorridorWallBlock.Design.DIRECTION_SIGN, metalProperties()));
        public static final RegistrySupplier<HotelCorridorWallBlock> EVACUATION_MAP = register("fire_evacuation_map",
                () -> new HotelCorridorWallBlock(HotelCorridorWallBlock.Design.EVACUATION_MAP, metalProperties()));
        public static final RegistrySupplier<HotelServiceBlock> HOUSEKEEPING_CART = register("housekeeping_cart",
                () -> new HotelServiceBlock(HotelServiceBlock.Design.HOUSEKEEPING_CART, metalProperties()));
        public static final RegistrySupplier<HotelServiceBlock> LINEN_TROLLEY = register("linen_trolley",
                () -> new HotelServiceBlock(HotelServiceBlock.Design.LINEN_TROLLEY, metalProperties()));
        public static final RegistrySupplier<HotelCleaningCabinetBlock> CLEANING_CABINET = register("cleaning_supplies_cabinet",
                () -> new HotelCleaningCabinetBlock(metalProperties()));
        public static final RegistrySupplier<HotelCorridorWallBlock> WALL_ART = register("corridor_wall_art",
                () -> new HotelCorridorWallBlock(HotelCorridorWallBlock.Design.WALL_ART, woodProperties()));
        public static final RegistrySupplier<HotelRoomRugBlock> CARPET_RUNNER = register("corridor_carpet_runner",
                () -> new HotelRoomRugBlock(upholsteryProperties().strength(.2F)));
        public static final RegistrySupplier<HotelServiceBlock> WASHING_MACHINE = register("washing_machine",
                () -> new HotelServiceBlock(HotelServiceBlock.Design.WASHING_MACHINE, metalProperties()));
        public static final RegistrySupplier<HotelServiceBlock> DRYER = register("dryer",
                () -> new HotelServiceBlock(HotelServiceBlock.Design.DRYER, metalProperties()));
        public static final RegistrySupplier<IroningBoardBlock> IRONING_BOARD = register("ironing_board",
                () -> new IroningBoardBlock(metalProperties()));
        public static final RegistrySupplier<HotelRestroomBlock> LAUNDRY_BASKET = register("laundry_basket",
                () -> new HotelRestroomBlock(HotelRestroomBlock.Design.LAUNDRY_BASKET, woodProperties()));
        public static final RegistrySupplier<HotelJacuzziBlock> JACUZZI = register("jacuzzi",
                () -> new HotelJacuzziBlock(metalProperties().sound(SoundType.STONE)));
        public static final RegistrySupplier<HotelRestroomBlock> URINAL = register("urinal",
                () -> new HotelRestroomBlock(HotelRestroomBlock.Design.URINAL, metalProperties().sound(SoundType.STONE)));
        public static final RegistrySupplier<HotelRestroomBlock> URINAL_DIVIDER = register("urinal_divider",
                () -> new HotelRestroomBlock(HotelRestroomBlock.Design.URINAL_DIVIDER, metalProperties()));
        public static final RegistrySupplier<HotelRestroomBlock> HAND_DRYER = register("hand_dryer",
                () -> new HotelRestroomBlock(HotelRestroomBlock.Design.HAND_DRYER, metalProperties()));
        public static final RegistrySupplier<RestroomSpaModuleBlock> PUBLIC_SINK_COUNTER = register("public_sink_counter",
                () -> new RestroomSpaModuleBlock(RestroomSpaModuleBlock.Design.SINK_COUNTER, metalProperties().sound(SoundType.STONE)));
        public static final RegistrySupplier<RestroomSpaModuleBlock> RESTROOM_MIRROR = register("restroom_mirror",
                () -> new RestroomSpaModuleBlock(RestroomSpaModuleBlock.Design.MIRROR, metalProperties().sound(SoundType.GLASS)));
        public static final RegistrySupplier<RestroomSpaDecorationBlock> WALL_SOAP_DISPENSER = register("wall_soap_dispenser",
                () -> new RestroomSpaDecorationBlock(RestroomSpaDecorationBlock.Design.SOAP_DISPENSER, metalProperties()));
        public static final RegistrySupplier<RestroomSpaDecorationBlock> PAPER_TOWEL_DISPENSER = register("paper_towel_dispenser",
                () -> new RestroomSpaDecorationBlock(RestroomSpaDecorationBlock.Design.PAPER_TOWEL_DISPENSER, metalProperties()));
        public static final RegistrySupplier<RestroomSpaDecorationBlock> RESTROOM_TRASH_BIN = register("restroom_trash_bin",
                () -> new RestroomSpaDecorationBlock(RestroomSpaDecorationBlock.Design.TRASH_BIN, metalProperties()));
        public static final RegistrySupplier<RestroomSpaDecorationBlock> HEATED_TOWEL_RACK = register("heated_towel_rack",
                () -> new RestroomSpaDecorationBlock(RestroomSpaDecorationBlock.Design.HEATED_TOWEL_RACK, metalProperties()));
        public static final RegistrySupplier<RestroomSpaDecorationBlock> RESTROOM_SIGN_WOMEN = register("restroom_sign_women",
                () -> new RestroomSpaDecorationBlock(RestroomSpaDecorationBlock.Design.SIGN_WOMEN, metalProperties().strength(.75F)));
        public static final RegistrySupplier<RestroomSpaDecorationBlock> RESTROOM_SIGN_MEN = register("restroom_sign_men",
                () -> new RestroomSpaDecorationBlock(RestroomSpaDecorationBlock.Design.SIGN_MEN, metalProperties().strength(.75F)));
        public static final RegistrySupplier<RestroomSpaDecorationBlock> RESTROOM_SIGN_ACCESSIBLE = register("restroom_sign_accessible",
                () -> new RestroomSpaDecorationBlock(RestroomSpaDecorationBlock.Design.SIGN_ACCESSIBLE, metalProperties().strength(.75F)));
        public static final RegistrySupplier<RestroomSpaWideBlock> MASSAGE_TABLE = register("massage_table",
                () -> new RestroomSpaWideBlock(RestroomSpaWideBlock.Design.MASSAGE_TABLE, woodProperties()));
        public static final RegistrySupplier<SaunaBenchBlock> SAUNA_BENCH = register("sauna_bench",
                () -> new SaunaBenchBlock(woodProperties()));
        public static final RegistrySupplier<RestroomSpaDecorationBlock> SAUNA_HEATER = register("sauna_heater",
                () -> new RestroomSpaDecorationBlock(RestroomSpaDecorationBlock.Design.SAUNA_HEATER, metalProperties()));

        public static final RegistrySupplier<HotelPoolFixtureBlock> POOL_WATERFALL = register("pool_waterfall",
                () -> new HotelPoolFixtureBlock(HotelPoolFixtureBlock.Design.WATERFALL, metalProperties()));
        public static final RegistrySupplier<PoolOverflowDrainBlock> POOL_OVERFLOW_DRAIN = register("pool_overflow_drain",
                () -> new PoolOverflowDrainBlock(metalProperties().strength(1.5F)));
        public static final RegistrySupplier<SwimmingPoolLadderBlock> SWIMMING_POOL_LADDER = register("swimming_pool_ladder",
                () -> new SwimmingPoolLadderBlock(metalProperties()));
        public static final RegistrySupplier<PoolsideShowerBlock> POOLSIDE_SHOWER = register("poolside_shower",
                () -> new PoolsideShowerBlock(metalProperties()));
        public static final RegistrySupplier<HotelSunLoungerBlock> SUN_LOUNGER = register("sun_lounger",
                () -> new HotelSunLoungerBlock(woodProperties()));
        public static final RegistrySupplier<HotelPoolFixtureBlock> POOL_UMBRELLA = register("pool_umbrella",
                () -> new HotelPoolFixtureBlock(HotelPoolFixtureBlock.Design.UMBRELLA, upholsteryProperties()));

        private static BlockBehaviour.Properties woodProperties() {
            return BlockBehaviour.Properties.of().strength(2.0F).sound(SoundType.WOOD).noOcclusion();
        }
        private static BlockBehaviour.Properties metalProperties() {
            return BlockBehaviour.Properties.of().strength(2.0F).sound(SoundType.METAL).noOcclusion();
        }
        private static BlockBehaviour.Properties upholsteryProperties() {
            return BlockBehaviour.Properties.of().strength(1.0F).sound(SoundType.WOOL).noOcclusion();
        }
        private Hotel() { }
        private static void initialize() { }
    }

    public static final class Pharmacy {
        public static final RegistrySupplier<PharmacyFixtureBlock> SIGN = register("pharmacy_sign",
                () -> new PharmacyFixtureBlock(PharmacyFixtureBlock.Design.SIGN, properties()));
        public static final RegistrySupplier<PharmacyFixtureBlock> COUNTER = register("pharmacy_counter",
                () -> new PharmacyFixtureBlock(PharmacyFixtureBlock.Design.COUNTER, properties()));
        public static final RegistrySupplier<MedicalSupplyCabinetBlock> MEDICINE_WALL_SHELF = register("medicine_wall_shelf",
                () -> new MedicalSupplyCabinetBlock(properties()));
        public static final RegistrySupplier<HospitalEquipmentBlock> OTC_DISPLAY_SHELF = register("otc_display_shelf",
                () -> new HospitalEquipmentBlock(HospitalEquipmentBlock.Design.STERILE_CABINET, properties()));
        public static final RegistrySupplier<PharmacyGlassDisplayBlock> GLASS_DISPLAY = register("pharmacy_glass_display",
                () -> new PharmacyGlassDisplayBlock(properties()));
        public static final RegistrySupplier<MedicalSupplyCabinetBlock> DRAWER_CABINET = register("pharmacy_drawer_cabinet",
                () -> new MedicalSupplyCabinetBlock(properties()));
        public static final RegistrySupplier<PharmacyCabinetBlock> REFRIGERATOR = register("pharmacy_refrigerator",
                () -> new PharmacyCabinetBlock(PharmacyCabinetBlock.Style.REFRIGERATOR, properties()));
        public static final RegistrySupplier<PharmacyFixtureBlock> PREPARATION_STATION = register("prescription_preparation_station",
                () -> new PharmacyFixtureBlock(PharmacyFixtureBlock.Design.PREPARATION, properties()));
        public static final RegistrySupplier<PillCountingStationBlock> PILL_COUNTING_STATION = register("pill_counting_station",
                () -> new PillCountingStationBlock(properties()));
        public static final RegistrySupplier<PharmacyCabinetBlock> SECURED_CABINET = register("secured_medicine_cabinet",
                () -> new PharmacyCabinetBlock(PharmacyCabinetBlock.Style.SECURED, properties()));
        public static final RegistrySupplier<PharmacyAccessoryBlock> PROMOTIONAL_STAND = register("pharmacy_promotional_stand",
                () -> new PharmacyAccessoryBlock(PharmacyAccessoryBlock.Style.PROMOTIONAL, properties()));
        public static final RegistrySupplier<PharmacyAccessoryBlock> MEDICINE_STACK = register("medicine_bottle_box_stack",
                () -> new PharmacyAccessoryBlock(PharmacyAccessoryBlock.Style.MEDICINE_STACK,
                        properties().strength(.5F).sound(SoundType.WOOD)));
        public static final RegistrySupplier<PharmacyKioskBlock> QUEUE_TICKET_DISPENSER = register("queue_ticket_dispenser",
                () -> new PharmacyKioskBlock(PharmacyKioskBlock.Style.QUEUE_TICKET, properties()));
        public static final RegistrySupplier<PharmacyKioskBlock> BLOOD_PRESSURE_KIOSK = register("blood_pressure_kiosk",
                () -> new PharmacyKioskBlock(PharmacyKioskBlock.Style.BLOOD_PRESSURE, properties()));
        public static final RegistrySupplier<PharmacyAccessoryBlock> DELIVERY_CART = register("pharmacy_delivery_cart",
                () -> new PharmacyAccessoryBlock(PharmacyAccessoryBlock.Style.DELIVERY_CART, properties()));
        public static final RegistrySupplier<PharmacyKioskBlock> INFORMATION_BOARD = register("pharmacy_information_board",
                () -> new PharmacyKioskBlock(PharmacyKioskBlock.Style.INFORMATION_BOARD, properties()));

        private static BlockBehaviour.Properties properties() {
            return BlockBehaviour.Properties.of().strength(2.0F).sound(SoundType.METAL).noOcclusion();
        }
        private Pharmacy() { }
        private static void initialize() { }
    }

    public static final class Hospital {
        public static final RegistrySupplier<MicroscopeBlock> MICROSCOPE = register("microscope",
                () -> new MicroscopeBlock(metalProperties()));
        public static final RegistrySupplier<MorgueDrawerBlock> MORGUE_DRAWER = register("morgue_drawer",
                () -> new MorgueDrawerBlock(metalProperties()));
        public static final RegistrySupplier<HospitalAutopsyTableBlock> AUTOPSY_TABLE = register("autopsy_table",
                () -> new HospitalAutopsyTableBlock(metalProperties()));
        public static final RegistrySupplier<HospitalLabCountertopBlock> BENCHTOP_CENTRIFUGE = register("benchtop_centrifuge",
                () -> new HospitalLabCountertopBlock(HospitalLabCountertopBlock.Design.CENTRIFUGE, metalProperties()));
        public static final RegistrySupplier<HospitalLabCountertopBlock> SAMPLE_TUBE_RACK = register("sample_tube_rack",
                () -> new HospitalLabCountertopBlock(HospitalLabCountertopBlock.Design.TUBE_RACK, metalProperties()));
        public static final RegistrySupplier<HospitalSampleRefrigeratorBlock> SAMPLE_REFRIGERATOR = register("sample_refrigerator",
                () -> new HospitalSampleRefrigeratorBlock(metalProperties()));
        public static final RegistrySupplier<HospitalBedBlock> BED = register("hospital_bed",
                () -> new HospitalBedBlock(metalProperties()));
        public static final RegistrySupplier<HospitalEquipmentBlock> PATIENT_MONITOR = register("patient_monitor",
                () -> new HospitalEquipmentBlock(HospitalEquipmentBlock.Design.MONITOR, metalProperties()));
        public static final RegistrySupplier<HospitalEquipmentBlock> IV_STAND = register("iv_stand",
                () -> new HospitalEquipmentBlock(HospitalEquipmentBlock.Design.IV, metalProperties()));
        public static final RegistrySupplier<HospitalBedsideCabinetBlock> BEDSIDE_CABINET = register("hospital_bedside_cabinet",
                () -> new HospitalBedsideCabinetBlock(metalProperties()));
        public static final RegistrySupplier<MedicalPrivacyCurtainBlock> PRIVACY_CURTAIN = register("medical_privacy_curtain",
                () -> new MedicalPrivacyCurtainBlock(BlockBehaviour.Properties.of().strength(1.0F).sound(SoundType.WOOL).noOcclusion()));
        public static final RegistrySupplier<HospitalWheelchairBlock> WHEELCHAIR = register("wheelchair",
                () -> new HospitalWheelchairBlock(metalProperties()));
        public static final RegistrySupplier<HospitalTreatmentTableBlock> EXAMINATION_TABLE = register("examination_table",
                () -> new HospitalTreatmentTableBlock(HospitalTreatmentTableBlock.Design.EXAMINATION, metalProperties()));
        public static final RegistrySupplier<HospitalTreatmentCartBlock> INSTRUMENT_TROLLEY = register("medical_instrument_trolley",
                () -> new HospitalTreatmentCartBlock(HospitalTreatmentCartBlock.Design.INSTRUMENTS, metalProperties()));
        public static final RegistrySupplier<HospitalTreatmentTableBlock> STRETCHER = register("hospital_stretcher",
                () -> new HospitalTreatmentTableBlock(HospitalTreatmentTableBlock.Design.STRETCHER, metalProperties()));
        public static final RegistrySupplier<HospitalTreatmentCartBlock> DEFIBRILLATOR_CART = register("defibrillator_cart",
                () -> new HospitalTreatmentCartBlock(HospitalTreatmentCartBlock.Design.DEFIBRILLATOR, metalProperties()));
        public static final RegistrySupplier<HospitalEquipmentBlock> SUPPLY_CABINET = register("medical_supply_cabinet",
                () -> new MedicalSupplyCabinetBlock(metalProperties()));
        public static final RegistrySupplier<NurseStationCounterBlock> NURSE_COUNTER = register("nurse_station_counter",
                () -> new NurseStationCounterBlock(metalProperties()));
        public static final RegistrySupplier<HospitalDepartmentSignBlock> DEPARTMENT_SIGN = register("hospital_department_sign",
                () -> new HospitalDepartmentSignBlock(metalProperties()));
        public static final RegistrySupplier<SurgicalTableBlock> SURGICAL_TABLE = register("surgical_table",
                () -> new SurgicalTableBlock(metalProperties()));
        public static final RegistrySupplier<SurgicalCeilingLightBlock> SURGICAL_LIGHT = register("surgical_ceiling_light",
                () -> new SurgicalCeilingLightBlock(metalProperties().lightLevel(
                        state -> com.craftdistrict.lighting.LightControls.emission(state, 15))));
        public static final RegistrySupplier<HospitalTreatmentCartBlock> ANESTHESIA_MACHINE = register("anesthesia_machine",
                () -> new HospitalTreatmentCartBlock(HospitalTreatmentCartBlock.Design.ANESTHESIA, metalProperties()));
        public static final RegistrySupplier<MedicalImagingDisplayBlock> IMAGING_DISPLAY = register("medical_imaging_display",
                () -> new MedicalImagingDisplayBlock(metalProperties()));
        public static final RegistrySupplier<HospitalEquipmentBlock> STERILE_CABINET = register("sterile_equipment_cabinet",
                () -> new SterileEquipmentCabinetBlock(metalProperties()));
        public static final RegistrySupplier<HospitalTreatmentCartBlock> INSTRUMENT_TRAY = register("instrument_tray_table",
                () -> new HospitalTreatmentCartBlock(HospitalTreatmentCartBlock.Design.TRAY, metalProperties()));
        public static final RegistrySupplier<HospitalWideBlock> BED_HEAD_PANEL = register("medical_bed_head_panel",
                () -> new HospitalWideBlock(HospitalWideBlock.Design.HEAD_PANEL, metalProperties()));
        public static final RegistrySupplier<HospitalWideBlock> RECEPTION_DESK = register("hospital_reception_desk",
                () -> new HospitalWideBlock(HospitalWideBlock.Design.RECEPTION, metalProperties()));
        public static final RegistrySupplier<HospitalUtilityBlock> CRASH_CART = register("emergency_crash_cart",
                () -> new HospitalUtilityBlock(HospitalUtilityBlock.Design.CRASH_CART, metalProperties()));
        public static final RegistrySupplier<HospitalUtilityBlock> HANDWASH_STATION = register("hospital_handwash_station",
                () -> new HospitalUtilityBlock(HospitalUtilityBlock.Design.HANDWASH, metalProperties()));
        public static final RegistrySupplier<OverbedTableBlock> OVERBED_TABLE = register("overbed_table",
                () -> new OverbedTableBlock(metalProperties()));
        public static final RegistrySupplier<HospitalUtilityBlock> SANITIZER_DISPENSER = register("sanitizer_dispenser",
                () -> new HospitalUtilityBlock(HospitalUtilityBlock.Design.SANITIZER, metalProperties()));
        public static final RegistrySupplier<HospitalRadiologyBlock.Mri> MRI_SCANNER = register("mri_scanner",
                () -> new HospitalRadiologyBlock.Mri(metalProperties()));
        public static final RegistrySupplier<HospitalRadiologyBlock.Ct> CT_SCANNER = register("ct_scanner",
                () -> new HospitalRadiologyBlock.Ct(metalProperties()));
        public static final RegistrySupplier<HospitalRadiologyBlock.Console> RADIOLOGY_CONSOLE = register("radiology_control_console",
                () -> new HospitalRadiologyBlock.Console(metalProperties()));
        public static final RegistrySupplier<HospitalRadiologyBlock.ApronRack> LEAD_APRON_RACK = register("lead_apron_rack",
                () -> new HospitalRadiologyBlock.ApronRack(metalProperties()));
        public static final RegistrySupplier<HospitalRadiologyBlock.MobileXray> MOBILE_XRAY_MACHINE = register("mobile_xray_machine",
                () -> new HospitalRadiologyBlock.MobileXray(metalProperties()));
        public static final RegistrySupplier<HospitalRadiologyBlock.CArm> C_ARM_XRAY_MACHINE = register("c_arm_xray_machine",
                () -> new HospitalRadiologyBlock.CArm(metalProperties()));
        public static final RegistrySupplier<HospitalRadiologyBlock.Ultrasound> ULTRASOUND_MACHINE = register("ultrasound_machine",
                () -> new HospitalRadiologyBlock.Ultrasound(metalProperties()));
        public static final RegistrySupplier<HospitalRadiologyBlock.Mammography> MAMMOGRAPHY_MACHINE = register("mammography_machine",
                () -> new HospitalRadiologyBlock.Mammography(metalProperties()));
        public static final RegistrySupplier<HospitalClinicalBlock.Autoclave> AUTOCLAVE = register("autoclave",
                () -> new HospitalClinicalBlock.Autoclave(metalProperties()));
        public static final RegistrySupplier<HospitalClinicalBlock.Endoscopy> ENDOSCOPY_UNIT = register("endoscopy_unit",
                () -> new HospitalClinicalBlock.Endoscopy(metalProperties()));
        public static final RegistrySupplier<HospitalClinicalBlock.Electrosurgical> ELECTROSURGICAL_UNIT = register("electrosurgical_unit",
                () -> new HospitalClinicalBlock.Electrosurgical(metalProperties()));
        public static final RegistrySupplier<HospitalClinicalBlock.Ekg> EKG_MACHINE = register("ekg_machine",
                () -> new HospitalClinicalBlock.Ekg(metalProperties()));
        public static final RegistrySupplier<HospitalClinicalBlock.Incubator> INCUBATOR = register("incubator",
                () -> new HospitalClinicalBlock.Incubator(metalProperties()));
        public static final RegistrySupplier<HospitalClinicalBlock.DentalChair> DENTAL_CHAIR = register("dental_chair",
                () -> new HospitalClinicalBlock.DentalChair(metalProperties()));

        private static BlockBehaviour.Properties metalProperties() {
            return BlockBehaviour.Properties.of().strength(2.0F).sound(SoundType.METAL).noOcclusion();
        }
        private Hospital() { }
        private static void initialize() { }
    }

    public static final class Office {
        public static final RegistrySupplier<CollectionAccentBlock> NOTICE_BOARD = register("notice_board",
                () -> new CollectionAccentBlock(CollectionAccentBlock.Design.NOTICE_BOARD,
                        BlockBehaviour.Properties.of().strength(.7F).sound(SoundType.WOOD).noOcclusion()));
        public static final RegistrySupplier<CollectionAccentBlock> POST_IT_NOTES = register("post_it_notes",
                () -> new CollectionAccentBlock(CollectionAccentBlock.Design.POST_IT_NOTES,
                        BlockBehaviour.Properties.of().instabreak().sound(SoundType.WOOL).noOcclusion()));
        public static final RegistrySupplier<OfficeFurnitureBlock> WORKSTATION = register("office_workstation",
                () -> new OfficeFurnitureBlock(OfficeFurnitureBlock.Design.WORKSTATION, metalProperties()));
        public static final RegistrySupplier<OfficeCubicleBlock> CUBICLE = register("office_cubicle",
                () -> new OfficeCubicleBlock(metalProperties()));
        public static final RegistrySupplier<OfficeFurnitureBlock> EXECUTIVE_DESK = register("executive_desk",
                () -> new OfficeFurnitureBlock(OfficeFurnitureBlock.Design.EXECUTIVE, woodProperties()));
        public static final RegistrySupplier<OfficeConnectedBlock> CONFERENCE_TABLE = register("conference_table",
                () -> new ConferenceTableBlock(OfficeConnectedBlock.Design.CONFERENCE, woodProperties()));
        public static final RegistrySupplier<OfficeConnectedBlock> CONFERENCE_TABLE_CENTER = register("conference_table_center",
                () -> new ConferenceTableBlock(OfficeConnectedBlock.Design.CONFERENCE_CENTER, woodProperties()));
        public static final RegistrySupplier<OfficeFurnitureBlock> RECEPTION_DESK = register("office_reception_desk",
                () -> new OfficeFurnitureBlock(OfficeFurnitureBlock.Design.RECEPTION, woodProperties()));
        public static final RegistrySupplier<OfficeBoardBlock> PRESENTATION_SCREEN = register("presentation_screen",
                () -> new OfficeBoardBlock(OfficeBoardBlock.Design.SCREEN, metalProperties()));
        public static final RegistrySupplier<OfficeBoardBlock> MOBILE_WHITEBOARD = register("mobile_whiteboard",
                () -> new OfficeBoardBlock(OfficeBoardBlock.Design.WHITEBOARD, metalProperties()));
        public static final RegistrySupplier<OfficeSpeakerBlock> CONFERENCE_SPEAKER = register("conference_speaker",
                () -> new OfficeSpeakerBlock(metalProperties()));
        public static final RegistrySupplier<AcousticDividerBlock> ACOUSTIC_DIVIDER = register("acoustic_divider",
                () -> new AcousticDividerBlock(metalProperties()));
        public static final RegistrySupplier<OfficeLoungeSofaBlock> LOUNGE_SOFA = register("office_lounge_sofa",
                () -> new OfficeLoungeSofaBlock(woodProperties()));
        public static final RegistrySupplier<OfficePropBlock> COFFEE_TABLE = register("coffee_table",
                () -> new OfficePropBlock(OfficePropBlock.Design.COFFEE_TABLE, woodProperties()));
        public static final RegistrySupplier<OfficeMagazineRackBlock> MAGAZINE_RACK = register("magazine_rack",
                () -> new OfficeMagazineRackBlock(metalProperties()));
        public static final RegistrySupplier<OfficePlanterBlock> PLANTER = register("office_planter",
                () -> new OfficePlanterBlock(woodProperties()));
        public static final RegistrySupplier<OfficePropBlock> PRINTER = register("office_printer",
                () -> new OfficePropBlock(OfficePropBlock.Design.PRINTER, metalProperties()));
        public static final RegistrySupplier<OfficeFurnitureBlock> WATER_COOLER = register("water_cooler",
                () -> new OfficeFurnitureBlock(OfficeFurnitureBlock.Design.WATER_COOLER, metalProperties()));
        public static final RegistrySupplier<OfficeFurnitureBlock> SERVER_RACK = register("server_rack",
                () -> new OfficeFurnitureBlock(OfficeFurnitureBlock.Design.SERVER_RACK, metalProperties()));
        public static final RegistrySupplier<OfficeTurnstileBlock> SECURITY_TURNSTILE = register("office_security_turnstile",
                () -> new OfficeTurnstileBlock(metalProperties().dynamicShape()));
        public static final RegistrySupplier<OfficeTurnstileFixtureBlock.EndPost> SECURITY_TURNSTILE_END_POST = register("office_security_turnstile_end_post",
                () -> new OfficeTurnstileFixtureBlock.EndPost(metalProperties()));
        public static final RegistrySupplier<OfficeTurnstileSideBarrierBlock> SECURITY_TURNSTILE_SIDE_BARRIER = register("office_security_turnstile_side_barrier",
                () -> new OfficeTurnstileSideBarrierBlock(metalProperties()));
        public static final RegistrySupplier<OfficeFurnitureBlock> MAIL_SORTING_CABINET = register("mail_sorting_cabinet",
                () -> new OfficeModularFurnitureBlock(OfficeFurnitureBlock.Design.MAIL_SORTER, woodProperties()));
        public static final RegistrySupplier<OfficeFurnitureBlock> SNACK_VENDING_MACHINE = register("snack_vending_machine",
                () -> new OfficeFurnitureBlock(OfficeFurnitureBlock.Design.VENDING, metalProperties()));
        public static final RegistrySupplier<OfficeFurnitureBlock> DRINK_VENDING_MACHINE = register("drink_vending_machine",
                () -> new OfficeFurnitureBlock(OfficeFurnitureBlock.Design.VENDING, metalProperties()));
        public static final RegistrySupplier<OfficeFurnitureBlock> MIXED_VENDING_MACHINE = register("mixed_vending_machine",
                () -> new OfficeFurnitureBlock(OfficeFurnitureBlock.Design.VENDING, metalProperties()));
        public static final RegistrySupplier<OfficeFurnitureBlock> CLASSIC_COLA_VENDING_MACHINE = register("classic_cola_vending_machine",
                () -> new OfficeFurnitureBlock(OfficeFurnitureBlock.Design.CLASSIC_COLA_VENDING_MACHINE, metalProperties()));
        public static final RegistrySupplier<OfficeFurnitureBlock> SODA_VENDING_MACHINE = register("soda_vending_machine",
                () -> new OfficeFurnitureBlock(OfficeFurnitureBlock.Design.SODA_VENDING_MACHINE, metalProperties()));
        public static final RegistrySupplier<OfficeBookshelfBlock> BOOKSHELF = register("office_bookshelf",
                () -> new OfficeBookshelfBlock(woodProperties()));
        public static final RegistrySupplier<OfficeFurnitureBlock> COAT_RACK = register("coat_rack",
                () -> new OfficeFurnitureBlock(OfficeFurnitureBlock.Design.COAT_RACK, woodProperties()));
        public static final RegistrySupplier<OfficeFurnitureBlock> RECYCLING_STATION = register("office_recycling_station",
                () -> new OfficeFurnitureBlock(OfficeFurnitureBlock.Design.RECYCLING, metalProperties()));
        public static final RegistrySupplier<OfficeBadgeReaderBlock> EMPLOYEE_BADGE_READER = register("employee_badge_reader",
                () -> new OfficeBadgeReaderBlock(metalProperties()));
        public static final RegistrySupplier<OfficeFurnitureBlock> SUPPLY_CABINET = register("office_supply_cabinet",
                () -> new OfficeModularFurnitureBlock(OfficeFurnitureBlock.Design.SUPPLY_CABINET, woodProperties()));
        public static final RegistrySupplier<OfficeKitchenetteCounterBlock> KITCHENETTE_BASE_COUNTER = register("office_kitchenette_base_counter",
                () -> new OfficeKitchenetteCounterBlock(metalProperties()));
        public static final RegistrySupplier<OfficeWallUnitBlock> KITCHENETTE_WALL_COUNTER = register("office_kitchenette_wall_counter",
                () -> new OfficeWallUnitBlock(OfficeWallUnitBlock.Kind.CABINET, metalProperties()));
        public static final RegistrySupplier<OfficeWallUnitBlock> WINDOW_BLINDS = register("office_window_blinds",
                () -> new OfficeWallUnitBlock(OfficeWallUnitBlock.Kind.BLINDS, metalProperties()));
        public static final RegistrySupplier<OfficeGlassPartitionBlock> GLASS_PARTITION = register("glass_office_partition",
                () -> new OfficeGlassPartitionBlock(glassProperties()));
        public static final RegistrySupplier<OfficeGlassDoorBlock> GLASS_PARTITION_DOOR = register("glass_office_partition_door",
                () -> new OfficeGlassDoorBlock(glassProperties()));

        private static BlockBehaviour.Properties metalProperties() {
            return BlockBehaviour.Properties.of().strength(2.0F).sound(SoundType.METAL).noOcclusion();
        }
        private static BlockBehaviour.Properties woodProperties() {
            return BlockBehaviour.Properties.of().strength(2.0F).sound(SoundType.WOOD).noOcclusion();
        }
        private static BlockBehaviour.Properties glassProperties() {
            return BlockBehaviour.Properties.of().strength(1.5F).sound(SoundType.GLASS).noOcclusion();
        }
        private Office() { }
        private static void initialize() { }
    }

    public static final class Survival {
        public static final RegistrySupplier<AssemblyStationBlock> ASSEMBLY_STATION = register("assembly_station",
                () -> new AssemblyStationBlock(BlockBehaviour.Properties.of()
                        .strength(2.5F).sound(SoundType.WOOD).noOcclusion()));

        private Survival() { }

        private static void initialize() { }
    }

    public static final class Restaurant {
        public static final RegistrySupplier<DriveThruMenuBoardBlock> DRIVE_THRU_MENU_BOARD = register("drive_thru_menu_board",
                () -> new DriveThruMenuBoardBlock(BlockBehaviour.Properties.of().strength(2F).sound(SoundType.METAL)
                        .noOcclusion().pushReaction(PushReaction.BLOCK)));
        public static final RegistrySupplier<DriveThruSpeakerBlock> DRIVE_THRU_SPEAKER = register("drive_thru_speaker",
                () -> new DriveThruSpeakerBlock(BlockBehaviour.Properties.of().strength(1.6F).sound(SoundType.METAL)
                        .noOcclusion().pushReaction(PushReaction.BLOCK)));
        public static final RegistrySupplier<DiningTableBlock> SQUARE_DINING_TABLE = register("square_dining_table",
                () -> new DiningTableBlock(DiningTableBlock.Design.SQUARE, woodProperties()));
        public static final RegistrySupplier<DiningTableBlock> ROUND_CAFE_TABLE = register("round_cafe_table",
                () -> new DiningTableBlock(DiningTableBlock.Design.CAFE, woodProperties()));
        public static final RegistrySupplier<DiningTableBlock> HIGH_BAR_TABLE = register("high_bar_table",
                () -> new DiningTableBlock(DiningTableBlock.Design.BAR, metalProperties()));
        public static final RegistrySupplier<ModularDiningTableBlock> WOODEN_MODULAR_TABLE = register("wooden_modular_table",
                () -> new ModularDiningTableBlock(woodProperties()));
        public static final RegistrySupplier<ModularDiningTableBlock> INDUSTRIAL_MODULAR_TABLE = register("industrial_modular_table",
                () -> new ModularDiningTableBlock(metalProperties()));
        public static final RegistrySupplier<ModularDiningTableBlock> DINER_MODULAR_TABLE = register("diner_modular_table",
                () -> new ModularDiningTableBlock(metalProperties()));
        public static final RegistrySupplier<ModularDiningTableBlock> TABLECLOTH_MODULAR_TABLE = register("tablecloth_modular_table",
                () -> new TableclothTableBlock(woodProperties()));
        public static final RegistrySupplier<RestaurantSeatBlock> WOODEN_DINING_CHAIR = register("wooden_dining_chair",
                () -> new RestaurantSeatBlock(RestaurantSeatBlock.Design.WOODEN, woodProperties()));
        public static final RegistrySupplier<RestaurantSeatBlock> MODERN_DINING_CHAIR = register("modern_dining_chair",
                () -> new RestaurantSeatBlock(RestaurantSeatBlock.Design.MODERN, metalProperties()));
        public static final RegistrySupplier<RestaurantSeatBlock> CUSHIONED_DINING_CHAIR = register("cushioned_dining_chair",
                () -> new RestaurantSeatBlock(RestaurantSeatBlock.Design.CUSHIONED, woodProperties()));
        public static final RegistrySupplier<RestaurantSeatBlock> DINER_CHAIR = register("diner_chair",
                () -> new RestaurantSeatBlock(RestaurantSeatBlock.Design.DINER, metalProperties()));
        public static final RegistrySupplier<RestaurantSeatBlock> INDUSTRIAL_BAR_STOOL = register("industrial_bar_stool",
                () -> new RestaurantSeatBlock(RestaurantSeatBlock.Design.BAR_STOOL, metalProperties()));
        public static final RegistrySupplier<RestaurantSeatBlock> CUSHIONED_BAR_CHAIR = register("cushioned_bar_chair",
                () -> new RestaurantSeatBlock(RestaurantSeatBlock.Design.BAR_CHAIR, woodProperties()));
        public static final RegistrySupplier<ConnectedRestaurantSeatBlock> DINER_BOOTH_SEAT = register("diner_booth_seat",
                () -> new ConnectedRestaurantSeatBlock(RestaurantSeatBlock.Design.DINER_BOOTH, metalProperties()));
        public static final RegistrySupplier<ConnectedRestaurantSeatBlock> MODERN_BOOTH_SEAT = register("modern_booth_seat",
                () -> new ConnectedRestaurantSeatBlock(RestaurantSeatBlock.Design.MODERN_BOOTH, woodProperties()));
        public static final RegistrySupplier<ConnectedRestaurantSeatBlock> WOODEN_DINING_BENCH = register("wooden_dining_bench",
                () -> new ConnectedRestaurantSeatBlock(RestaurantSeatBlock.Design.BENCH, woodProperties()));
        public static final RegistrySupplier<RestaurantKitchenBlock> COMMERCIAL_COOKING_RANGE = register("commercial_cooking_range",
                () -> new RestaurantKitchenBlock(RestaurantKitchenBlock.Equipment.RANGE, metalProperties()));
        public static final RegistrySupplier<KitchenExhaustHoodBlock> KITCHEN_EXHAUST_HOOD = register("kitchen_exhaust_hood",
                () -> new KitchenExhaustHoodBlock(metalProperties()));
        public static final RegistrySupplier<KitchenExhaustDuctBlock> KITCHEN_EXHAUST_DUCT = register("kitchen_exhaust_duct",
                () -> new KitchenExhaustDuctBlock(metalProperties()));
        public static final RegistrySupplier<RestaurantKitchenBlock> COMMERCIAL_DEEP_FRYER = register("commercial_deep_fryer",
                () -> new RestaurantKitchenBlock(RestaurantKitchenBlock.Equipment.FRYER, metalProperties()));
        public static final RegistrySupplier<RestaurantKitchenBlock> COMMERCIAL_GRIDDLE = register("commercial_griddle",
                () -> new RestaurantKitchenBlock(RestaurantKitchenBlock.Equipment.GRIDDLE, metalProperties()));
        public static final RegistrySupplier<RestaurantKitchenBlock> STAINLESS_STEEL_PREP_TABLE = register("stainless_steel_prep_table",
                () -> new StainlessSteelPrepTableBlock(metalProperties()));
        public static final RegistrySupplier<RestaurantKitchenBlock> KITCHEN_SINK_STATION = register("kitchen_sink_station",
                () -> new RestaurantKitchenBlock(RestaurantKitchenBlock.Equipment.SINK, metalProperties()));
        public static final RegistrySupplier<RestaurantServiceCounterBlock> RESTAURANT_SERVICE_COUNTER = register("restaurant_service_counter",
                () -> new RestaurantServiceCounterBlock(woodProperties()));
        public static final RegistrySupplier<RestaurantHostStandBlock> RESTAURANT_HOST_STAND = register("restaurant_host_stand",
                () -> new RestaurantHostStandBlock(woodProperties()));
        public static final RegistrySupplier<CommercialExpansionBlock> SALAD_BAR_COUNTER = register("salad_bar_counter",
                () -> new CommercialExpansionBlock(CommercialExpansionBlock.Design.SALAD_BAR, metalProperties()));
        public static final RegistrySupplier<CommercialExpansionBlock> HOT_BUFFET_SERVING_STATION = register("hot_buffet_serving_station",
                () -> new CommercialExpansionBlock(CommercialExpansionBlock.Design.HOT_BUFFET, metalProperties()));
        public static final RegistrySupplier<RestaurantServicePropBlock> FOOD_PICKUP_COUNTER = register("food_pickup_counter",
                () -> new RestaurantServicePropBlock(RestaurantServicePropBlock.Design.PICKUP_COUNTER, metalProperties()));
        public static final RegistrySupplier<RestaurantServicePropBlock> RESTAURANT_POS_TERMINAL = register("restaurant_pos_terminal",
                () -> new RestaurantServicePropBlock(RestaurantServicePropBlock.Design.POS_TERMINAL, metalProperties()));
        public static final RegistrySupplier<RestaurantServingCartBlock> RESTAURANT_SERVING_CART = register("restaurant_serving_cart",
                () -> new RestaurantServingCartBlock(metalProperties()));
        public static final RegistrySupplier<RestaurantServiceWallBlock> PLATE_CUTLERY_RACK = register("plate_cutlery_rack",
                () -> new RestaurantServiceWallBlock(RestaurantServiceWallBlock.Design.PLATE_CUTLERY_RACK, metalProperties()));
        public static final RegistrySupplier<RestaurantServicePropBlock> BEVERAGE_DISPENSER = register("beverage_dispenser",
                () -> new RestaurantServicePropBlock(RestaurantServicePropBlock.Design.BEVERAGE_DISPENSER, metalProperties()));
        public static final RegistrySupplier<RestaurantServicePropBlock> BLENDER = register("blender",
                () -> new RestaurantServicePropBlock(RestaurantServicePropBlock.Design.BLENDER, metalProperties()));
        public static final RegistrySupplier<RestaurantServicePropBlock> DISPOSABLE_CUPS = register("stack_of_disposable_cups",
                () -> new RestaurantServicePropBlock(RestaurantServicePropBlock.Design.DISPOSABLE_CUPS,
                        metalProperties().strength(.5F).sound(SoundType.WOOL)));
        public static final RegistrySupplier<RestaurantServicePropBlock> SOFT_DRINK_DISPENSER = register("soft_drink_dispenser",
                () -> new RestaurantServicePropBlock(RestaurantServicePropBlock.Design.SOFT_DRINK_DISPENSER, metalProperties()));
        public static final RegistrySupplier<RestaurantServicePropBlock> CONDIMENT_STATION = register("condiment_station",
                () -> new RestaurantServicePropBlock(RestaurantServicePropBlock.Design.CONDIMENT_STATION, woodProperties()));
        public static final RegistrySupplier<RestaurantServicePropBlock> UTENSIL_CONDIMENT_STATION = register("utensil_condiment_station",
                () -> new RestaurantServicePropBlock(RestaurantServicePropBlock.Design.UTENSIL_STATION, metalProperties()));
        public static final RegistrySupplier<FastFoodMenuScreenBlock> FAST_FOOD_MENU_SCREEN = register("fast_food_menu_screen",
                () -> new FastFoodMenuScreenBlock(metalProperties()));
        public static final RegistrySupplier<FastFoodMenuScreenBlock> CAFE_MENU_SCREEN = register("cafe_menu_screen",
                () -> new FastFoodMenuScreenBlock(metalProperties().pushReaction(PushReaction.BLOCK)));
        public static final RegistrySupplier<RestaurantServicePropBlock> COMMERCIAL_COFFEE_MACHINE = register("commercial_coffee_machine",
                () -> new RestaurantServicePropBlock(RestaurantServicePropBlock.Design.COFFEE_MACHINE, metalProperties()));
        public static final RegistrySupplier<KitchenOrderDisplayBlock> KITCHEN_ORDER_DISPLAY = register("kitchen_order_display",
                () -> new KitchenOrderDisplayBlock(metalProperties()));
        public static final RegistrySupplier<RestaurantServicePropBlock> RESTAURANT_MENU_BOARD = register("restaurant_menu_board",
                () -> new RestaurantServicePropBlock(RestaurantServicePropBlock.Design.MENU_BOARD, woodProperties()));
        public static final RegistrySupplier<RestaurantStorageCabinetBlock> COMMERCIAL_REFRIGERATOR = register("commercial_refrigerator",
                () -> new RestaurantStorageCabinetBlock(RestaurantStorageCabinetBlock.Design.REFRIGERATOR, metalProperties()));
        public static final RegistrySupplier<RestaurantStorageCabinetBlock> INGREDIENT_STORAGE_SHELF = register("ingredient_storage_shelf",
                () -> new RestaurantStorageCabinetBlock(RestaurantStorageCabinetBlock.Design.PANTRY, metalProperties()));
        public static final RegistrySupplier<RestaurantStorageWallBlock> POT_PAN_RACK = register("pot_pan_rack",
                () -> new RestaurantStorageWallBlock(RestaurantStorageWallBlock.Design.COOKWARE, metalProperties()));
        public static final RegistrySupplier<RestaurantStorageWallBlock> KITCHEN_KNIFE_RACK = register("kitchen_knife_rack",
                () -> new RestaurantStorageWallBlock(RestaurantStorageWallBlock.Design.KNIVES, metalProperties()));
        public static final RegistrySupplier<RestaurantStoragePropBlock> COMMERCIAL_DISHWASHER = register("commercial_dishwasher",
                () -> new DishwasherBlock(metalProperties()));
        public static final RegistrySupplier<RestaurantStoragePropBlock> COMMERCIAL_MICROWAVE = register("commercial_microwave",
                () -> new RestaurantStoragePropBlock(RestaurantStoragePropBlock.Design.MICROWAVE, metalProperties()));
        public static final RegistrySupplier<CommercialPizzaOvenBlock> COMMERCIAL_PIZZA_OVEN = register("commercial_pizza_oven",
                () -> new CommercialPizzaOvenBlock(metalProperties()));
        public static final RegistrySupplier<CommercialPizzaOvenBlock> EMPTY_COMMERCIAL_PIZZA_OVEN = register("empty_commercial_pizza_oven",
                () -> new CommercialPizzaOvenBlock(metalProperties()));
        public static final RegistrySupplier<RestaurantStoragePropBlock> CUTTING_BOARD_STATION = register("cutting_board_station",
                () -> new RestaurantStoragePropBlock(RestaurantStoragePropBlock.Design.CUTTING_BOARD, woodProperties()));
        public static final RegistrySupplier<RestaurantStorageWallBlock> SPICE_RACK = register("spice_rack",
                () -> new RestaurantStorageWallBlock(RestaurantStorageWallBlock.Design.SPICES, metalProperties()));
        public static final RegistrySupplier<KitchenTrashBinBlock> KITCHEN_TRASH_BIN = register("kitchen_trash_bin",
                () -> new KitchenTrashBinBlock(metalProperties()));
        public static final RegistrySupplier<RestaurantStoragePropBlock> DISH_DRYING_RACK = register("dish_drying_rack",
                () -> new RestaurantStoragePropBlock(RestaurantStoragePropBlock.Design.DRYING_RACK, metalProperties()));

        private static BlockBehaviour.Properties woodProperties() {
            return BlockBehaviour.Properties.of().strength(1.5F).sound(SoundType.WOOD).noOcclusion();
        }

        private static BlockBehaviour.Properties metalProperties() {
            return BlockBehaviour.Properties.of().strength(2.0F).sound(SoundType.METAL).noOcclusion();
        }

        private Restaurant() { }

        private static void initialize() { }
    }

    public static final class Bakery {
        public static final RegistrySupplier<WideDecorationBlock> DISPLAY_COUNTER = register("bakery_display_counter",
                () -> new WideDecorationBlock(BlockBehaviour.Properties.of()
                        .strength(1.5F).sound(SoundType.WOOD).noOcclusion()));
        public static final RegistrySupplier<TallDecorationBlock> BREAD_SHELF = register("bread_shelf",
                () -> new TallDecorationBlock(BlockBehaviour.Properties.of()
                        .strength(1.5F).sound(SoundType.WOOD).noOcclusion()));
        public static final RegistrySupplier<WideTallDecorationBlock> INDUSTRIAL_OVEN = register("industrial_bakery_oven",
                () -> new WideTallDecorationBlock(BlockBehaviour.Properties.of()
                        .strength(3.0F).sound(SoundType.METAL).noOcclusion()));
        public static final RegistrySupplier<CashRegisterBlock> CASH_REGISTER = register("cash_register",
                () -> new CashRegisterBlock(BlockBehaviour.Properties.of()
                        .strength(1.0F).sound(SoundType.METAL).noOcclusion()));
        public static final RegistrySupplier<DoughPreparationTableBlock> DOUGH_PREPARATION_TABLE = register("dough_preparation_table",
                () -> new DoughPreparationTableBlock(BlockBehaviour.Properties.of()
                        .strength(1.5F).sound(SoundType.WOOD).noOcclusion()));
        public static final RegistrySupplier<FlourSacksBlock> FLOUR_SACKS_SMALL = register("flour_sacks_small",
                () -> new FlourSacksBlock(FlourSacksBlock.Arrangement.SMALL, flourSackProperties()));
        public static final RegistrySupplier<FlourSacksBlock> FLOUR_SACKS_STACKED = register("flour_sacks_stacked",
                () -> new FlourSacksBlock(FlourSacksBlock.Arrangement.STACKED, flourSackProperties()));
        public static final RegistrySupplier<FlourSacksBlock> FLOUR_SACKS_PILE = register("flour_sacks_pile",
                () -> new FlourSacksBlock(FlourSacksBlock.Arrangement.PILE, flourSackProperties()));
        public static final RegistrySupplier<PastryTrayBlock> CROISSANT_TRAY = register("croissant_tray",
                () -> new PastryTrayBlock(PastryTrayBlock.Variant.CROISSANT, pastryTrayProperties()));
        public static final RegistrySupplier<PastryTrayBlock> COOKIE_TRAY = register("cookie_tray",
                () -> new PastryTrayBlock(PastryTrayBlock.Variant.COOKIE, pastryTrayProperties()));
        public static final RegistrySupplier<PastryTrayBlock> BREAD_ROLLS_TRAY = register("bread_rolls_tray",
                () -> new PastryTrayBlock(PastryTrayBlock.Variant.BREAD_ROLLS, pastryTrayProperties()));
        public static final RegistrySupplier<BakeryBreadStackBlock> BREAD_STACK = register("bakery_bread_stack",
                () -> new BakeryBreadStackBlock(BlockBehaviour.Properties.of()
                        .strength(0.5F).sound(SoundType.WOOL).noOcclusion()));
        public static final RegistrySupplier<PastryTrayBlock> EMPTY_BAKING_TRAY = register("empty_baking_tray",
                () -> new PastryTrayBlock(PastryTrayBlock.Variant.EMPTY, pastryTrayProperties()));
        public static final RegistrySupplier<IndustrialDoughMixerBlock> INDUSTRIAL_DOUGH_MIXER = register("industrial_dough_mixer",
                () -> new IndustrialDoughMixerBlock(BlockBehaviour.Properties.of()
                        .strength(3.0F).sound(SoundType.METAL).noOcclusion()));
        public static final RegistrySupplier<DoughSheeterBlock> DOUGH_SHEETER = register("dough_sheeter",
                () -> new DoughSheeterBlock(BlockBehaviour.Properties.of()
                        .strength(2.5F).sound(SoundType.METAL).noOcclusion()));
        public static final RegistrySupplier<BakerySignageBlock> HANGING_SHOP_SIGN = register("bakery_hanging_shop_sign",
                () -> new BakerySignageBlock(BakerySignageBlock.Variant.HANGING_SHOP, signageProperties()));
        public static final RegistrySupplier<BakerySignageBlock> WALL_SHOP_SIGN = register("bakery_wall_shop_sign",
                () -> new BakerySignageBlock(BakerySignageBlock.Variant.WALL_SHOP, signageProperties()));
        public static final RegistrySupplier<BakerySignageBlock> WALL_MENU_BOARD = register("bakery_menu_board_wall",
                () -> new BakerySignageBlock(BakerySignageBlock.Variant.WALL_MENU, signageProperties()));
        public static final RegistrySupplier<BakerySignageBlock> DAILY_SPECIAL_BOARD = register("bakery_daily_special_board",
                () -> new BakerySignageBlock(BakerySignageBlock.Variant.DAILY_SPECIAL, signageProperties()));
        public static final RegistrySupplier<BakerySignageBlock> SIDEWALK_MENU_BOARD = register("bakery_sidewalk_menu_board",
                () -> new BakerySignageBlock(BakerySignageBlock.Variant.SIDEWALK_MENU, signageProperties()));
        public static final RegistrySupplier<BakeryTrayRackBlock> TRAY_RACK_EMPTY = register("bakery_tray_rack_empty",
                () -> new BakeryTrayRackBlock(BakeryTrayRackBlock.Variant.EMPTY, trayRackProperties()));
        public static final RegistrySupplier<BakeryTrayRackBlock> TRAY_RACK_BAKED = register("bakery_tray_rack_baked",
                () -> new BakeryTrayRackBlock(BakeryTrayRackBlock.Variant.BAKED, trayRackProperties()));
        public static final RegistrySupplier<RefrigeratedDisplayBlock> REFRIGERATED_CAKE_DISPLAY = register("refrigerated_cake_display",
                () -> new RefrigeratedDisplayBlock(RefrigeratedDisplayBlock.Variant.CAKE, refrigeratedDisplayProperties()));
        public static final RegistrySupplier<RefrigeratedDisplayBlock> REFRIGERATED_PASTRY_DISPLAY = register("refrigerated_pastry_display",
                () -> new RefrigeratedDisplayBlock(RefrigeratedDisplayBlock.Variant.PASTRY, refrigeratedDisplayProperties()));
        public static final RegistrySupplier<BakeryWallToolBlock> BREAD_PEEL_RACK = register("bakery_bread_peel_rack",
                () -> new BakeryWallToolBlock(BakeryWallToolBlock.Tool.BREAD_PEEL, wallToolProperties()));
        public static final RegistrySupplier<BakeryWallToolBlock> UTENSIL_WALL_RACK = register("bakery_utensil_wall_rack",
                () -> new BakeryWallToolBlock(BakeryWallToolBlock.Tool.UTENSIL, wallToolProperties()));
        public static final RegistrySupplier<BakeryWallToolBlock> ROLLING_PIN_RACK = register("bakery_rolling_pin_rack",
                () -> new BakeryWallToolBlock(BakeryWallToolBlock.Tool.ROLLING_PIN, wallToolProperties()));
        public static final RegistrySupplier<BreadSlicerBlock> BREAD_SLICER = register("bakery_bread_slicer",
                () -> new BreadSlicerBlock(BlockBehaviour.Properties.of()
                        .strength(2.5F).sound(SoundType.METAL).noOcclusion()));

        private static BlockBehaviour.Properties wallToolProperties() {
            return BlockBehaviour.Properties.of().strength(1.0F).sound(SoundType.WOOD).noOcclusion();
        }

        private static BlockBehaviour.Properties refrigeratedDisplayProperties() {
            return BlockBehaviour.Properties.of().strength(3.0F).sound(SoundType.METAL).noOcclusion();
        }

        private static BlockBehaviour.Properties trayRackProperties() {
            return BlockBehaviour.Properties.of().strength(2.5F).sound(SoundType.METAL).noOcclusion();
        }

        private static BlockBehaviour.Properties signageProperties() {
            return BlockBehaviour.Properties.of().strength(1.0F).sound(SoundType.WOOD).noOcclusion();
        }

        private static BlockBehaviour.Properties pastryTrayProperties() {
            return BlockBehaviour.Properties.of().strength(0.6F).sound(SoundType.METAL).noOcclusion();
        }

        private static BlockBehaviour.Properties flourSackProperties() {
            return BlockBehaviour.Properties.of().strength(0.8F).sound(SoundType.WOOL).noOcclusion();
        }

        private Bakery() {
        }

        private static void initialize() {
            // Initialize this collection before submitting the shared registries.
        }
    }

    public static final class Police {
        public static final RegistrySupplier<AdministrativeDeskBlock> CHIEF_DESK = register("police_chief_desk",
                () -> new AdministrativeDeskBlock(AdministrativeDeskBlock.Style.CHIEF, entranceProperties()));
        public static final RegistrySupplier<AdministrativeDeskBlock> DETECTIVE_DESK = register("detective_desk",
                () -> new AdministrativeDeskBlock(AdministrativeDeskBlock.Style.INVESTIGATOR, entranceProperties()));
        public static final RegistrySupplier<WantedPostersBlock> WANTED_POSTERS = register("wanted_posters",
                () -> new WantedPostersBlock(entranceProperties()));
        public static final RegistrySupplier<PoliceEntranceBlock> RECEPTION_DESK = register("police_reception_desk",
                () -> new PoliceEntranceBlock(PoliceEntranceBlock.Variant.RECEPTION_DESK, entranceProperties()));
        public static final RegistrySupplier<PoliceEntranceBlock> DEPARTMENT_SIGN = register("police_department_sign",
                () -> new PoliceEntranceBlock(PoliceEntranceBlock.Variant.DEPARTMENT_SIGN, entranceProperties()));
        public static final RegistrySupplier<PoliceWaitingBenchBlock> WAITING_BENCH = register("waiting_area_bench",
                () -> new PoliceWaitingBenchBlock(entranceProperties()));
        public static final RegistrySupplier<PoliceDispatchBlock> DISPATCH_CONSOLE = register("police_dispatch_console",
                () -> new PoliceDispatchBlock(entranceProperties()));
        public static final RegistrySupplier<EvidenceStorageRackBlock> EVIDENCE_STORAGE_SHELF = register("police_evidence_storage_shelf",
                () -> new EvidenceStorageRackBlock(entranceProperties()));
        public static final RegistrySupplier<OfficeChairBlock> OFFICE_CHAIR = register("office_chair",
                () -> new OfficeChairBlock(entranceProperties()));
        public static final RegistrySupplier<PoliceOfficeSecurityBlock> CASE_FILE_CABINET = register("case_file_cabinet",
                () -> new PoliceOfficeSecurityBlock(PoliceOfficeSecurityBlock.Design.FILE_CABINET, entranceProperties()));
        public static final RegistrySupplier<PoliceInvestigationBoardBlock> INVESTIGATION_BOARD = register("police_investigation_board",
                () -> new PoliceInvestigationBoardBlock(entranceProperties()));
        public static final RegistrySupplier<PoliceInterrogationBlock> INTERROGATION_TABLE = register("police_interrogation_table",
                () -> new PoliceInterrogationBlock(entranceProperties()));
        public static final RegistrySupplier<PoliceFingerprintBlock> FINGERPRINT_STATION = register("police_fingerprint_station",
                () -> new PoliceFingerprintBlock(entranceProperties()));
        public static final RegistrySupplier<PoliceInterrogationChairBlock> BLUE_CHAIR = register("blue_chair",
                () -> new PoliceInterrogationChairBlock(entranceProperties()));
        public static final RegistrySupplier<PoliceSecurityPropBlock> HOLDING_CELL_BARS = register("holding_cell_bars",
                () -> new PoliceSecurityPropBlock(PoliceSecurityPropBlock.Variant.BARS, entranceProperties()));
        public static final RegistrySupplier<PoliceHoldingCellDoorBlock> HOLDING_CELL_DOOR = register("holding_cell_door",
                () -> new PoliceHoldingCellDoorBlock(entranceProperties()));
        public static final RegistrySupplier<PoliceSecurityCameraBlock> SECURITY_CAMERA = register("security_camera",
                () -> new PoliceSecurityCameraBlock(entranceProperties()));
        public static final RegistrySupplier<PoliceOfficeSecurityBlock> SECURITY_MONITOR_WALL_UNIT = register("security_monitor_wall_unit",
                () -> new PoliceOfficeSecurityBlock(PoliceOfficeSecurityBlock.Design.MONITOR_WALL, entranceProperties()));
        public static final RegistrySupplier<SecurityScannerBlock> VISITOR_SECURITY_SCANNER = register("visitor_security_scanner",
                () -> new SecurityScannerBlock(entranceProperties()));
        public static final RegistrySupplier<PoliceSecurityPropBlock> LOCKERS = register("lockers",
                () -> new PoliceSecurityPropBlock(PoliceSecurityPropBlock.Variant.LOCKERS,
                        BlockBehaviour.Properties.of().strength(2.0F).sound(SoundType.METAL)));
        public static final RegistrySupplier<HoldingCellBedBlock> HOLDING_CELL_BED = register("holding_cell_bed",
                () -> new HoldingCellBedBlock(entranceProperties()));
        public static final RegistrySupplier<PoliceDetentionPropBlock> HOLDING_CELL_TOILET = register("holding_cell_toilet",
                () -> new PoliceDetentionPropBlock(PoliceDetentionPropBlock.Prop.TOILET_SINK, entranceProperties()));
        public static final RegistrySupplier<PoliceDetentionPropBlock> ONE_WAY_OBSERVATION_GLASS = register("one_way_observation_glass",
                () -> new PoliceDetentionPropBlock(PoliceDetentionPropBlock.Prop.GLASS,
                        BlockBehaviour.Properties.of().strength(0.5F).sound(SoundType.GLASS).noOcclusion()));
        public static final RegistrySupplier<OneWayGlassBlock> ONE_WAY_GLASS_BLOCK = register("one_way_glass_block",
                () -> new OneWayGlassBlock(BlockBehaviour.Properties.of().strength(0.5F).sound(SoundType.GLASS)
                        .noOcclusion().isViewBlocking((state, level, pos) -> false)
                        .isSuffocating((state, level, pos) -> false)
                        .isRedstoneConductor((state, level, pos) -> false)
                        .isValidSpawn((state, level, pos, type) -> false)));
        public static final RegistrySupplier<PoliceDetentionStructureBlock> MUGSHOT_HEIGHT_CHART = register("police_mugshot_height_chart",
                () -> new PoliceDetentionStructureBlock(PoliceDetentionStructureBlock.Structure.CHART,
                        BlockBehaviour.Properties.of().strength(1.0F).sound(SoundType.METAL).noOcclusion()));
        public static final RegistrySupplier<PoliceDetentionStructureBlock> BOOKING_CAMERA = register("booking_camera",
                () -> new PoliceDetentionStructureBlock(PoliceDetentionStructureBlock.Structure.CAMERA, entranceProperties()));
        public static final RegistrySupplier<PoliceArmoryPropBlock> RADIO_CHARGING_STATION = register("radio_charging_station",
                () -> new PoliceArmoryPropBlock(PoliceArmoryPropBlock.Prop.RADIO, entranceProperties()));
        public static final RegistrySupplier<PoliceArmoryRackBlock> EQUIPMENT_RACK = register("police_equipment_rack",
                () -> new PoliceArmoryRackBlock(PoliceArmoryRackBlock.Rack.EQUIPMENT, entranceProperties()));
        public static final RegistrySupplier<PoliceArmoryCabinetBlock> ARMORY_CABINET = armory("armory_cabinet",
                PoliceArmoryCabinetBlock.Design.MIXED);
        public static final RegistrySupplier<PoliceArmoryCabinetBlock> PISTOL_ARMORY_CABINET = armory("pistol_armory_cabinet",
                PoliceArmoryCabinetBlock.Design.PISTOLS);
        public static final RegistrySupplier<PoliceArmoryCabinetBlock> RIFLE_ARMORY_CABINET = armory("rifle_armory_cabinet",
                PoliceArmoryCabinetBlock.Design.RIFLES);
        // Reuse the persisted registry keys instead of registering separate, unobtainable copies.
        public static final RegistrySupplier<PoliceTabletopWeaponBlock> TABLETOP_PISTOL = register("pistol_rack",
                () -> new PoliceTabletopWeaponBlock(PoliceTabletopWeaponBlock.Design.PISTOL, entranceProperties()));
        public static final RegistrySupplier<PoliceTabletopWeaponBlock> TABLETOP_RIFLE = register("rifle_rack",
                () -> new PoliceTabletopWeaponBlock(PoliceTabletopWeaponBlock.Design.RIFLE,
                        entranceProperties().pushReaction(PushReaction.BLOCK)));

        private static RegistrySupplier<PoliceArmoryCabinetBlock> armory(String id, PoliceArmoryCabinetBlock.Design design) {
            return register(id, () -> new PoliceArmoryCabinetBlock(design, entranceProperties().pushReaction(PushReaction.BLOCK)));
        }

        private static BlockBehaviour.Properties entranceProperties() {
            return BlockBehaviour.Properties.of().strength(2.0F).sound(SoundType.METAL).noOcclusion();
        }

        private Police() {
        }

        private static void initialize() {
        }
    }

    public static final class Supermarket {
        public static final RegistrySupplier<CommercialExpansionBlock> BOTTLE_RETURN_MACHINE = register("bottle_return_machine",
                () -> new CommercialExpansionBlock(CommercialExpansionBlock.Design.BOTTLE_RETURN, shelfProperties()));
        public static final RegistrySupplier<QueueBarrierBlock> QUEUE_BARRIER = register("queue_barrier",
                () -> new QueueBarrierBlock(shelfProperties()));
        public static final RegistrySupplier<SupermarketDecorationBlock> GROCERY_SHELF = register("grocery_shelf",
                () -> new SupermarketDecorationBlock(SupermarketDecorationBlock.Layout.AISLE, shelfProperties()));
        public static final RegistrySupplier<SupermarketDecorationBlock> CANNED_SHELF = register("canned_shelf",
                () -> new SupermarketDecorationBlock(SupermarketDecorationBlock.Layout.AISLE, shelfProperties()));
        public static final RegistrySupplier<SupermarketDecorationBlock> SNACK_SHELF = register("snack_shelf",
                () -> new SupermarketDecorationBlock(SupermarketDecorationBlock.Layout.AISLE, shelfProperties()));
        public static final RegistrySupplier<SupermarketDecorationBlock> CANDY_SHELF = register("candy_shelf",
                () -> new SupermarketDecorationBlock(SupermarketDecorationBlock.Layout.AISLE, shelfProperties()));
        public static final RegistrySupplier<SupermarketDecorationBlock> CLEANING_SUPPLIES_SHELF = register("supermarket_cleaning_supplies_shelf",
                () -> new SupermarketDecorationBlock(SupermarketDecorationBlock.Layout.AISLE, shelfProperties()));
        public static final RegistrySupplier<SupermarketDecorationBlock> PERSONAL_CARE_SHELF = register("supermarket_personal_care_shelf",
                () -> new SupermarketDecorationBlock(SupermarketDecorationBlock.Layout.AISLE, shelfProperties()));
        public static final RegistrySupplier<SupermarketDecorationBlock> PET_SUPPLIES_SHELF = register("supermarket_pet_supplies_shelf",
                () -> new SupermarketDecorationBlock(SupermarketDecorationBlock.Layout.AISLE, shelfProperties()));
        public static final RegistrySupplier<SupermarketDecorationBlock> PAPER_PRODUCTS_SHELF = register("supermarket_paper_products_shelf",
                () -> new SupermarketDecorationBlock(SupermarketDecorationBlock.Layout.AISLE, shelfProperties()));
        public static final RegistrySupplier<SupermarketDecorationBlock> HOUSEHOLD_SUPPLIES_SHELF = register("supermarket_household_supplies_shelf",
                () -> new SupermarketDecorationBlock(SupermarketDecorationBlock.Layout.AISLE, shelfProperties()));
        public static final RegistrySupplier<SupermarketDecorationBlock> STATIONERY_SHELF = register("supermarket_stationery_shelf",
                () -> new SupermarketDecorationBlock(SupermarketDecorationBlock.Layout.AISLE, shelfProperties()));
        public static final RegistrySupplier<SupermarketGondolaBlock> DOUBLE_SIDED_GONDOLA = register("supermarket_double_sided_gondola",
                () -> new SupermarketGondolaBlock(shelfProperties()));
        public static final RegistrySupplier<SupermarketDecorationBlock> HANGING_PRODUCTS_DISPLAY = register("supermarket_hanging_products_display",
                () -> new SupermarketDecorationBlock(SupermarketDecorationBlock.Layout.HANGING, shelfProperties()));
        public static final RegistrySupplier<SupermarketDecorationBlock> FRUIT_STAND = register("fruit_stand",
                () -> new SupermarketDecorationBlock(SupermarketDecorationBlock.Layout.PRODUCE, produceProperties()));
        public static final RegistrySupplier<SupermarketDecorationBlock> VEGETABLE_STAND = register("vegetable_stand",
                () -> new SupermarketDecorationBlock(SupermarketDecorationBlock.Layout.PRODUCE, produceProperties()));
        public static final RegistrySupplier<SupermarketDecorationBlock> PROMOTIONAL_DISPLAY = register("supermarket_promotional_display",
                () -> new SupermarketDecorationBlock(SupermarketDecorationBlock.Layout.PROMOTION, shelfProperties()));
        public static final RegistrySupplier<SupermarketColdBlock> DRINKS_FRIDGE_A = register("drinks_fridge_a",
                () -> new SupermarketColdBlock(SupermarketColdBlock.Layout.DRINKS, shelfProperties()));
        public static final RegistrySupplier<SupermarketColdBlock> DRINKS_FRIDGE_B = register("drinks_fridge_b",
                () -> new SupermarketColdBlock(SupermarketColdBlock.Layout.DRINKS, shelfProperties()));
        public static final RegistrySupplier<SupermarketColdBlock> COLA_FRIDGE = register("supermarket_cola_fridge",
                () -> new SupermarketColdBlock(SupermarketColdBlock.Layout.DRINKS, shelfProperties()));
        public static final RegistrySupplier<SupermarketColdBlock> BEER_FRIDGE = register("supermarket_beer_fridge",
                () -> new SupermarketColdBlock(SupermarketColdBlock.Layout.DRINKS, shelfProperties()));
        public static final RegistrySupplier<SupermarketColdBlock> WINE_FRIDGE = register("supermarket_wine_fridge",
                () -> new SupermarketColdBlock(SupermarketColdBlock.Layout.DRINKS, shelfProperties()));
        public static final RegistrySupplier<SupermarketColdBlock> WHISKEY_DISPLAY_CABINET = register("supermarket_whiskey_display_cabinet",
                () -> new SupermarketColdBlock(SupermarketColdBlock.Layout.DRINKS, shelfProperties()));
        public static final RegistrySupplier<SupermarketDairyBlock> DAIRY_REFRIGERATOR = register("dairy_refrigerator",
                () -> new SupermarketDairyBlock(shelfProperties()));
        public static final RegistrySupplier<SupermarketColdBlock> CHEST_FREEZER_FROZEN_FOOD = register("chest_freezer_frozen_food",
                () -> new SupermarketColdBlock(SupermarketColdBlock.Layout.CHEST, shelfProperties()));
        public static final RegistrySupplier<SupermarketColdBlock> CHEST_FREEZER_ICE_CREAM = register("chest_freezer_ice_cream",
                () -> new SupermarketColdBlock(SupermarketColdBlock.Layout.CHEST, shelfProperties()));
        public static final RegistrySupplier<IceMerchandiserBlock> ICE_MERCHANDISER = register("ice_merchandiser",
                () -> new IceMerchandiserBlock(shelfProperties()));
        public static final RegistrySupplier<SupermarketColdBlock> DELI_DISPLAY_COUNTER = register("deli_display_counter",
                () -> new SupermarketColdBlock(SupermarketColdBlock.Layout.DELI, shelfProperties()));
        public static final RegistrySupplier<SupermarketCheckoutBlock> CHECKOUT = register("supermarket_checkout",
                () -> new SupermarketCheckoutBlock(shelfProperties()));
        public static final RegistrySupplier<SupermarketShoppingCartBlock> SHOPPING_CART = register("supermarket_shopping_cart",
                () -> new NestingShoppingCartBlock(shelfProperties()));
        public static final RegistrySupplier<SupermarketShoppingCartBlock> FILLED_SHOPPING_CART = register("supermarket_filled_shopping_cart",
                () -> new SupermarketShoppingCartBlock(shelfProperties()));
        public static final RegistrySupplier<SupermarketShoppingPropBlock> BASKET_STACK = register("supermarket_basket_stack",
                () -> new SupermarketShoppingPropBlock(SupermarketShoppingPropBlock.Prop.BASKETS,
                        BlockBehaviour.Properties.of().strength(1.0F).sound(SoundType.WOOD).noOcclusion()));
        public static final RegistrySupplier<SupermarketSelfCheckoutBlock> SELF_CHECKOUT = register("supermarket_self_checkout",
                () -> new SupermarketSelfCheckoutBlock(shelfProperties()));
        public static final RegistrySupplier<SupermarketStorePropBlock> STOCK_PALLET = register("supermarket_stock_pallet",
                () -> new SupermarketStorePropBlock(SupermarketStorePropBlock.Prop.STOCK_PALLET, produceProperties()));
        public static final RegistrySupplier<StockRackBlock> STOCK_RACK = register("stock_rack",
                () -> new StockRackBlock(shelfProperties()));
        public static final RegistrySupplier<SupermarketStorePropBlock> SECURITY_GATE = register("supermarket_security_gate",
                () -> new SupermarketStorePropBlock(SupermarketStorePropBlock.Prop.SECURITY_GATE, shelfProperties()));
        public static final RegistrySupplier<SupermarketStorePropBlock> CHECKOUT_CANDY_RACK = register("supermarket_checkout_candy_rack",
                () -> new SupermarketStorePropBlock(SupermarketStorePropBlock.Prop.CANDY_RACK, shelfProperties()));

        private static BlockBehaviour.Properties shelfProperties() {
            return BlockBehaviour.Properties.of().strength(2.0F).sound(SoundType.METAL).noOcclusion();
        }

        private static BlockBehaviour.Properties produceProperties() {
            return BlockBehaviour.Properties.of().strength(1.5F).sound(SoundType.WOOD).noOcclusion();
        }

        private Supermarket() { }

        private static void initialize() { }
    }

    public static final class Lighting {
        public static final RegistrySupplier<CeilingLightBlock> LED_CEILING_PANEL = register("lighting_led_ceiling_panel",
                () -> new ModularLedPanelBlock(lightProperties(15)));
        public static final RegistrySupplier<FluorescentLightBlock> FLUORESCENT_TUBE = register("lighting_fluorescent_tube",
                () -> new FluorescentLightBlock(lightProperties(15)));
        public static final RegistrySupplier<CeilingLightBlock> INDUSTRIAL_PENDANT = register("lighting_industrial_pendant",
                () -> new CeilingLightBlock(CeilingLightBlock.Fixture.PENDANT, lightProperties(13)));
        public static final RegistrySupplier<WallLightBlock> MODERN_WALL_LIGHT = register("lighting_modern_wall_light",
                () -> new WallLightBlock(WallLightBlock.Fixture.SCONCE, lightProperties(12)));
        public static final RegistrySupplier<WallLightBlock> INDUSTRIAL_FLOODLIGHT = register("lighting_industrial_floodlight",
                () -> new WallLightBlock(WallLightBlock.Fixture.FLOODLIGHT, lightProperties(15)));
        public static final RegistrySupplier<ExitSignBlock> EXIT_SIGN = register("lighting_exit_sign",
                () -> new ExitSignBlock(ExitSignBlock.Arrow.RIGHT, lightProperties(9)));
        public static final RegistrySupplier<ExitSignBlock> EXIT_SIGN_LEFT = register("lighting_exit_sign_left",
                () -> new ExitSignBlock(ExitSignBlock.Arrow.LEFT, lightProperties(9)));
        public static final RegistrySupplier<ExitSignBlock> EXIT_SIGN_NO_ARROW = register("lighting_exit_sign_no_arrow",
                () -> new ExitSignBlock(ExitSignBlock.Arrow.NONE, lightProperties(9)));
        public static final RegistrySupplier<PullDownFireAlarmBlock> PULL_DOWN_FIRE_ALARM = register("pull_down_fire_alarm",
                () -> new PullDownFireAlarmBlock(BlockBehaviour.Properties.of().strength(1.0F).sound(SoundType.METAL).noOcclusion()));
        public static final RegistrySupplier<CeilingLightBlock> RECESSED_SPOTLIGHT = register("lighting_recessed_spotlight",
                () -> new CeilingLightBlock(CeilingLightBlock.Fixture.SPOTLIGHT, lightProperties(14)));
        public static final RegistrySupplier<TrackLightBlock> TRACK_LIGHT = register("lighting_track_light",
                () -> new TrackLightBlock(lightProperties(15)));
        public static final RegistrySupplier<FloorLightBlock> DESK_LAMP = register("lighting_desk_lamp",
                () -> new FloorLightBlock(FloorLightBlock.Fixture.DESK, lightProperties(12)));
        public static final RegistrySupplier<OpenSignBlock> NEON_OPEN_SIGN = register("lighting_neon_open_sign",
                () -> new OpenSignBlock(lightProperties(12)));
        public static final RegistrySupplier<FloorLightBlock> OUTDOOR_BOLLARD = register("lighting_outdoor_bollard",
                () -> new FloorLightBlock(FloorLightBlock.Fixture.BOLLARD, lightProperties(14)));
        public static final RegistrySupplier<WallLightBlock> SECURITY_WALL_LIGHT = register("lighting_security_wall_light",
                () -> new WallLightBlock(WallLightBlock.Fixture.SECURITY, lightProperties(15)));
        public static final RegistrySupplier<CeilingLightBlock> UNDER_CABINET_STRIP = register("lighting_under_cabinet_strip",
                () -> new UnderCabinetLightBlock(lightProperties(13)));
        public static final RegistrySupplier<TallLightBlock> MODERN_FLOOR_LAMP = register("lighting_modern_floor_lamp",
                () -> new TallLightBlock(TallLightBlock.Fixture.FLOOR, lightProperties(13)));
        public static final RegistrySupplier<TallLightBlock> MODERN_CHANDELIER = register("lighting_modern_chandelier",
                () -> new TallLightBlock(TallLightBlock.Fixture.CHANDELIER, lightProperties(15)));
        public static final RegistrySupplier<ExpansionLightBlock> EMERGENCY_BEACON = register("lighting_emergency_beacon",
                () -> new MultiMountLightBlock(ExpansionLightBlock.Fixture.BEACON, lightProperties(11)));
        public static final RegistrySupplier<ExpansionLightBlock> CEILING_FAN_WITH_LIGHT = register("lighting_ceiling_fan_with_light",
                () -> new ExpansionLightBlock(ExpansionLightBlock.Fixture.FAN, lightProperties(12)));
        public static final RegistrySupplier<TallLightBlock> VINTAGE_STREET_LAMP = register("lighting_vintage_street_lamp",
                () -> new TallLightBlock(TallLightBlock.Fixture.STREET, lightProperties(14)));
        public static final RegistrySupplier<ExpansionLightBlock> DECORATIVE_WALL_SCONCE = register("lighting_decorative_wall_sconce",
                () -> new ExpansionLightBlock(ExpansionLightBlock.Fixture.SCONCE, lightProperties(11)));
        public static final RegistrySupplier<ConnectedLightBlock> NEON_LIGHT_STRIP = register("lighting_neon_light_strip",
                () -> new ConnectedLightBlock(ConnectedLightBlock.Kind.NEON, lightProperties(11)));
        public static final RegistrySupplier<ConnectedLightBlock> HANGING_STRING_LIGHTS = register("lighting_hanging_string_lights",
                () -> new HangingStringLightsBlock(lightProperties(8)));
        public static final RegistrySupplier<ExpansionLightBlock> GARDEN_PATH_LIGHT = register("lighting_garden_path_light",
                () -> new ExpansionLightBlock(ExpansionLightBlock.Fixture.GARDEN, lightProperties(9)));
        public static final RegistrySupplier<ExpansionLightBlock> INDUSTRIAL_WARNING_LIGHT = register("lighting_industrial_warning_light",
                () -> new MultiMountLightBlock(ExpansionLightBlock.Fixture.WARNING, lightProperties(11)));

        private static BlockBehaviour.Properties lightProperties(int level) {
            return BlockBehaviour.Properties.of().strength(1.0F).sound(SoundType.METAL)
                    .noOcclusion().lightLevel(state -> com.craftdistrict.lighting.LightControls.emission(state, level));
        }

        private Lighting() { }

        private static void initialize() { }
    }

    public static final class FireStation {
        public static final RegistrySupplier<CollectionAccentBlock> HYDRANT = register("fire_hydrant",
                () -> new CollectionAccentBlock(CollectionAccentBlock.Design.FIRE_HYDRANT,
                        BlockBehaviour.Properties.of().strength(2.5F).sound(SoundType.METAL).noOcclusion()));
        public static final RegistrySupplier<AdministrativeDeskBlock> CHIEF_DESK = register("fire_chief_desk",
                () -> new AdministrativeDeskBlock(AdministrativeDeskBlock.Style.CHIEF, equipmentProperties()));
        public static final RegistrySupplier<AdministrativeDeskBlock> INVESTIGATOR_DESK = register("fire_investigator_desk",
                () -> new AdministrativeDeskBlock(AdministrativeDeskBlock.Style.INVESTIGATOR, equipmentProperties()));
        public static final RegistrySupplier<FireStationBlock> GEAR_LOCKER = register("firefighter_gear_locker",
                () -> new FireStationBlock(FireStationBlock.Variant.GEAR_LOCKER, equipmentProperties()));
        public static final RegistrySupplier<FireStationBlock> BREATHING_APPARATUS_RACK = register("breathing_apparatus_rack",
                () -> new FireStationBlock(FireStationBlock.Variant.BREATHING_RACK, equipmentProperties()));
        public static final RegistrySupplier<FireExtinguisherBlock> EXTINGUISHER = register("fire_extinguisher",
                () -> new FireExtinguisherBlock(equipmentProperties()));
        public static final RegistrySupplier<FireRescuePropBlock> HOSE_REEL = register("fire_hose_reel",
                () -> new FireRescuePropBlock(FireRescuePropBlock.Prop.REEL, equipmentProperties()));
        public static final RegistrySupplier<FireRescueRackBlock> HOSE_STORAGE_RACK = register("fire_hose_storage_rack",
                () -> new FireRescueRackBlock(FireRescueRackBlock.Rack.HOSE, equipmentProperties()));
        public static final RegistrySupplier<FireRescueRackBlock> RESCUE_TOOLS_RACK = register("fire_rescue_tools_rack",
                () -> new FireRescueRackBlock(FireRescueRackBlock.Rack.TOOLS, equipmentProperties()));
        public static final RegistrySupplier<EmergencyMedicalRackBlock> EMERGENCY_MEDICAL_RACK = register("emergency_medical_rack",
                () -> new EmergencyMedicalRackBlock(equipmentProperties()));
        public static final RegistrySupplier<FireRescuePropBlock> HYDRAULIC_RESCUE_TOOL = register("hydraulic_rescue_tool",
                () -> new FireRescuePropBlock(FireRescuePropBlock.Prop.HYDRAULIC, equipmentProperties()));
        public static final RegistrySupplier<RescueStretcherBlock> RESCUE_STRETCHER = register("rescue_stretcher",
                () -> new RescueStretcherBlock(equipmentProperties()));
        public static final RegistrySupplier<FireDepartmentSignBlock> DEPARTMENT_SIGN = register("fire_department_sign",
                () -> new FireDepartmentSignBlock(equipmentProperties()));
        public static final RegistrySupplier<FireAlarmControlPanelBlock> ALARM_CONTROL_PANEL = register("fire_alarm_control_panel",
                () -> new FireAlarmControlPanelBlock(equipmentProperties()));
        public static final RegistrySupplier<FireStationPoleBlock> STATION_POLE = register("fire_station_pole",
                () -> new FireStationPoleBlock(equipmentProperties()));
        public static final RegistrySupplier<FireDispatchDeskBlock> DISPATCH_DESK = register("fire_dispatch_desk",
                () -> new FireDispatchDeskBlock(equipmentProperties()));
        public static final RegistrySupplier<FireWallFixtureBlock> WALL_CLOCK = register("wall_clock",
                () -> new FireWallFixtureBlock(FireWallFixtureBlock.Fixture.CLOCK,equipmentProperties()));
        public static final RegistrySupplier<FireIncidentBoardBlock> INCIDENT_BOARD = register("fire_station_incident_board",
                () -> new FireIncidentBoardBlock(equipmentProperties()));
        public static final RegistrySupplier<FireLockerBenchBlock> LOCKER_BENCH = register("locker_bench",
                () -> new FireLockerBenchBlock(equipmentProperties()));
        public static final RegistrySupplier<FireWallFixtureBlock> FIRST_AID_CABINET = register("first_aid_cabinet",
                () -> new FirstAidCabinetBlock(equipmentProperties()));

        private static BlockBehaviour.Properties equipmentProperties() {
            return BlockBehaviour.Properties.of().strength(2.0F).sound(SoundType.METAL).noOcclusion();
        }

        private FireStation() {
        }

        private static void initialize() {
        }
    }
}
