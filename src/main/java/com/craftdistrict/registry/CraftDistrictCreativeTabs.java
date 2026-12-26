package com.craftdistrict.registry;

import com.craftdistrict.CraftDistrict;
import com.craftdistrict.registry.CraftDistrictBlocks.Game;
import com.craftdistrict.registry.CraftDistrictBlocks.Sports;
import dev.architectury.registry.CreativeTabRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;

public final class CraftDistrictCreativeTabs {
    private static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(CraftDistrict.MOD_ID, Registries.CREATIVE_MODE_TAB);

    private CraftDistrictCreativeTabs() {
    }

    public static final RegistrySupplier<CreativeModeTab> DECORATIONS =
            TABS.register("decorations", () -> CreativeTabRegistry.create(builder -> builder
                    .title(Component.translatable("itemGroup.craftdistrict"))
                    .icon(() -> new ItemStack(CraftDistrictBlocks.Bakery.DISPLAY_COUNTER.get()))
                    .displayItems((parameters, output) -> {
                        Set<Item> added = new HashSet<>();
                        for (DecorationCollection collection : DecorationCollection.values()) {
                            for (Item item : collection.items()) {
                                if (added.add(item)) {
                                    output.accept(item);
                                }
                            }
                        }
                    })));

    public static void register() {
        TABS.register();
    }

    public static List<Item> collectionItems(DecorationCollection collection) {
        return switch (collection) {
            case GAME -> CollectionOrder.GAMES;
            case SPORTS -> CollectionOrder.SPORTS;
            default -> collection.items();
        };
    }

    // Keep the picker order separate from shared collection membership and Assembly Station.
    private static final class CollectionOrder {
        private static final List<Item> GAMES = items(
                Game.BILLIARD_TABLE, Game.BILLIARD_CUE_RACK, Game.FOOSBALL_TABLE,
                Game.TABLE_TENNIS_TABLE, Game.AIR_HOCKEY_TABLE, Game.SHUFFLEBOARD_TABLE,
                Game.DART_BOARD,

                Game.BOARD_GAME_SHELF, Game.CHESS_BOARD, Game.CHECKERS_BOARD, Game.BACKGAMMON_BOARD,
                Game.STACKING_TOWER, Game.FOUR_IN_A_ROW, Game.DOMINO_SET, Game.CARD_GAME_TABLE,
                Game.TABLETOP_RPG_TABLE,

                Game.HORIZONTAL_GAME_CONSOLE, Game.UPRIGHT_GAME_CONSOLE, Game.TOWER_GAME_CONSOLE,
                Game.HANDHELD_CONSOLE, Game.VR_HEADSET, Game.GAMING_PC_TOWER, Game.GAMING_PC_SETUP,
                Game.GAMING_CHAIR,

                Game.CLASSIC_ARCADE_MACHINE, Game.RACING_ARCADE_MACHINE, Game.DANCE_ARCADE_MACHINE,
                Game.BASKETBALL_ARCADE_MACHINE, Game.PUNCH_MACHINE, Game.WHACK_A_MOLE_MACHINE, Game.CLAW_MACHINE,
                Game.COIN_PUSHER_MACHINE, Game.ARCADE_PRIZE_SHELF,

                Game.BOWLING_LANE, Game.BOWLING_GUTTER, Game.BOWLING_PINS, Game.BOWLING_BALL,
                Game.BOWLING_BALL_RETURN, Game.BOWLING_SHOE_RACK,

                Game.DISCO_BALL);

        private static final List<Item> SPORTS = items(
                Sports.GYM_RUBBER_FLOORING, Sports.GYM_MIRROR, Sports.GYM_LOCKERS,
                Sports.PLAYER_LOCKER, Sports.EMPTY_PLAYER_LOCKER, Sports.LOCKER_ROOM_ISLAND,
                CraftDistrictBlocks.FireStation.LOCKER_BENCH,

                Sports.TREADMILL, Sports.EXERCISE_BIKE, Sports.ELLIPTICAL_TRAINER,
                Sports.STAIR_CLIMBER, Sports.ROWING_MACHINE,

                Sports.BENCH_PRESS, Sports.SQUAT_RACK, Sports.CABLE_MACHINE, Sports.LAT_PULLDOWN_MACHINE,
                Sports.LEG_PRESS_MACHINE, Sports.PULL_UP_RACK, Sports.DUMBBELL_RACK,
                Sports.WEIGHT_PLATE_RACK, Sports.KETTLEBELL_RACK, Sports.FLOOR_DUMBBELLS, Sports.BARBELL_ON_FLOOR,

                Sports.PUNCHING_BAG, Sports.STANDING_PUNCHING_BAG, Sports.YOGA_MAT,
                Sports.ROLLED_YOGA_MAT_STACK, Sports.EXERCISE_BALL,

                Sports.FOOTBALL_GOAL_POST, Sports.FOOTBALL_GOAL_NET, Sports.FOOTBALL,
                Sports.STADIUM_SEAT, Sports.VIP_STADIUM_SEAT, Sports.DUGOUT_SEAT, Sports.ADVERTISING_BOARD,

                Sports.BASKETBALL_POLE, Sports.BASKETBALL_HOOP, Sports.BASKETBALL,

                Sports.SPORTS_NET_POST, Sports.SPORTS_NET, Sports.VOLLEYBALL, Sports.TENNIS_RACKET,
                Sports.TENNIS_BALL, Sports.REFEREE_CHAIR,

                Sports.ARCHERY_TARGET, Sports.BOW_STAND, Sports.ARROW_RACK,

                Sports.GOLF_HOLE_AND_FLAG, Sports.GOLF_BAG_AND_CLUBS,

                Sports.AMERICAN_FOOTBALL, Sports.BASEBALL_EQUIPMENT,

                Sports.BICYCLE, Sports.SKATEBOARD, Sports.TRAMPOLINE,

                Sports.TROPHY_DISPLAY);

        @SafeVarargs
        private static List<Item> items(Supplier<? extends ItemLike>... entries) {
            return Arrays.stream(entries).map(entry -> entry.get().asItem()).toList();
        }
    }
}
