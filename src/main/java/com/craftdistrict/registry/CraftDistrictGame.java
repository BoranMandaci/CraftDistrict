package com.craftdistrict.registry;

import com.craftdistrict.CraftDistrict;
import com.craftdistrict.block.DiscoBallBlockEntity;
import com.craftdistrict.menu.ArcadeThemeMenu;
import com.craftdistrict.menu.DiscoBallMenu;
import dev.architectury.registry.menu.MenuRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.entity.BlockEntityType;

public final class CraftDistrictGame {
    private static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(CraftDistrict.MOD_ID, Registries.MENU);
    private static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(CraftDistrict.MOD_ID, Registries.BLOCK_ENTITY_TYPE);
    public static final RegistrySupplier<MenuType<ArcadeThemeMenu>> ARCADE_THEME = MENUS.register("arcade_theme",
            () -> MenuRegistry.ofExtended(ArcadeThemeMenu::new));
    public static final RegistrySupplier<MenuType<DiscoBallMenu>> DISCO_SETTINGS = MENUS.register("disco_ball_settings",
            () -> MenuRegistry.ofExtended(DiscoBallMenu::new));
    public static final RegistrySupplier<BlockEntityType<DiscoBallBlockEntity>> DISCO_BALL = BLOCK_ENTITIES.register("disco_ball",
            () -> BlockEntityType.Builder.of(DiscoBallBlockEntity::new, CraftDistrictBlocks.Game.DISCO_BALL.get()).build(null));

    private CraftDistrictGame() { }

    public static void register() {
        MENUS.register();
        BLOCK_ENTITIES.register();
    }
}
