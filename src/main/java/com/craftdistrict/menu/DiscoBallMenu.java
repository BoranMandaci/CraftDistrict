package com.craftdistrict.menu;

import com.craftdistrict.block.DiscoBallBlockEntity;
import com.craftdistrict.block.DiscoBallBlockEntity.Settings;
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

/** One vanilla menu-button request commits the complete selection. */
public final class DiscoBallMenu extends AbstractContainerMenu {
    private record Target(DiscoBallBlockEntity ball, InteractionHand hand, ItemStack wrench) { }

    private final Player owner;
    private final Target target;
    private final Settings initial;

    public DiscoBallMenu(int id, Inventory inventory, FriendlyByteBuf data) {
        this(id, inventory.player, null, Settings.fromButton(data.readUnsignedByte()));
    }

    private DiscoBallMenu(int id, Player owner, Target target, Settings initial) {
        super(CraftDistrictGame.DISCO_SETTINGS.get(), id);
        this.owner = owner;
        this.target = target;
        this.initial = initial == null ? Settings.DEFAULT : initial;
    }

    public Settings initial() { return initial; }

    public static InteractionResult open(Level level, BlockPos pos, Player player, InteractionHand hand) {
        if (!canEdit(level, pos, player, hand)) return InteractionResult.FAIL;
        if (level.isClientSide) return InteractionResult.SUCCESS;
        if (!(player instanceof ServerPlayer server) || !(level.getBlockEntity(pos) instanceof DiscoBallBlockEntity ball))
            return InteractionResult.PASS;

        Target target = new Target(ball, hand, player.getItemInHand(hand));
        Settings initial = ball.settings();
        MenuRegistry.openExtendedMenu(server, new ExtendedMenuProvider() {
            @Override public Component getDisplayName() {
                return Component.translatable("screen.craftdistrict.disco_ball.title");
            }

            @Override public AbstractContainerMenu createMenu(int id, Inventory inventory, Player ignored) {
                return new DiscoBallMenu(id, inventory.player, target, initial);
            }

            @Override public void saveExtraData(FriendlyByteBuf data) { data.writeByte(initial.buttonId()); }
        });
        return InteractionResult.CONSUME;
    }

    private static boolean canEdit(Level level, BlockPos pos, Player player, InteractionHand hand) {
        return player != null && hand != null && player.level() == level && player.isAlive() && !player.isSpectator()
                && player.mayBuild() && player.getItemInHand(hand).getItem() instanceof WrenchItem
                && player.distanceToSqr(pos.getX() + .5, pos.getY() + .5, pos.getZ() + .5) <= 64
                && level.hasChunkAt(pos) && level.getWorldBorder().isWithinBounds(pos) && level.mayInteract(player, pos);
    }

    @Override public boolean stillValid(Player player) {
        if (player != owner) return false;
        Level level = player.level();
        if (level.isClientSide) return true;
        if (target == null || owner.getItemInHand(target.hand()) != target.wrench()) return false;
        var ball = target.ball();
        BlockPos pos = ball.getBlockPos();
        return !ball.isRemoved() && canEdit(level, pos, player, target.hand()) && level.getBlockEntity(pos) == ball
                && ball.settings().equals(initial);
    }

    @Override public boolean clickMenuButton(Player player, int button) {
        Settings selected = Settings.fromButton(button);
        if (selected == null || !(player instanceof ServerPlayer server) || player.containerMenu != this || !stillValid(player))
            return false;
        if (target.ball().configure(server.serverLevel(), selected))
            WrenchItem.used(player, target.hand(), target.wrench());
        player.closeContainer();
        return true;
    }

    @Override public ItemStack quickMoveStack(Player player, int slot) { return ItemStack.EMPTY; }
}
