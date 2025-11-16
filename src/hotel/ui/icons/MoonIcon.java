package hotel.ui.icons;

import javax.swing.Icon;
import java.awt.*;

public class MoonIcon implements Icon {
    private final int size;
    private final Color color;

    public MoonIcon(int size, Color color) {
        this.size = size;
        this.color = color;
    }

    public int getIconWidth() { return size; }
    public int getIconHeight() { return size; }

    public void paintIcon(Component c, Graphics g, int x, int y) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(color);
        int r = size / 2 - 2;
        int cx = x + size / 2;
        int cy = y + size / 2;
        g2.fillOval(cx - r, cy - r, r * 2, r * 2);
        g2.setComposite(AlphaComposite.Clear);
        g2.fillOval(cx - (int)(r*0.2), cy - r, r * 2, r * 2);
        g2.dispose();
    }
}