package hotel.ui.theme;

import java.awt.Color;

public class ThemeManager {
    private static boolean dark = true;
    private static ThemePalette current = darkPalette();

    public static ThemePalette get() {
        return current;
    }

    public static boolean isDark() {
        return dark;
    }

    public static void setDark() {
        dark = true;
        current = darkPalette();
    }

    public static void setLight() {
        dark = false;
        current = lightPalette();
    }

    private static ThemePalette darkPalette() {
        return new ThemePalette(
                new Color(15, 23, 42),
                new Color(25, 35, 55),
                new Color(28, 41, 66),
                new Color(238, 242, 255),
                new Color(186, 197, 223),
                new Color(99, 102, 241),
                new Color(34, 211, 238),
                new Color(38, 53, 82),
                new Color(67, 80, 120)
        );
    }

    private static ThemePalette lightPalette() {
        return new ThemePalette(
                new Color(245, 247, 255),
                new Color(225, 232, 255),
                new Color(255, 255, 255),
                new Color(27, 31, 45),
                new Color(99, 110, 140),
                new Color(99, 102, 241),
                new Color(34, 211, 238),
                new Color(255, 255, 255),
                new Color(200, 214, 255)
        );
    }
}