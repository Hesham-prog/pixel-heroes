package com.game.mario;

import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public final class GameFonts {
    private static final String FONT_FAMILY = "Bahnschrift";
    private static volatile boolean initialized = false;

    private GameFonts() {}

    public static void initialize() {
        if (initialized) return;
        synchronized (GameFonts.class) {
            if (initialized) return;
            initialized = true;
        }
    }

    public static Font regular(double size) {
        return of(size, FontWeight.NORMAL);
    }

    public static Font medium(double size) {
        return of(size, FontWeight.MEDIUM);
    }

    public static Font semiBold(double size) {
        return of(size, FontWeight.SEMI_BOLD);
    }

    public static Font bold(double size) {
        return of(size, FontWeight.BOLD);
    }

    public static Font extraBold(double size) {
        return of(size, FontWeight.EXTRA_BOLD);
    }

    public static Font of(double size) {
        return of(size, FontWeight.NORMAL);
    }

    public static Font of(double size, FontWeight weight) {
        initialize();
        FontWeight safeWeight = weight == null ? FontWeight.NORMAL : weight;
        return Font.font(FONT_FAMILY, safeWeight, size);
    }

    public static String getFamily() {
        initialize();
        return FONT_FAMILY;
    }
}
