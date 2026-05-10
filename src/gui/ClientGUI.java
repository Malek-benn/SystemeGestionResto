package gui;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;

public class ClientGUI extends JFrame {

    // =========================
    // MENU TABLE
    // =========================
    public JTable table;
    public DefaultTableModel model;
    public JTextField txtQuantite = new JTextField();
    public JButton btnCommander = new JButton("Ajouter au panier");
    public JButton btnRefresh   = new JButton("Actualiser");

    // =========================
    // PANIER TABLE
    // =========================
    public JTable tablePanier;
    public DefaultTableModel modelPanier;
    public JButton btnRetirer = new JButton("✖ Retirer");
    public JButton btnVider   = new JButton("🗑 Vider");
    public JButton btnValider = new JButton("✔ Valider commande");
    public JLabel  lblTotal   = new JLabel("Total : 0.000 DT");

    // COLORS
    Color bg      = new Color(245, 236, 220);
    Color card    = new Color(255, 248, 240);
    Color primary = new Color(153, 51, 0);
    Color gold    = new Color(204, 153, 0);
    Color green   = new Color(0, 120, 70);

    public ClientGUI() {

        setTitle("Dar El Medina - Menu Client");
        setSize(1100, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(bg);

        // ── HEADER ──────────────────────────────────────
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(primary);
        headerPanel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JPanel textPanel = new JPanel();
        textPanel.setBackground(primary);
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("DAR EL MEDINA");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Serif", Font.BOLD, 28));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Menu Tunisien");
        subtitle.setForeground(new Color(255, 230, 180));
        subtitle.setFont(new Font("SansSerif", Font.ITALIC, 14));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        textPanel.add(title);
        textPanel.add(subtitle);
        headerPanel.add(textPanel);
        add(headerPanel, BorderLayout.NORTH);

        // ── MENU PANEL ──────────────────────────────────
        JPanel menuPanel = new JPanel(new BorderLayout(5, 5));
        menuPanel.setBackground(bg);
        menuPanel.setBorder(new TitledBorder(
            BorderFactory.createLineBorder(primary, 2),
            "🍽 Menu Disponible",
            TitledBorder.LEFT, TitledBorder.TOP,
            new Font("SansSerif", Font.BOLD, 14), primary
        ));

        model = new DefaultTableModel(
            new String[]{"ID", "Nom", "Description", "Prix"}, 0
        ) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        table = new JTable(model);
        hideCol(table, 0);
        hideCol(table, 2);
        styleTable(table);

        menuPanel.add(new JScrollPane(table), BorderLayout.CENTER);

        // order bar
        JPanel orderBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        orderBar.setBackground(bg);

        JLabel lblQty = new JLabel("Quantité :");
        lblQty.setFont(new Font("SansSerif", Font.BOLD, 13));

        txtQuantite.setPreferredSize(new Dimension(80, 32));
        txtQuantite.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtQuantite.setBorder(new LineBorder(gold, 1, true));

        styleButton(btnRefresh,   gold,    primary);
        styleButton(btnCommander, primary, Color.WHITE);

        orderBar.add(lblQty);
        orderBar.add(txtQuantite);
        orderBar.add(btnRefresh);
        orderBar.add(btnCommander);

        menuPanel.add(orderBar, BorderLayout.SOUTH);

        // ── PANIER PANEL ────────────────────────────────
        JPanel panierPanel = new JPanel(new BorderLayout(5, 5));
        panierPanel.setBackground(bg);
        panierPanel.setBorder(new TitledBorder(
            BorderFactory.createLineBorder(gold, 2),
            "🛒 Mon Panier",
            TitledBorder.LEFT, TitledBorder.TOP,
            new Font("SansSerif", Font.BOLD, 14), gold.darker()
        ));

        modelPanier = new DefaultTableModel(
            new String[]{"platId", "Plat", "Qté", "Prix unit.", "Sous-total"}, 0
        ) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        tablePanier = new JTable(modelPanier);
        hideCol(tablePanier, 0);
        styleTable(tablePanier);

        panierPanel.add(new JScrollPane(tablePanier), BorderLayout.CENTER);

        // total + buttons
        JPanel panierSouth = new JPanel(new BorderLayout());
        panierSouth.setBackground(bg);

        lblTotal.setFont(new Font("SansSerif", Font.BOLD, 15));
        lblTotal.setForeground(primary);
        lblTotal.setBorder(new EmptyBorder(6, 10, 6, 10));

        JPanel panierBtns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 6));
        panierBtns.setBackground(bg);
        styleButton(btnRetirer, new Color(180, 60, 60), Color.WHITE);
        styleButton(btnVider,   Color.DARK_GRAY,        Color.WHITE);
        styleButton(btnValider, green,                  Color.WHITE);
        panierBtns.add(btnRetirer);
        panierBtns.add(btnVider);
        panierBtns.add(btnValider);

        panierSouth.add(lblTotal,   BorderLayout.WEST);
        panierSouth.add(panierBtns, BorderLayout.EAST);
        panierPanel.add(panierSouth, BorderLayout.SOUTH);

        // ── SPLIT HORIZONTAL ────────────────────────────
        JSplitPane split = new JSplitPane(
            JSplitPane.HORIZONTAL_SPLIT, menuPanel, panierPanel
        );
        split.setDividerLocation(560);
        split.setResizeWeight(0.55);
        split.setBorder(new EmptyBorder(8, 8, 8, 8));

        add(split, BorderLayout.CENTER);
        setVisible(true);
    }

    // ── HELPERS ─────────────────────────────────────────
    private void styleButton(JButton btn, Color bg, Color fg) {
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(9, 16, 9, 16));
    }

    private void styleTable(JTable t) {
        t.setRowHeight(32);
        t.setFont(new Font("SansSerif", Font.PLAIN, 13));
        t.setSelectionBackground(primary);
        t.setSelectionForeground(Color.WHITE);
        t.setGridColor(gold);
        JTableHeader h = t.getTableHeader();
        h.setBackground(primary);
        h.setForeground(Color.WHITE);
        h.setFont(new Font("SansSerif", Font.BOLD, 13));
    }

    private void hideCol(JTable t, int col) {
        t.getColumnModel().getColumn(col).setMinWidth(0);
        t.getColumnModel().getColumn(col).setMaxWidth(0);
        t.getColumnModel().getColumn(col).setWidth(0);
    }
}