package hotel.ui;

import hotel.facade.ReservationFacade;
import hotel.model.Reservation;
import hotel.model.RoomType;
import hotel.singleton.SessionManager;
import hotel.ui.components.GradientPanel;
import hotel.ui.components.ModernButton;
import hotel.ui.components.RoundedPanel;
import hotel.ui.theme.ThemeManager;
import hotel.ui.theme.ThemePalette;
import hotel.ui.theme.Typography;
import hotel.ui.util.ColorUtils;
import hotel.factory.RoomFactory;
import hotel.model.Room;
import hotel.util.Money;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import hotel.ui.icons.SunIcon;
import hotel.ui.icons.MoonIcon;
import hotel.ui.components.DatePicker;

public class MainFrame extends JFrame {
    private final JTextField nombreField = new JTextField();
    private final JTextField idField = new JTextField();
    private final JComboBox<RoomType> tipoCombo = new JComboBox<>(RoomType.values());
    private final DatePicker inicioPicker = new DatePicker();
    private final DatePicker finPicker = new DatePicker();
    private final JCheckBox desayunoBox = new JCheckBox("Desayuno");
    private final JCheckBox spaBox = new JCheckBox("Spa");
    private final JCheckBox transporteBox = new JCheckBox("Transporte");
    private final ModernButton reservarBtn = new ModernButton("Reservar");
    private final ModernButton themeBtn = new ModernButton("Modo Claro");
    private final DefaultListModel<String> listaModel = new DefaultListModel<>();
    private final JList<String> lista = new JList<>(listaModel);
    private final JLabel totalLabel = new JLabel();
    private final ReservationFacade facade = new ReservationFacade();
    private final RoomFactory factory = new RoomFactory();
    private GradientPanel root;
    private RoundedPanel formCard;
    private RoundedPanel listCard;
    private JLabel headerLabel;
    private JLabel listaTitle;
    private JLabel tipoValue;
    private JLabel nochesValue;
    private JLabel costoValue;
    private JLabel serviciosValue;
    private JLabel totalValue;

    public MainFrame() {
        setTitle("Reservaciones de Hotel");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(960, 560);
        setLocationRelativeTo(null);
        ThemePalette p = ThemeManager.get();
        root = new GradientPanel(p.BG_START, p.BG_END);
        setContentPane(root);
        root.setLayout(new BorderLayout());

        headerLabel = new JLabel("Reservaciones de Hotel");
        headerLabel.setForeground(p.TEXT);
        headerLabel.setFont(Typography.title());
        headerLabel.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);
        topBar.add(headerLabel, BorderLayout.WEST);
        themeBtn.setPreferredSize(new Dimension(160, 36));
        themeBtn.setForeground(p.TEXT);
        topBar.add(themeBtn, BorderLayout.EAST);
        root.add(topBar, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(1, 2, 16, 0));
        center.setOpaque(false);
        center.setBorder(BorderFactory.createEmptyBorder(12, 16, 16, 16));
        root.add(center, BorderLayout.CENTER);

        formCard = new RoundedPanel();
        formCard.setBackgroundColor(p.CARD_BG);
        formCard.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        formCard.setLayout(new GridBagLayout());
        center.add(formCard);

        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(6, 6, 6, 6);
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.gridx = 0; gc.gridy = 0;
        JLabel nombreLabel = new JLabel("Nombre");
        nombreLabel.setForeground(p.MUTED_TEXT);
        formCard.add(nombreLabel, gc);
        gc.gridx = 1; gc.weightx = 1;
        nombreField.setBackground(p.FIELD_BG);
        nombreField.setForeground(p.TEXT);
        nombreField.setCaretColor(p.TEXT);
        formCard.add(nombreField, gc);

        gc.gridx = 0; gc.gridy++;
        JLabel docLabel = new JLabel("Documento");
        docLabel.setForeground(p.MUTED_TEXT);
        formCard.add(docLabel, gc);
        gc.gridx = 1; gc.weightx = 1;
        idField.setBackground(p.FIELD_BG);
        idField.setForeground(p.TEXT);
        idField.setCaretColor(p.TEXT);
        formCard.add(idField, gc);

        gc.gridx = 0; gc.gridy++;
        JLabel tipoLabel = new JLabel("Tipo de habitación");
        tipoLabel.setForeground(p.MUTED_TEXT);
        formCard.add(tipoLabel, gc);
        gc.gridx = 1; gc.weightx = 1;
        tipoCombo.setBackground(p.FIELD_BG);
        tipoCombo.setForeground(p.TEXT);
        formCard.add(tipoCombo, gc);

        gc.gridx = 0; gc.gridy++;
        JLabel inicioLabel = new JLabel("Inicio (AAAA-MM-DD)");
        inicioLabel.setForeground(p.MUTED_TEXT);
        formCard.add(inicioLabel, gc);
        gc.gridx = 1; gc.weightx = 1;
        formCard.add(inicioPicker, gc);

        gc.gridx = 0; gc.gridy++;
        JLabel finLabel = new JLabel("Fin (AAAA-MM-DD)");
        finLabel.setForeground(p.MUTED_TEXT);
        formCard.add(finLabel, gc);
        gc.gridx = 1; gc.weightx = 1;
        formCard.add(finPicker, gc);

        gc.gridx = 0; gc.gridy++;
        JLabel servLabel = new JLabel("Servicios");
        servLabel.setForeground(p.MUTED_TEXT);
        formCard.add(servLabel, gc);
        gc.gridx = 1;
        JPanel servicios = new JPanel(new FlowLayout(FlowLayout.LEFT));
        servicios.setOpaque(false);
        for (JCheckBox b : new JCheckBox[]{desayunoBox, spaBox, transporteBox}) {
            b.setForeground(p.TEXT);
        }
        servicios.add(desayunoBox);
        servicios.add(spaBox);
        servicios.add(transporteBox);
        formCard.add(servicios, gc);

        gc.gridx = 1; gc.gridy++;
        reservarBtn.setGradient(p.ACCENT_START, p.ACCENT_END);
        reservarBtn.setPreferredSize(new Dimension(160, 38));
        formCard.add(reservarBtn, gc);

        listCard = new RoundedPanel();
        listCard.setBackgroundColor(p.CARD_BG);
        listCard.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        listCard.setLayout(new BorderLayout(8, 8));
        center.add(listCard);

        listaTitle = new JLabel("Reservaciones");
        listaTitle.setForeground(p.TEXT);
        listaTitle.setFont(Typography.subtitle());
        listCard.add(listaTitle, BorderLayout.NORTH);

        JScrollPane sp = new JScrollPane(lista);
        sp.getViewport().setBackground(p.CARD_BG);
        sp.setBorder(BorderFactory.createEmptyBorder());
        lista.setBackground(p.CARD_BG);
        lista.setForeground(p.TEXT);
        lista.setSelectionBackground(p.SELECTION_BG);
        lista.setSelectionForeground(p.TEXT);
        listCard.add(sp, BorderLayout.CENTER);

        totalLabel.setForeground(p.TEXT);
        totalLabel.setFont(Typography.subtitle());
        listCard.add(totalLabel, BorderLayout.SOUTH);

        themeBtn.setIcon(ThemeManager.isDark() ? new SunIcon(18, p.TEXT) : new MoonIcon(18, p.TEXT));
        reservarBtn.addActionListener(e -> realizarReserva());
        themeBtn.addActionListener(e -> toggleTheme());
        inicioPicker.linkRangePeer(finPicker);
        nombreField.setFont(Typography.body());
        idField.setFont(Typography.body());
        tipoCombo.setFont(Typography.body());
        inicioPicker.getEditor().setFont(Typography.body());
        finPicker.getEditor().setFont(Typography.body());
        for (Component c : formCard.getComponents()) if (c instanceof JLabel) c.setFont(Typography.label());
        actualizarLista();
        construirResumen(listCard, p);
        conectarEventosResumen();
        actualizarResumen();
    }

    private void realizarReserva() {
        String nombre = nombreField.getText().trim();
        String id = idField.getText().trim();
        RoomType tipo = (RoomType) tipoCombo.getSelectedItem();
        LocalDate inicio = inicioPicker.getDate();
        LocalDate fin = finPicker.getDate();
        boolean desayuno = desayunoBox.isSelected();
        boolean spa = spaBox.isSelected();
        boolean transporte = transporteBox.isSelected();
        if (nombre.isEmpty() || id.isEmpty() || inicio == null || fin == null) {
            JOptionPane.showMessageDialog(this, "Datos inválidos", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        Reservation r = facade.crearReserva(nombre, id, tipo, inicio, fin, desayuno, spa, transporte);
        totalLabel.setText("Total: " + Money.format(r.getCostoTotal()));
        actualizarLista();
        limpiarCampos();
    }

    private void actualizarLista() {
        listaModel.clear();
        SessionManager.getInstance().getRepositorio().list().forEach(x -> listaModel.addElement(x.resumen()));
    }


    private void limpiarCampos() {
        nombreField.setText("");
        idField.setText("");
        inicioPicker.setDate(null);
        finPicker.setDate(null);
        desayunoBox.setSelected(false);
        spaBox.setSelected(false);
        transporteBox.setSelected(false);
    }

    private void toggleTheme() {
        ThemePalette from = ThemeManager.get();
        if (ThemeManager.isDark()) {
            ThemeManager.setLight();
            themeBtn.setText("Modo Oscuro");
        } else {
            ThemeManager.setDark();
            themeBtn.setText("Modo Claro");
        }
        ThemePalette to = ThemeManager.get();
        themeBtn.setIcon(ThemeManager.isDark() ? new SunIcon(18, to.TEXT) : new MoonIcon(18, to.TEXT));
        javax.swing.Timer timer = new javax.swing.Timer(15, null);
        final int steps = 24;
        final int[] i = {0};
        timer.addActionListener(ev -> {
            float t = Math.min(1f, (float) i[0] / steps);
            root.setGradient(ColorUtils.lerp(from.BG_START, to.BG_START, t), ColorUtils.lerp(from.BG_END, to.BG_END, t));
            i[0]++;
            if (t >= 1f) {
                ((javax.swing.Timer) ev.getSource()).stop();
            }
        });
        timer.start();
        aplicarPalette(to);
    }

    private void aplicarPalette(ThemePalette p) {
        reservarBtn.setGradient(p.ACCENT_START, p.ACCENT_END);
        formCard.setBackgroundColor(p.CARD_BG);
        listCard.setBackgroundColor(p.CARD_BG);
        headerLabel.setForeground(p.TEXT);
        listaTitle.setForeground(p.TEXT);
        themeBtn.setForeground(p.TEXT);
        for (JComponent c : new JComponent[]{nombreField, idField, inicioPicker, finPicker, tipoCombo}) {
            c.setBackground(p.FIELD_BG);
            c.setForeground(p.TEXT);
        }
        for (JCheckBox b : new JCheckBox[]{desayunoBox, spaBox, transporteBox}) {
            b.setForeground(p.TEXT);
        }
        lista.setBackground(p.CARD_BG);
        lista.setForeground(p.TEXT);
        lista.setSelectionBackground(p.SELECTION_BG);
        lista.setSelectionForeground(p.TEXT);
        totalLabel.setForeground(p.TEXT);
        if (tipoValue != null) {
            tipoValue.setForeground(p.TEXT);
            nochesValue.setForeground(p.TEXT);
            costoValue.setForeground(p.TEXT);
            serviciosValue.setForeground(p.TEXT);
            totalValue.setForeground(p.TEXT);
        }
        repaint();
    }

    private void construirResumen(RoundedPanel parent, ThemePalette p) {
        RoundedPanel resumenCard = new RoundedPanel();
        resumenCard.setBackgroundColor(p.CARD_BG);
        resumenCard.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        JPanel cont = new JPanel(new GridLayout(0, 2, 8, 6));
        cont.setOpaque(false);
        JLabel t1 = new JLabel("Tipo");
        JLabel t2 = new JLabel("Noches");
        JLabel t3 = new JLabel("Costo/noche");
        JLabel t4 = new JLabel("Servicios");
        JLabel t5 = new JLabel("Total estimado");
        for (JLabel l : new JLabel[]{t1, t2, t3, t4, t5}) l.setForeground(p.MUTED_TEXT);
        tipoValue = new JLabel();
        nochesValue = new JLabel();
        costoValue = new JLabel();
        serviciosValue = new JLabel();
        totalValue = new JLabel();
        tipoValue.setForeground(p.TEXT);
        nochesValue.setForeground(p.TEXT);
        costoValue.setForeground(p.TEXT);
        serviciosValue.setForeground(p.TEXT);
        totalValue.setForeground(p.TEXT);
        totalValue.setFont(new Font("Segoe UI", Font.BOLD, 16));
        cont.add(t1); cont.add(tipoValue);
        cont.add(t2); cont.add(nochesValue);
        cont.add(t3); cont.add(costoValue);
        cont.add(t4); cont.add(serviciosValue);
        cont.add(t5); cont.add(totalValue);
        resumenCard.setLayout(new BorderLayout());
        JLabel title = new JLabel("Resumen");
        title.setForeground(p.TEXT);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        resumenCard.add(title, BorderLayout.NORTH);
        resumenCard.add(cont, BorderLayout.CENTER);
        parent.add(resumenCard, BorderLayout.NORTH);
    }

    private void conectarEventosResumen() {
        tipoCombo.addActionListener(e -> actualizarResumen());
        desayunoBox.addItemListener(e -> actualizarResumen());
        spaBox.addItemListener(e -> actualizarResumen());
        transporteBox.addItemListener(e -> actualizarResumen());
        inicioPicker.addDateChangeListener(this::actualizarResumen);
        finPicker.addDateChangeListener(this::actualizarResumen);
    }

    private void actualizarResumen() {
        RoomType tipo = (RoomType) tipoCombo.getSelectedItem();
        java.time.LocalDate inicio = inicioPicker.getDate();
        java.time.LocalDate fin = finPicker.getDate();
        long noches = 0;
        if (inicio != null && fin != null) {
            noches = java.time.temporal.ChronoUnit.DAYS.between(inicio, fin);
            if (noches < 0) noches = 0;
        }
        Room base = tipo != null ? factory.create(tipo) : null;
        if (base != null) {
            if (desayunoBox.isSelected()) base = new hotel.decorator.BreakfastDecorator(base);
            if (spaBox.isSelected()) base = new hotel.decorator.SpaDecorator(base);
            if (transporteBox.isSelected()) base = new hotel.decorator.TransportDecorator(base);
        }
        tipoValue.setText(tipo != null ? tipo.name() : "");
        nochesValue.setText(String.valueOf(noches));
        double costoNoche = base != null ? base.getCostPerNight() : 0;
        costoValue.setText(Money.format(costoNoche));
        java.util.List<String> servs = new java.util.ArrayList<>();
        if (desayunoBox.isSelected()) servs.add("Desayuno");
        if (spaBox.isSelected()) servs.add("Spa");
        if (transporteBox.isSelected()) servs.add("Transporte");
        serviciosValue.setText(servs.isEmpty() ? "Ninguno" : String.join(", ", servs));
        double total = costoNoche * noches;
        totalValue.setText(Money.format(total));
    }
}