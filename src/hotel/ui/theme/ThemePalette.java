package hotel.ui.theme;

import java.awt.Color;

public class ThemePalette {
    public final Color BG_START;
    public final Color BG_END;
    public final Color CARD_BG;
    public final Color TEXT;
    public final Color MUTED_TEXT;
    public final Color ACCENT_START;
    public final Color ACCENT_END;
    public final Color FIELD_BG;
    public final Color SELECTION_BG;

    public ThemePalette(Color bgStart, Color bgEnd, Color cardBg, Color text, Color mutedText, Color accentStart, Color accentEnd, Color fieldBg, Color selectionBg) {
        this.BG_START = bgStart;
        this.BG_END = bgEnd;
        this.CARD_BG = cardBg;
        this.TEXT = text;
        this.MUTED_TEXT = mutedText;
        this.ACCENT_START = accentStart;
        this.ACCENT_END = accentEnd;
        this.FIELD_BG = fieldBg;
        this.SELECTION_BG = selectionBg;
    }
}