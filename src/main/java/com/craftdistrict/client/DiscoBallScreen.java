package com.craftdistrict.client;

import com.craftdistrict.block.DiscoBallBlockEntity.Effect;
import com.craftdistrict.block.DiscoBallBlockEntity.Settings;
import com.craftdistrict.block.DiscoBallBlockEntity.Speed;
import com.craftdistrict.menu.DiscoBallMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.narration.NarratedElementType;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import java.util.Locale;
import java.util.function.BooleanSupplier;

public final class DiscoBallScreen extends AbstractContainerScreen<DiscoBallMenu> {
    private Settings selected;
    private Button apply;
    private boolean pending;

    public DiscoBallScreen(DiscoBallMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        selected = menu.initial();
        imageWidth = 256;
        imageHeight = 184;
    }

    private static Component text(String key) {
        return Component.translatable("screen.craftdistrict.disco_ball." + key);
    }

    @Override protected void init() {
        super.init();
        option("off", 0, 2, 49, () -> !selected.powered(), () -> select(new Settings(false, selected.speed(), selected.effect())));
        option("on", 1, 2, 49, () -> selected.powered(), () -> select(new Settings(true, selected.speed(), selected.effect())));

        var speeds = Speed.values();
        for (Speed speed : speeds)
            option(speed.name().toLowerCase(Locale.ROOT), speed.ordinal(), speeds.length, 89,
                    () -> selected.speed() == speed, () -> select(new Settings(selected.powered(), speed, selected.effect())));
        var effects = Effect.values();
        for (Effect effect : effects)
            option(effect.name().toLowerCase(Locale.ROOT), effect.ordinal(), effects.length, 129,
                    () -> selected.effect() == effect, () -> select(new Settings(selected.powered(), selected.speed(), effect)));

        addRenderableWidget(new AccessControlButton(leftPos + 12, topPos + 155, 112, 20, CommonComponents.GUI_CANCEL, pressed -> onClose()));
        apply = addRenderableWidget(new AccessControlButton(leftPos + 132, topPos + 155, 112, 20, CommonComponents.GUI_DONE, pressed -> {
            if (pending || minecraft == null || minecraft.gameMode == null) return;
            pending = true;
            apply.active = false;
            minecraft.gameMode.handleInventoryButtonClick(menu.containerId, selected.buttonId());
        }));
        apply.active = !pending && !selected.equals(menu.initial());
    }

    private void select(Settings settings) {
        if (pending) return;
        selected = settings;
        apply.active = !settings.equals(menu.initial());
    }

    private void option(String label, int index, int columns, int row, BooleanSupplier checked, Runnable select) {
        int left = leftPos + 12 + 236 * index / columns;
        int width = leftPos + 12 + 236 * (index + 1) / columns - left - 4;
        addRenderableWidget(new SettingButton(left, topPos + row, width, text(label), checked, select));
    }

    @Override protected void renderBg(GuiGraphics graphics, float partial, int mouseX, int mouseY) {
        graphics.fill(leftPos, topPos, leftPos + imageWidth, topPos + imageHeight, 0xff405461);
        graphics.fill(leftPos + 1, topPos + 1, leftPos + imageWidth - 1, topPos + imageHeight - 1, 0xff17212a);
        graphics.fill(leftPos + 12, topPos + 27, leftPos + imageWidth - 12, topPos + 28, 0xff334854);
    }

    @Override protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawCenteredString(font, title, imageWidth / 2, 12, 0xffeff5f5);
        graphics.drawString(font, text("power"), 12, 36, 0xffa9c3cb, false);
        graphics.drawString(font, text("speed"), 12, 76, 0xffa9c3cb, false);
        graphics.drawString(font, text("effect"), 12, 116, 0xffa9c3cb, false);
    }

    @Override public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        //? if <1.21 {
        /*renderBackground(graphics);
        *///?}
        super.render(graphics, mouseX, mouseY, delta);
    }

    private final class SettingButton extends Button {
        private final BooleanSupplier checked;

        SettingButton(int x, int y, int width, Component label, BooleanSupplier checked, Runnable select) {
            super(x, y, width, 21, label, pressed -> select.run(), DEFAULT_NARRATION);
            this.checked = checked;
        }

        @Override protected void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
            boolean choice = checked.getAsBoolean();
            graphics.fill(getX(), getY(), getX() + width, getY() + height, choice ? 0xff7dd8ca : 0xff405461);
            int fill = choice ? 0xff234a4d : !pending && isHoveredOrFocused() ? 0xff304652 : 0xff253540;
            graphics.fill(getX() + 1, getY() + 1, getX() + width - 1, getY() + height - 1, fill);
            renderScrollingString(graphics, font, 4, pending ? 0xff91a1b1 : 0xffedf4f4);
        }

        @Override public void updateWidgetNarration(NarrationElementOutput output) {
            super.updateWidgetNarration(output);
            if (checked.getAsBoolean()) output.add(NarratedElementType.HINT, text("selected"));
        }
    }
}
