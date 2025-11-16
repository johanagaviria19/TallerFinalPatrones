package hotel.ui.icons;

import javax.swing.Icon;
import java.awt.*;

public class SunIcon implements Icon {
    private final int size;
    private final Color color;

    public SunIcon(int size, Color color) {
        this.size = size;
        this.color = color;
    }

    public int getIconWidth() { return size; }
    public int getIconHeight() { return size; }

    public void paintIcon(Component c, Graphics g, int x, int y) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(color);
        int r = size / 4;
        int cx = x + size / 2;
        int cy = y + size / 2;
        g2.fillOval(cx - r, cy - r, r * 2, r * 2);
        for (int i = 0; i < 8; i++) {
            double a = i * Math.PI / 4.0;
            int x1 = (int) (cx + Math.cos(a) * (r + 2));
            int y1 = (int) (cy + Math.sin(a) * (r + 2));
            int x2 = (int) (cx + Math.cos(a) * (r + 8));
            int y2 = (int) (cy + Math.sin(a) * (r + 8));
            g2.drawLine(x1, y1, x2, y2);
        }
        g2.dispose();
    }
}