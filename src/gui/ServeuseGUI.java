package gui;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;

public class ServeuseGUI extends JFrame {

    // =========================
    // MENU
    // =========================
    public JTable tableMenu;
    public DefaultTableModel modelMenu;
    public JButton btnCommander = new JButton("Ajouter au panier");
    public JTextField txtQuantite = new JTextField("1", 4);

    // =========================
    // PANIER
    // =========================
    public JTable tablePanier;
    public DefaultTableModel modelPanier;
    public JButton btnSupprimerPanier = new JButton("Retirer");
    public JButton btnValiderPanier   = new JButton("✔ Valider commande");
    public JButton btnViderPanier     = new JButton("🗑 Vider");

    // =========================
    // COMMANDES
    // =========================
    public JTable table;
    public DefaultTableModel model;
    public JButton btnRefresh = new JButton("Actualiser");
    public JButton btnServir  = new JButton("Marquer Servie");
    public JButton btnFacture = new JButton("Voir Facture");

    // COLORS
    Color bg      = new Color(245, 236, 220);
    Color primary = new Color(153, 51, 0);
    Color gold    = new Color(204, 153, 0);
    Color green   = new Color(0, 120, 70);

    public ServeuseGUI() {

        setTitle("Dar El Medina - Serveuse");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(bg);

        // ── HEADER ──────────────────────────────────────
        JPanel header = new JPanel();
        header.setBackground(primary);
        header.setBorder(new EmptyBorder(12, 12, 12, 12));
        JLabel title = new JLabel("SERVEUSE - GESTION DES COMMANDES");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Serif", Font.BOLD, 26));
        header.add(title);
        add(header, BorderLayout.NORTH);

        // ── MENU PANEL ──────────────────────────────────
        JPanel menuPanel = new JPanel(new BorderLayout(5, 5));
        menuPanel.setBackground(bg);
        menuPanel.setBorder(new TitledBorder(
            BorderFactory.createLineBorder(primary, 2),
            "🍽 Menu Disponible",
            TitledBorder.LEFT, TitledBorder.TOP,
            new Font("SansSerif", Font.BOLD, 14), primary
        ));

        modelMenu = new DefaultTableModel(new String[]{"ID", "Nom", "Prix"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tableMenu = new JTable(modelMenu);
        hideColumn(tableMenu, 0);
        styleTable(tableMenu);
        menuPanel.add(new JScrollPane(tableMenu), BorderLayout.CENTER);

        JPanel orderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        orderPanel.setBackground(bg);
        JLabel lblQty = new JLabel("Quantité :");
        lblQty.setFont(new Font("SansSerif", Font.BOLD, 13));
        txtQuantite.setPreferredSize(new Dimension(60, 30));
        styleButton(btnCommander, primary);
        orderPanel.add(lblQty);
        orderPanel.add(txtQuantite);
        orderPanel.add(btnCommander);
        menuPanel.add(orderPanel, BorderLayout.SOUTH);

        // ── PANIER PANEL ────────────────────────────────
        JPanel panierPanel = new JPanel(new BorderLayout(5, 5));
        panierPanel.setBackground(bg);
        panierPanel.setBorder(new TitledBorder(
            BorderFactory.createLineBorder(gold, 2),
            "🛒 Panier",
            TitledBorder.LEFT, TitledBorder.TOP,
            new Font("SansSerif", Font.BOLD, 14), gold.darker()
        ));

        modelPanier = new DefaultTableModel(
            new String[]{"platId", "Plat", "Qté", "Prix unit.", "Sous-total"}, 0
        ) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tablePanier = new JTable(modelPanier);
        hideColumn(tablePanier, 0);   // cache platId
        styleTable(tablePanier);
        panierPanel.add(new JScrollPane(tablePanier), BorderLayout.CENTER);

        JPanel panierBtns = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panierBtns.setBackground(bg);
        styleButton(btnSupprimerPanier, new Color(180, 60, 60));
        styleButton(btnViderPanier,     Color.DARK_GRAY);
        styleButton(btnValiderPanier,   green);
        panierBtns.add(btnSupprimerPanier);
        panierBtns.add(btnViderPanier);
        panierBtns.add(btnValiderPanier);
        panierPanel.add(panierBtns, BorderLayout.SOUTH);

        // ── COMMANDES PANEL ─────────────────────────────
        JPanel cmdPanel = new JPanel(new BorderLayout(5, 5));
        cmdPanel.setBackground(bg);
        cmdPanel.setBorder(new TitledBorder(
            BorderFactory.createLineBorder(primary, 2),
            "🔥 Commandes en cours",
            TitledBorder.LEFT, TitledBorder.TOP,
            new Font("SansSerif", Font.BOLD, 14), primary
        ));

        model = new DefaultTableModel(
            new String[]{"ID", "Table", "Date", "Statut"}, 0
        ) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(model);
        hideColumn(table, 0);
        styleTable(table);
        cmdPanel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new FlowLayout());
        btnPanel.setBackground(bg);
        styleButton(btnRefresh, Color.DARK_GRAY);
        styleButton(btnServir,  green);
        styleButton(btnFacture, gold);
        btnPanel.add(btnRefresh);
        btnPanel.add(btnServir);
        btnPanel.add(btnFacture);
        cmdPanel.add(btnPanel, BorderLayout.SOUTH);

        // ── LAYOUT CENTRE ───────────────────────────────
        // LEFT  : menu
        // CENTRE: panier
        // RIGHT : commandes
        JPanel centre = new JPanel(new GridLayout(1, 3, 10, 0));
        centre.setBackground(bg);
        centre.setBorder(new EmptyBorder(8, 8, 8, 8));
        centre.add(menuPanel);
        centre.add(panierPanel);
        centre.add(cmdPanel);

        add(centre, BorderLayout.CENTER);
        setVisible(true);
    }

    // ── HELPERS ─────────────────────────────────────────
    private void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(8, 15, 8, 15));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void styleTable(JTable table) {
        table.setRowHeight(30);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.setSelectionBackground(primary);
        table.setSelectionForeground(Color.WHITE);
        table.setGridColor(gold);
        JTableHeader h = table.getTableHeader();
        h.setBackground(primary);
        h.setForeground(Color.WHITE);
        h.setFont(new Font("SansSerif", Font.BOLD, 13));
    }

    private void hideColumn(JTable table, int col) {
        table.getColumnModel().getColumn(col).setMinWidth(0);
        table.getColumnModel().getColumn(col).setMaxWidth(0);
        table.getColumnModel().getColumn(col).setWidth(0);
    }
}