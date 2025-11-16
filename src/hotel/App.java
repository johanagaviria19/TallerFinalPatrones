package hotel;

import hotel.ui.MainFrame;
import hotel.ui.theme.ThemeManager;

public class App {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            try {
                javax.swing.UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
                java.awt.Font base = new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 15);
                javax.swing.UIDefaults d = javax.swing.UIManager.getDefaults();
                d.put("defaultFont", base);
                d.put("Label.font", base);
                d.put("TextField.font", base);
                d.put("ComboBox.font", base);
                d.put("Button.font", base);
            } catch (Exception ignored) {}
            ThemeManager.setDark();
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}