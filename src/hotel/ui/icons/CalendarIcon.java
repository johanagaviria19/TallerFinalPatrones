package hotel.ui.icons;

import javax.swing.Icon;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class CalendarIcon implements Icon {
    private final int w;
    private final int h;
    private final Color color;

    public CalendarIcon(int size, Color color) {
        this.w = size;
        this.h = size;
        this.color = color;
    }

    public int getIconWidth() { return w; }
    public int getIconHeight() { return h; }

    public void paintIcon(Component c, Graphics g, int x, int y) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(color);
        float r = Math.min(w, h) * 0.2f;
        g2.draw(new RoundRectangle2D.Float(x, y + 2, w - 1, h - 4, r, r));
        g2.fillRect(x + 3, y + 6, w - 6, 3);
        g2.fillRect(x + 6, y + h / 2, w - 12, 2);
        g2.fillRect(x + 6, y + (int)(h * 0.7), w - 12, 2);
        g2.dispose();
    }
}