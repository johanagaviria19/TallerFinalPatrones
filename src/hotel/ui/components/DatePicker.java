package hotel.ui.components;

import hotel.ui.icons.CalendarIcon;
import hotel.ui.theme.ThemeManager;
import hotel.ui.theme.ThemePalette;
import hotel.ui.util.ColorUtils;
import java.util.Locale;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class DatePicker extends JPanel {
    private final JTextField field = new JTextField();
    private final JButton button = new JButton();
    private final JPopupMenu popup = new JPopupMenu();
    private YearMonth current = YearMonth.now();
    private final List<Runnable> listeners = new ArrayList<>();
    private final DateTimeFormatter fmt = DateTimeFormatter.ISO_LOCAL_DATE;
    private JLabel titleLabel;
    private JPanel gridPanel;
    private DatePicker peer;
    private LocalDate rangeStart;

    public DatePicker() {
        setOpaque(false);
        setLayout(new BorderLayout(6, 0));
        ThemePalette p = ThemeManager.get();
        field.setBackground(p.FIELD_BG);
        field.setForeground(p.TEXT);
        field.setCaretColor(p.TEXT);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setIcon(new CalendarIcon(18, p.TEXT));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(field, BorderLayout.CENTER);
        add(button, BorderLayout.EAST);
        popup.setBorder(BorderFactory.createLineBorder(p.MUTED_TEXT));
        buildCalendar(p);
        button.addActionListener(e -> popup.show(button, 0, button.getHeight()));
        field.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { notifyChange(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { notifyChange(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { notifyChange(); }
        });
    }

    public void linkRangePeer(DatePicker p) { this.peer = p; }

    public LocalDate getDate() {
        try {
            String s = field.getText().trim();
            if (s.isEmpty()) return null;
            return LocalDate.parse(s, fmt);
        } catch (Exception ex) {
            return null;
        }
    }

    public void setDate(LocalDate d) {
        field.setText(d != null ? d.format(fmt) : "");
    }

    public void addDateChangeListener(Runnable r) { listeners.add(r); }

    public JTextField getEditor() { return field; }

    private void notifyChange() { listeners.forEach(Runnable::run); }

    private void buildCalendar(ThemePalette p) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(p.CARD_BG);
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JButton prev = new JButton("◀");
        JButton next = new JButton("▶");
        for (JButton b : new JButton[]{prev, next}) {
            b.setFocusPainted(false);
            b.setContentAreaFilled(false);
            b.setBorderPainted(false);
            b.setForeground(p.TEXT);
        }
        titleLabel = new JLabel();
        titleLabel.setForeground(p.TEXT);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));
        header.add(prev, BorderLayout.WEST);
        header.add(titleLabel, BorderLayout.CENTER);
        header.add(next, BorderLayout.EAST);
        panel.add(header, BorderLayout.NORTH);

        gridPanel = new JPanel(new GridLayout(0, 7, 6, 6));
        gridPanel.setOpaque(false);
        panel.add(gridPanel, BorderLayout.CENTER);
        popup.add(panel);

        Runnable refresh = this::refreshGrid;
        prev.addActionListener(e -> { current = current.minus(1, ChronoUnit.MONTHS); refresh.run(); });
        next.addActionListener(e -> { current = current.plus(1, ChronoUnit.MONTHS); refresh.run(); });
        refresh.run();
    }

    private void refreshGrid() {
        ThemePalette p = ThemeManager.get();
        gridPanel.removeAll();
        String t = current.format(java.time.format.DateTimeFormatter.ofPattern("LLLL yyyy", Locale.forLanguageTag("es-CO")));
        titleLabel.setText(Character.toUpperCase(t.charAt(0)) + t.substring(1));
        String[] wd = {"Domingo", "Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado"};
        for (String s : wd) {
            JLabel l = new JLabel(s, SwingConstants.CENTER);
            l.setForeground(p.MUTED_TEXT);
            gridPanel.add(l);
        }
        LocalDate first = current.atDay(1);
        int startIdx = first.getDayOfWeek().getValue() % 7;
        int days = current.lengthOfMonth();
        for (int i = 0; i < startIdx; i++) gridPanel.add(new JLabel(""));
        for (int d = 1; d <= days; d++) {
            LocalDate date = current.atDay(d);
            JButton day = new JButton(String.valueOf(d));
            day.setFocusPainted(false);
            day.setContentAreaFilled(false);
            day.setBorderPainted(false);
            day.setForeground(p.TEXT);
            day.setOpaque(true);
            LocalDate start = getDate();
            LocalDate end = peer != null ? peer.getDate() : null;
            if (start != null && date.equals(start) || end != null && date.equals(end)) {
                day.setBackground(p.SELECTION_BG);
            } else if (start != null && end != null && (date.isAfter(start) && date.isBefore(end) || date.isEqual(start) || date.isEqual(end))) {
                day.setBackground(ColorUtils.lerp(p.SELECTION_BG, p.CARD_BG, 0.6f));
            } else {
                day.setBackground(new Color(0,0,0,0));
            }
            day.addActionListener(e -> onDaySelected(date));
            gridPanel.add(day);
        }
        gridPanel.revalidate();
        gridPanel.repaint();
    }

    private void onDaySelected(LocalDate date) {
        if (peer != null) {
            if (rangeStart == null) {
                rangeStart = date;
                titleLabel.setText("Selecciona fin");
                return;
            } else {
                LocalDate start = rangeStart;
                LocalDate end = date;
                if (end.isBefore(start)) {
                    LocalDate tmp = start;
                    start = end;
                    end = tmp;
                }
                setDate(start);
                peer.setDate(end);
                popup.setVisible(false);
                rangeStart = null;
                notifyChange();
                peer.notifyChange();
                return;
            }
        }
        setDate(date);
        popup.setVisible(false);
        notifyChange();
    }
}