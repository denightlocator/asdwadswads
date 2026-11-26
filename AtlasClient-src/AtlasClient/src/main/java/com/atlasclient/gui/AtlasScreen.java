package com.atlasclient.gui;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

/**
 * Atlas Client main menu.
 *
 * Layout follows the reference screenshot: left sidebar with tabs, top logo +
 * search bar, and a grid of category columns — but with all module toggles
 * removed, since this is not a cheat client. Blue themed via {@link Theme}.
 *
 * Open in-game with Right Shift (see {@link com.atlasclient.AtlasClient}).
 */
public class AtlasScreen extends Screen {

    private static final String[] TABS = {
            "Modules", "Settings", "Visuals", "HUD", "Profiles", "Configs", "About"
    };

    private static final String[] CATEGORIES = {
            "ESP & World", "Mine & Move", "Staff & Fun", "Visuals", "Combat", "Client"
    };

    private static final int SIDEBAR_X = 8;
    private static final int SIDEBAR_W = 146;
    private static final int TOP_H = 60;
    private static final int MARGIN = 8;
    private static final int NAV_ITEM_H = 28;
    private static final int NAV_ITEM_GAP = 4;
    private static final int NAV_START_OFFSET = 12;

    private int selectedTab = 0;
    private TextFieldWidget searchBox;
    private int searchX;
    private int searchY;
    private int searchW;
    private static final int SEARCH_H = 22;

    public AtlasScreen() {
        super(Text.literal("Atlas Client"));
    }

    @Override
    protected void init() {
        String previousText = searchBox != null ? searchBox.getText() : "";

        searchX = (int) (width * 0.30);
        searchY = 19;
        searchW = Math.max(80, width - searchX - 110);

        searchBox = new TextFieldWidget(textRenderer, searchX, searchY, searchW, SEARCH_H, Text.literal(""));
        searchBox.setPlaceholder(Text.literal("Search modules..."));
        searchBox.setMaxLength(64);
        searchBox.setEditableColor(Theme.TEXT);
        if (!previousText.isEmpty()) {
            searchBox.setText(previousText);
        }
        addDrawableChild(searchBox);
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.fill(0, 0, width, height, Theme.BG);
        drawDecorations(ctx);
        drawTopBar(ctx, mouseX, mouseY);
        drawSidebar(ctx, mouseX, mouseY);
        drawContent(ctx, mouseX, mouseY);
        drawWindowButtons(ctx, mouseX, mouseY);
        drawBottomChevrons(ctx);

        // Children (the search field) render on top of everything.
        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        double mx = click.x();
        double my = click.y();

        if (click.button() == 0) {
            // Window buttons (top-right).
            int wy = 17;
            if (UiKit.inside(mx, my, width - 26, wy, 12, 12)) {
                close();
                return true;
            }
            if (UiKit.inside(mx, my, width - 48, wy, 12, 12)
                    || UiKit.inside(mx, my, width - 70, wy, 12, 12)) {
                return true; // minimize / maximize are decorative
            }

            // Sidebar tabs.
            for (int i = 0; i < TABS.length; i++) {
                if (UiKit.inside(mx, my, SIDEBAR_X + 6, navItemY(i), SIDEBAR_W - 12, NAV_ITEM_H)) {
                    selectedTab = i;
                    return true;
                }
            }
        }
        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    // ------------------------------------------------------------------
    // Layout helpers
    // ------------------------------------------------------------------

    private int navItemY(int index) {
        return TOP_H + 6 + NAV_START_OFFSET + index * (NAV_ITEM_H + NAV_ITEM_GAP);
    }

    private int contentX() {
        return SIDEBAR_X + SIDEBAR_W + 8;
    }

    private int contentY() {
        return TOP_H + 6;
    }

    // ------------------------------------------------------------------
    // Drawing
    // ------------------------------------------------------------------

    private void drawDecorations(DrawContext ctx) {
        // Diagonal blue streaks behind everything (top-left, top-right, bottom-right).
        UiKit.stripe(ctx, -60, 150, 360, -3, 30, Theme.STRIPE_SOFT);
        UiKit.stripe(ctx, -60, 192, 360, -3, 6, Theme.STRIPE_MID);
        UiKit.stripe(ctx, width - 340, -40, 380, 3, 22, Theme.STRIPE_SOFT);
        UiKit.stripe(ctx, width - 280, -28, 340, 3, 4, Theme.STRIPE_BRIGHT);
        UiKit.stripe(ctx, width - 360, height - 30, 380, -3, 18, Theme.STRIPE_SOFT);
    }

    private void drawTopBar(DrawContext ctx, int mouseX, int mouseY) {
        ctx.fill(0, 0, width, TOP_H, Theme.TOPBAR_BG);
        ctx.fill(0, TOP_H - 1, width, TOP_H, Theme.BORDER_SOFT);

        // Logo: crown + scaled two-tone title.
        UiKit.crown(ctx, 16, 14, 16, Theme.ACCENT, Theme.TOPBAR_BG);

        var matrices = ctx.getMatrices();
        matrices.pushMatrix();
        matrices.translate(40f, 12f);
        matrices.scale(1.6f, 1.6f);
        String first = "Atlas ";
        ctx.drawTextWithShadow(textRenderer, first, 0, 0, Theme.TEXT);
        ctx.drawTextWithShadow(textRenderer, "Client", textRenderer.getWidth(first), 0, Theme.ACCENT_BRIGHT);
        matrices.popMatrix();

        ctx.drawTextWithShadow(textRenderer, "client menu", 41, 34, Theme.TEXT_DIM);

        // Search field frame + magnifier (the field itself is a child widget).
        int frameColor = searchBox != null && searchBox.isFocused() ? Theme.ACCENT : Theme.BORDER;
        UiKit.border(ctx, searchX - 2, searchY - 2, searchW + 4, SEARCH_H + 4, frameColor);
        UiKit.magnifier(ctx, searchX - 18, searchY + 6, Theme.ACCENT);
    }

    private void drawSidebar(DrawContext ctx, int mouseX, int mouseY) {
        int sy = contentY();
        int sh = height - sy - MARGIN;
        if (sh < 60) {
            return;
        }

        ctx.fill(SIDEBAR_X, sy, SIDEBAR_X + SIDEBAR_W, sy + sh, Theme.SIDEBAR_BG);
        UiKit.border(ctx, SIDEBAR_X, sy, SIDEBAR_W, sh, Theme.BORDER_SOFT);

        for (int i = 0; i < TABS.length; i++) {
            int x = SIDEBAR_X + 6;
            int w = SIDEBAR_W - 12;
            int y = navItemY(i);
            boolean active = i == selectedTab;
            boolean hover = UiKit.inside(mouseX, mouseY, x, y, w, NAV_ITEM_H);

            if (active) {
                ctx.fillGradient(x, y, x + w, y + NAV_ITEM_H, Theme.ACCENT_DARK, Theme.ACCENT_DEEP);
                ctx.fill(x, y, x + 3, y + NAV_ITEM_H, Theme.ACCENT_BRIGHT);
            } else if (hover) {
                ctx.fill(x, y, x + w, y + NAV_ITEM_H, Theme.HOVER_BG);
            }

            int iconColor = active ? Theme.TEXT : (hover ? Theme.ACCENT_BRIGHT : Theme.TEXT_DIM);
            UiKit.navIcon(ctx, i, x + 10, y + (NAV_ITEM_H - 10) / 2, iconColor, Theme.SIDEBAR_BG);

            int textColor = active || hover ? Theme.TEXT : Theme.TEXT_DIM;
            ctx.drawTextWithShadow(textRenderer, TABS[i], x + 28, y + (NAV_ITEM_H - 8) / 2, textColor);
        }

        // Version card at the bottom of the sidebar.
        int cardH = 54;
        int cardY = sy + sh - cardH - 8;
        int cx = SIDEBAR_X + 6;
        int cw = SIDEBAR_W - 12;
        if (cardY > navItemY(TABS.length - 1) + NAV_ITEM_H) {
            ctx.fill(cx, cardY, cx + cw, cardY + cardH, Theme.PANEL_BG);
            UiKit.border(ctx, cx, cardY, cw, cardH, Theme.BORDER);
            UiKit.crown(ctx, cx + cw / 2 - 8, cardY + 6, 16, Theme.ACCENT, Theme.PANEL_BG);
            ctx.drawCenteredTextWithShadow(textRenderer, "Atlas Client", cx + cw / 2, cardY + 26, Theme.TEXT);
            ctx.drawCenteredTextWithShadow(textRenderer, "v1.0.0", cx + cw / 2, cardY + 38, Theme.ACCENT_BRIGHT);
        }
    }

    private void drawContent(DrawContext ctx, int mouseX, int mouseY) {
        int x = contentX();
        int y = contentY();
        int w = width - x - MARGIN;
        int h = height - y - 26; // leave room for the bottom chevrons
        if (w < 60 || h < 60) {
            return;
        }

        switch (selectedTab) {
            case 0 -> drawCategoryColumns(ctx, x, y, w, h);
            case 1 -> drawSettings(ctx, x, y, w, h);
            case 6 -> drawAbout(ctx, x, y, w, h);
            default -> drawEmptyTab(ctx, x, y, w, h, TABS[selectedTab]);
        }
    }

    /** Six category columns with headers — bodies intentionally empty (no modules). */
    private void drawCategoryColumns(DrawContext ctx, int x, int y, int w, int h) {
        int n = CATEGORIES.length;
        int gap = 8;
        int colW = (w - gap * (n - 1)) / n;

        for (int i = 0; i < n; i++) {
            int cx = x + i * (colW + gap);
            ctx.fill(cx, y, cx + colW, y + h, Theme.PANEL_BG);
            UiKit.border(ctx, cx, y, colW, h, Theme.BORDER);

            // Header strip
            ctx.fill(cx + 1, y + 1, cx + colW - 1, y + 25, Theme.HEADER_BG);
            ctx.fill(cx + 1, y + 25, cx + colW - 1, y + 26, Theme.BORDER);
            UiKit.categoryIcon(ctx, i, cx + 7, y + 8, Theme.ACCENT_BRIGHT, Theme.HEADER_BG);
            ctx.drawTextWithShadow(textRenderer, CATEGORIES[i], cx + 21, y + 9, Theme.TEXT);
            UiKit.chevronDown(ctx, cx + colW - 15, y + 10, Theme.ACCENT);

            // Empty state — all modules were removed on purpose.
            String hint = "No modules";
            int tw = textRenderer.getWidth(hint);
            ctx.drawTextWithShadow(textRenderer, hint, cx + (colW - tw) / 2, y + h / 2, Theme.TEXT_FAINT);
        }
    }

    private void drawPanelFrame(DrawContext ctx, int x, int y, int w, int h, String title, int iconKind) {
        ctx.fill(x, y, x + w, y + h, Theme.PANEL_BG);
        UiKit.border(ctx, x, y, w, h, Theme.BORDER);
        ctx.fill(x + 1, y + 1, x + w - 1, y + 25, Theme.HEADER_BG);
        ctx.fill(x + 1, y + 25, x + w - 1, y + 26, Theme.BORDER);
        if (iconKind >= 0) {
            UiKit.navIcon(ctx, iconKind, x + 8, y + 8, Theme.ACCENT_BRIGHT, Theme.HEADER_BG);
            ctx.drawTextWithShadow(textRenderer, title, x + 26, y + 9, Theme.TEXT);
        } else {
            ctx.drawTextWithShadow(textRenderer, title, x + 10, y + 9, Theme.TEXT);
        }
        UiKit.chevronDown(ctx, x + w - 15, y + 10, Theme.ACCENT);
    }

    private void drawSettings(DrawContext ctx, int x, int y, int w, int h) {
        drawPanelFrame(ctx, x, y, w, h, "Settings", 1);

        String[][] rows = {
                {"Theme", "Blue"},
                {"Menu key", "Right Shift"},
                {"Version", "1.0.0"},
                {"Minecraft", "1.21.11"},
                {"Loader", "Fabric"},
        };

        int rowY = y + 40;
        for (String[] row : rows) {
            ctx.drawTextWithShadow(textRenderer, row[0], x + 16, rowY, Theme.TEXT_DIM);
            int valueWidth = textRenderer.getWidth(row[1]);
            ctx.drawTextWithShadow(textRenderer, row[1], x + w - 16 - valueWidth, rowY, Theme.TEXT);
            ctx.fill(x + 16, rowY + 16, x + w - 16, rowY + 17, Theme.BORDER_SOFT);
            rowY += 26;
        }
    }

    private void drawEmptyTab(DrawContext ctx, int x, int y, int w, int h, String title) {
        drawPanelFrame(ctx, x, y, w, h, title, -1);
        String hint = "Nothing here yet";
        int tw = textRenderer.getWidth(hint);
        ctx.drawTextWithShadow(textRenderer, hint, x + (w - tw) / 2, y + h / 2, Theme.TEXT_FAINT);
    }

    private void drawAbout(DrawContext ctx, int x, int y, int w, int h) {
        drawPanelFrame(ctx, x, y, w, h, "About", 6);

        String[] lines = {
                "Atlas Client",
                "Version 1.0.0",
                "Fabric \u2022 Minecraft 1.21.11",
                "Open in-game with Right Shift",
                "Blue themed client menu \u2014 no modules",
        };
        int[] colors = {
                Theme.ACCENT_BRIGHT,
                Theme.TEXT,
                Theme.TEXT_DIM,
                Theme.TEXT_DIM,
                Theme.TEXT_FAINT,
        };

        int lineY = y + h / 2 - lines.length * 7;
        for (int i = 0; i < lines.length; i++) {
            ctx.drawCenteredTextWithShadow(textRenderer, lines[i], x + w / 2, lineY, colors[i]);
            lineY += 14;
        }
    }

    private void drawWindowButtons(DrawContext ctx, int mouseX, int mouseY) {
        int wy = 17;
        boolean minHover = UiKit.inside(mouseX, mouseY, width - 70, wy, 12, 12);
        boolean maxHover = UiKit.inside(mouseX, mouseY, width - 48, wy, 12, 12);
        boolean closeHover = UiKit.inside(mouseX, mouseY, width - 26, wy, 12, 12);

        if (minHover || maxHover || closeHover) {
            ctx.fill(width - 72, wy - 3, width - 12, wy + 15, Theme.HOVER_BG);
        }

        // minimize: underscore
        ctx.fill(width - 68, wy + 8, width - 58, wy + 9, minHover ? Theme.TEXT : Theme.TEXT_DIM);
        // maximize: square outline
        int mx = width - 46;
        UiKit.border(ctx, mx, wy + 1, 10, 10, maxHover ? Theme.TEXT : Theme.TEXT_DIM);
        // close: X
        int kx = width - 24;
        int closeColor = closeHover ? Theme.ACCENT_BRIGHT : Theme.TEXT_DIM;
        for (int i = 0; i < 9; i++) {
            ctx.fill(kx + i, wy + 1 + i, kx + i + 1, wy + 2 + i, closeColor);
            ctx.fill(kx + 8 - i, wy + 1 + i, kx + 9 - i, wy + 2 + i, closeColor);
        }
    }

    private void drawBottomChevrons(DrawContext ctx) {
        int cx = width / 2 - 16;
        int cy = height - 18;
        for (int c = 0; c < 3; c++) {
            int x0 = cx + c * 11;
            for (int i = 0; i < 6; i++) {
                ctx.fill(x0 + i, cy + 10 - i, x0 + i + 1, cy + 11 - i, Theme.STRIPE_BRIGHT);
            }
        }
    }
}
