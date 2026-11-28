package com.craftdistrict.client;

import com.craftdistrict.block.ClassicArcadeBlock.Theme;
import com.craftdistrict.menu.ArcadeThemeMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

import java.util.Arrays;

public final class ArcadeThemeScreen extends AbstractContainerScreen<ArcadeThemeMenu> {
    private static final String TEXT = "screen.craftdistrict.arcade_theme.";
    private static final int ATLAS_SIZE = 256;
    private static final int THEMES_PER_PAGE = 4;
    private static final Theme[] THEMES = Theme.values();
    private static final int PAGE_COUNT = (THEMES.length + THEMES_PER_PAGE - 1) / THEMES_PER_PAGE;
    private static final ResourceLocation[] ART = Arrays.stream(THEMES)
            .map(theme -> ResourceLocation.tryParse("craftdistrict:textures/block/game/arcade_" + theme.getSerializedName() + ".png"))
            .toArray(ResourceLocation[]::new);
    private static final int[] ACCENTS = {0xff72e4f0, 0xffebc982, 0xfffb8673, 0xfffe94ba, 0xffc4a4f4,
            0xffffbd69, 0xff77f5ca, 0xffffae61};

    private final ThemeButton[] themeButtons = new ThemeButton[THEMES.length];
    private Theme selected;
    private int page;
    private Button previousPage;
    private Button nextPage;
    private Button apply;

    public ArcadeThemeScreen(ArcadeThemeMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        imageWidth = 266;
        imageHeight = 192;
        selected = menu.currentTheme();
        page = selected.ordinal() / THEMES_PER_PAGE;
    }

    @Override protected void init() {
        super.init();
        for (Theme theme : THEMES) {
            int row = theme.ordinal() % THEMES_PER_PAGE;
            themeButtons[theme.ordinal()] = addRenderableWidget(new ThemeButton(theme, leftPos + 10, topPos + 36 + row * 26));
        }
        previousPage = addRenderableWidget(Button.builder(Component.literal("<"), pressed -> showPage(page - 1))
                .createNarration(defaultMessage -> Component.translatable("book.pageIndicator", page, PAGE_COUNT))
                .bounds(leftPos + 10, topPos + 143, 23, 16).build());
        nextPage = addRenderableWidget(Button.builder(Component.literal(">"), pressed -> showPage(page + 1))
                .createNarration(defaultMessage -> Component.translatable("book.pageIndicator", page + 2, PAGE_COUNT))
                .bounds(leftPos + 113, topPos + 143, 23, 16).build());
        showPage(page);
        apply = addRenderableWidget(Button.builder(Component.translatable(TEXT + "apply"), pressed -> {
            if (minecraft != null && minecraft.gameMode != null) {
                minecraft.gameMode.handleInventoryButtonClick(menu.containerId, selected.ordinal());
            }
        }).bounds(leftPos + 145, topPos + 164, 111, 20).build());
        apply.active = selected != menu.currentTheme();
        addRenderableWidget(Button.builder(CommonComponents.GUI_CANCEL, pressed -> onClose())
                .bounds(leftPos + 10, topPos + 168, 126, 16).build());
    }

    private void showPage(int newPage) {
        page = newPage;
        previousPage.active = page > 0;
        nextPage.active = page + 1 < PAGE_COUNT;
        for (ThemeButton button : themeButtons) {
            button.visible = button.theme.ordinal() / THEMES_PER_PAGE == page;
            button.active = button.visible;
        }
    }

    private void select(Theme choice) {
        selected = choice;
        apply.active = selected != menu.currentTheme();
    }

    private static void preview(GuiGraphics g, Theme theme, int x, int y, int width, int height) {
        g.blit(ART[theme.ordinal()], x, y, width, height, 118, 4, 133, 101, ATLAS_SIZE, ATLAS_SIZE);
    }

    @Override protected void renderBg(GuiGraphics g, float delta, int mouseX, int mouseY) {
        int x = leftPos, y = topPos;
        g.fill(x, y, x + imageWidth, y + imageHeight, 0xff40515f);
        g.fill(x + 1, y + 1, x + imageWidth - 1, y + imageHeight - 1, 0xff111924);
        g.fill(x + 10, y + 29, x + imageWidth - 10, y + 31, 0xff293844);
        g.fill(x + 145, y + 36, x + 256, y + 157, 0xff2b3947);
        g.fill(x + 146, y + 37, x + 255, y + 156, 0xff0c131e);
        g.fill(x + 145, y + 36, x + 256, y + 38, ACCENTS[selected.ordinal()]);
        g.blit(ART[selected.ordinal()], x + 149, y + 41, 103, 18, 4, 116, 244, 37, ATLAS_SIZE, ATLAS_SIZE);
        preview(g, selected, x + 149, y + 64, 103, 73);
    }

    @Override protected void renderLabels(GuiGraphics g, int mouseX, int mouseY) {
        g.drawCenteredString(font, title, imageWidth / 2, 7, 0xffedf4f5);
        var current = Component.translatable(TEXT + "current", menu.currentTheme().title());
        g.drawCenteredString(font, current, imageWidth / 2, 18, 0xff9ab2bf);
        g.drawCenteredString(font, (page + 1) + " / " + PAGE_COUNT, 73, 147, 0xff9ab2bf);
        var genre = Component.translatable(TEXT + "genre." + selected.getSerializedName());
        g.drawCenteredString(font, genre, 200, 143, ACCENTS[selected.ordinal()]);
    }

    @Override public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        //? if <1.21 {
        /*renderBackground(g);
        *///?}
        super.render(g, mouseX, mouseY, delta);
    }

    private final class ThemeButton extends Button {
        private final Theme theme;

        ThemeButton(Theme theme, int x, int y) {
            super(x, y, 126, 23, theme.title(), pressed -> select(theme), DEFAULT_NARRATION);
            this.theme = theme;
        }

        @Override protected void renderWidget(GuiGraphics g, int mouseX, int mouseY, float delta) {
            int x = getX(), y = getY();
            int accent = ACCENTS[theme.ordinal()];
            g.fill(x, y, x + width, y + height, theme == selected ? accent : 0xff334658);
            g.fill(x + 1, y + 1, x + width - 1, y + height - 1,
                    theme == selected ? 0xff253949 : isHoveredOrFocused() ? 0xff213343 : 0xff192531);
            preview(g, theme, x + 4, y + 3, 25, 17);
            if (theme == menu.currentTheme()) g.fill(x + 121, y + 9, x + 124, y + 13, accent);
            g.drawString(font, getMessage(), x + 33, y + 8, 0xffe8eff1, false);
        }
    }
}
