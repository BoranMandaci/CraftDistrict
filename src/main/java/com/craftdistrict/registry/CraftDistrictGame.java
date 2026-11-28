package com.craftdistrict.registry;

import com.craftdistrict.CraftDistrict;
import com.craftdistrict.menu.ArcadeThemeMenu;
import dev.architectury.registry.menu.MenuRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;

public final class CraftDistrictGame {
    private static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(CraftDistrict.MOD_ID, Registries.MENU);
    public static final RegistrySupplier<MenuType<ArcadeThemeMenu>> ARCADE_THEME = MENUS.register("arcade_theme",
            () -> MenuRegistry.ofExtended(ArcadeThemeMenu::new));

    private CraftDistrictGame() { }

    public static void register() { MENUS.register(); }
}
