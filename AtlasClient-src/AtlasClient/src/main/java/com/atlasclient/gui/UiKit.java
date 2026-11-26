package com.atlasclient.gui;

import net.minecraft.client.gui.DrawContext;

/**
 * Small drawing helpers used by {@link AtlasScreen} (borders, icons, stripes).
 * Everything is drawn with plain fills so there are no texture dependencies.
 */
public final class UiKit {

    private UiKit() {
    }

    public static boolean inside(double mx, double my, int x, int y, int w, int h) {
        return mx >= x && mx < x + w && my >= y && my < y + h;
    }

    /** 1 px rectangle outline. */
    public static void border(DrawContext c, int x, int y, int w, int h, int color) {
        c.fill(x, y, x + w, y + 1, color);
        c.fill(x, y + h - 1, x + w, y + h, color);
        c.fill(x, y, x + 1, y + h, color);
        c.fill(x + w - 1, y, x + w, y + h, color);
    }

    /** Down-pointing chevron (8x5). */
    public static void chevronDown(DrawContext c, int x, int y, int color) {
        for (int i = 0; i < 4; i++) {
            c.fill(x + i, y + i, x + i + 1, y + i + 1, color);
            c.fill(x + 7 - i, y + i, x + 8 - i, y + i + 1, color);
        }
    }

    /** Pixel-art crown. */
    public static void crown(DrawContext c, int x, int y, int w, int color, int cutColor) {
        c.fill(x, y, x + 2, y + 2, color);
        c.fill(x + w / 2 - 1, y, x + w / 2 + 1, y + 2, color);
        c.fill(x + w - 2, y, x + w, y + 2, color);
        c.fill(x, y + 2, x + w, y + 5, color);
        c.fill(x - 1, y + 5, x + w + 1, y + 7, color);
        c.fill(x + w / 2 - 1, y + 3, x + w / 2 + 1, y + 4, cutColor);
    }

    /** Search magnifier glyph (ring + handle). */
    public static void magnifier(DrawContext c, int x, int y, int color) {
        border(c, x, y, 7, 7, color);
        for (int i = 0; i < 3; i++) {
            c.fill(x + 6 + i, y + 6 + i, x + 7 + i, y + 7 + i, color);
        }
    }

    /**
     * 10x10 sidebar tab icons:
     * 0 Modules, 1 Settings, 2 Visuals, 3 HUD, 4 Profiles, 5 Configs, 6 About.
     */
    public static void navIcon(DrawContext c, int kind, int x, int y, int color, int bg) {
        switch (kind) {
            case 0 -> { // 2x2 grid
                c.fill(x, y, x + 4, y + 4, color);
                c.fill(x + 6, y, x + 10, y + 4, color);
                c.fill(x, y + 6, x + 4, y + 10, color);
                c.fill(x + 6, y + 6, x + 10, y + 10, color);
            }
            case 1 -> { // gear
                border(c, x + 1, y + 1, 8, 8, color);
                c.fill(x + 4, y + 4, x + 6, y + 6, color);
                c.fill(x + 4, y, x + 6, y + 1, color);
                c.fill(x + 4, y + 9, x + 6, y + 10, color);
                c.fill(x, y + 4, x + 1, y + 6, color);
                c.fill(x + 9, y + 4, x + 10, y + 6, color);
            }
            case 2 -> { // eye
                c.fill(x + 2, y + 2, x + 8, y + 3, color);
                c.fill(x + 1, y + 3, x + 9, y + 4, color);
                c.fill(x, y + 4, x + 10, y + 6, color);
                c.fill(x + 1, y + 6, x + 9, y + 7, color);
                c.fill(x + 2, y + 7, x + 8, y + 8, color);
                c.fill(x + 4, y + 4, x + 6, y + 6, bg);
            }
            case 3 -> { // bar chart
                c.fill(x, y + 6, x + 2, y + 10, color);
                c.fill(x + 4, y + 3, x + 6, y + 10, color);
                c.fill(x + 8, y, x + 10, y + 10, color);
            }
            case 4 -> { // person
                c.fill(x + 3, y, x + 7, y + 4, color);
                c.fill(x + 1, y + 5, x + 9, y + 7, color);
                c.fill(x + 2, y + 7, x + 8, y + 8, color);
                c.fill(x + 3, y + 8, x + 7, y + 9, color);
            }
            case 5 -> { // folder
                c.fill(x, y + 2, x + 4, y + 4, color);
                c.fill(x, y + 4, x + 10, y + 9, color);
                c.fill(x + 1, y + 6, x + 9, y + 7, bg);
            }
            case 6 -> { // info
                border(c, x + 1, y + 1, 8, 8, color);
                c.fill(x + 4, y + 3, x + 6, y + 5, color);
                c.fill(x + 4, y + 6, x + 6, y + 8, color);
            }
            default -> {
            }
        }
    }

    /**
     * 8x9 category icons for column headers:
     * 0 cube, 1 pickaxe, 2 crown, 3 eye, 4 swords, 5 gear.
     */
    public static void categoryIcon(DrawContext c, int kind, int x, int y, int color, int bg) {
        switch (kind) {
            case 0 -> { // cube
                border(c, x, y, 8, 9, color);
                c.fill(x + 1, y + 4, x + 7, y + 5, color);
                c.fill(x + 3, y + 1, x + 4, y + 8, color);
            }
            case 1 -> { // pickaxe
                for (int i = 0; i < 8; i++) {
                    c.fill(x + i, y + 8 - i, x + i + 1, y + 9 - i, color);
                }
                c.fill(x + 2, y, x + 8, y + 2, color);
                c.fill(x + 6, y + 2, x + 8, y + 3, color);
            }
            case 2 -> { // crown
                c.fill(x, y + 1, x + 2, y + 3, color);
                c.fill(x + 3, y + 1, x + 5, y + 3, color);
                c.fill(x + 6, y + 1, x + 8, y + 3, color);
                c.fill(x, y + 3, x + 8, y + 6, color);
                c.fill(x, y + 6, x + 8, y + 7, color);
            }
            case 3 -> { // eye
                c.fill(x + 2, y + 2, x + 6, y + 3, color);
                c.fill(x + 1, y + 3, x + 7, y + 4, color);
                c.fill(x, y + 4, x + 8, y + 6, color);
                c.fill(x + 1, y + 6, x + 7, y + 7, color);
                c.fill(x + 2, y + 7, x + 6, y + 8, color);
                c.fill(x + 3, y + 4, x + 5, y + 6, bg);
            }
            case 4 -> { // crossed swords
                for (int i = 0; i < 8; i++) {
                    c.fill(x + i, y + i, x + i + 1, y + i + 1, color);
                    c.fill(x + 7 - i, y + i, x + 8 - i, y + i + 1, color);
                }
            }
            case 5 -> { // gear
                border(c, x, y, 8, 8, color);
                c.fill(x + 3, y + 3, x + 5, y + 5, color);
                c.fill(x + 3, y, x + 5, y + 1, color);
                c.fill(x + 3, y + 7, x + 5, y + 8, color);
                c.fill(x, y + 3, x + 1, y + 5, color);
                c.fill(x + 7, y + 3, x + 8, y + 5, color);
            }
            default -> {
            }
        }
    }

    /**
     * Diagonal background stripe: walks right one pixel at a time while
     * rising/falling {@code risePer8} px every 8 px, stamping a small rect.
     */
    public static void stripe(DrawContext c, int x0, int y0, int steps, int risePer8, int thickness, int color) {
        for (int i = 0; i < steps; i++) {
            int y = y0 + i * risePer8 / 8;
            c.fill(x0 + i, y, x0 + i + 4, y + thickness, color);
        }
    }
}
