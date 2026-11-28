package com.craftdistrict.menu;

import com.craftdistrict.block.ClassicArcadeBlock;
import com.craftdistrict.block.ClassicArcadeBlock.Theme;
import com.craftdistrict.item.WrenchItem;
import com.craftdistrict.registry.CraftDistrictGame;
import dev.architectury.registry.menu.ExtendedMenuProvider;
import dev.architectury.registry.menu.MenuRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/** Uses vanilla menu buttons to apply one theme on the server. */
public final class ArcadeThemeMenu extends AbstractContainerMenu {
    private static final Theme[] THEMES = Theme.values();

    private record Target(BlockPos origin, BlockState state, InteractionHand hand, ItemStack wrench) { }

    private final Player owner;
    private final Target target;
    private final Theme currentTheme;

    public ArcadeThemeMenu(int id, Inventory inventory, FriendlyByteBuf data) {
        this(id, inventory.player, null, data.readEnum(Theme.class));
    }

    private ArcadeThemeMenu(int id, Player owner, Target target, Theme currentTheme) {
        super(CraftDistrictGame.ARCADE_THEME.get(), id);
        this.owner = owner;
        this.target = target;
        this.currentTheme = currentTheme;
    }

    public Theme currentTheme() { return currentTheme; }

    public static InteractionResult open(Level level, BlockPos pos, Player player, InteractionHand hand) {
        BlockState clicked = level.getBlockState(pos);
        if (!(clicked.getBlock() instanceof ClassicArcadeBlock cabinet)) return InteractionResult.PASS;

        BlockPos origin = cabinet.structureOrigin(clicked, pos);
        BlockState state = editableCabinet(level, origin, player, hand);
        if (state == null) return InteractionResult.FAIL;
        if (level.isClientSide) return InteractionResult.SUCCESS;
        if (!(player instanceof ServerPlayer server)) return InteractionResult.PASS;

        Theme theme = state.getValue(ClassicArcadeBlock.THEME);
        Target target = new Target(origin, state, hand, player.getItemInHand(hand));
        MenuRegistry.openExtendedMenu(server, new ExtendedMenuProvider() {
            @Override public Component getDisplayName() {
                return Component.translatable("screen.craftdistrict.arcade_theme.title");
            }

            @Override public AbstractContainerMenu createMenu(int id, Inventory inventory, Player ignored) {
                return new ArcadeThemeMenu(id, inventory.player, target, theme);
            }

            @Override public void saveExtraData(FriendlyByteBuf data) { data.writeEnum(theme); }
        });
        return InteractionResult.CONSUME;
    }

    private static BlockState editableCabinet(Level level, BlockPos origin, Player player, InteractionHand hand) {
        if (player == null || hand == null || player.level() != level || !player.isAlive() || player.isSpectator()
                || !player.mayBuild() || !(player.getItemInHand(hand).getItem() instanceof WrenchItem)
                || player.distanceToSqr(origin.getX() + .5, origin.getY() + 1, origin.getZ() + .5) > 64
                || !level.hasChunkAt(origin) || !level.getWorldBorder().isWithinBounds(origin)
                || !level.mayInteract(player, origin) || !level.mayInteract(player, origin.above())) return null;

        BlockState state = level.getBlockState(origin);
        return state.getBlock() instanceof ClassicArcadeBlock cabinet && state.getValue(ClassicArcadeBlock.PRIMARY)
                && cabinet.isStructureComplete(state, level, origin) ? state : null;
    }

    @Override public boolean stillValid(Player player) {
        if (player != owner) return false;
        if (player.level().isClientSide) return true;
        return target != null && owner.getItemInHand(target.hand()) == target.wrench()
                && editableCabinet(owner.level(), target.origin(), owner, target.hand()) == target.state();
    }

    @Override public boolean clickMenuButton(Player player, int button) {
        if (button < 0 || button >= THEMES.length || !(player instanceof ServerPlayer)
                || player.containerMenu != this || !stillValid(player)) return false;

        Theme theme = THEMES[button];
        if (theme != currentTheme) {
            ClassicArcadeBlock cabinet = (ClassicArcadeBlock) target.state().getBlock();
            if (!cabinet.setTheme(player.level(), target.origin(), target.state(), theme)) return false;
            WrenchItem.used(player, target.hand(), target.wrench());
        }
        player.closeContainer();
        return true;
    }

    @Override public ItemStack quickMoveStack(Player player, int slot) { return ItemStack.EMPTY; }
}
