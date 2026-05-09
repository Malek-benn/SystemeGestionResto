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
    // COMMANDES
    // =========================
    public JTable table;
    public DefaultTableModel model;

    public JButton btnRefresh = new JButton("Actualiser");
    public JButton btnServir = new JButton("Marquer Servie");
    public JButton btnFacture = new JButton("Voir Facture");

    // COLORS (Tunisian theme)
    Color bg = new Color(245, 236, 220);
    Color primary = new Color(153, 51, 0);   // terracotta
    Color gold = new Color(204, 153, 0);

    public ServeuseGUI() {

        // =========================
        // FRAME
        // =========================
        setTitle("Dar El Medina - Serveuse");
        setSize(1050, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        getContentPane().setBackground(bg);

        // =========================
        // HEADER
        // =========================
        JPanel header = new JPanel();
        header.setBackground(primary);
        header.setBorder(new EmptyBorder(12, 12, 12, 12));

        JLabel title = new JLabel("SERVEUSE - GESTION DES COMMANDES");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Serif", Font.BOLD, 26));

        header.add(title);
        add(header, BorderLayout.NORTH);

        // =========================
        // MENU PANEL
        // =========================
        JPanel menuPanel = new JPanel(new BorderLayout(10, 10));
        menuPanel.setBackground(bg);

        JLabel lblMenu = new JLabel("🍽 Menu Disponible", SwingConstants.CENTER);
        lblMenu.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblMenu.setForeground(primary);

        menuPanel.add(lblMenu, BorderLayout.NORTH);

        modelMenu = new DefaultTableModel(
                new String[]{"ID", "Nom", "Prix"},
                0
        );

        tableMenu = new JTable(modelMenu);

        // hide ID for cleaner UX
        hideColumn(tableMenu, 0);

        styleTable(tableMenu);

        menuPanel.add(new JScrollPane(tableMenu), BorderLayout.CENTER);

        // ORDER PANEL (bottom of menu)
        JPanel orderPanel = new JPanel(new FlowLayout());
        orderPanel.setBackground(bg);

        JLabel lblQty = new JLabel("Quantité :");
        lblQty.setFont(new Font("SansSerif", Font.BOLD, 14));

        txtQuantite.setPreferredSize(new Dimension(60, 30));

        styleButton(btnCommander, primary);

        orderPanel.add(lblQty);
        orderPanel.add(txtQuantite);
        orderPanel.add(btnCommander);

        menuPanel.add(orderPanel, BorderLayout.SOUTH);

        // =========================
        // COMMANDES PANEL
        // =========================
        JPanel cmdPanel = new JPanel(new BorderLayout(10, 10));
        cmdPanel.setBackground(bg);

        JLabel lblCmd = new JLabel("🔥 Commandes en cours", SwingConstants.CENTER);
        lblCmd.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblCmd.setForeground(primary);

        cmdPanel.add(lblCmd, BorderLayout.NORTH);

        model = new DefaultTableModel(
                new String[]{"ID", "Table", "Date", "Statut"},
                0
        );

        table = new JTable(model);

        // optional: hide ID also for waitress
        hideColumn(table, 0);

        styleTable(table);

        cmdPanel.add(new JScrollPane(table), BorderLayout.CENTER);

        // BUTTONS COMMANDES
        JPanel btnPanel = new JPanel(new FlowLayout());
        btnPanel.setBackground(bg);

        styleButton(btnRefresh, Color.DARK_GRAY);
        styleButton(btnServir, new Color(0, 120, 70)); // green = served
        styleButton(btnFacture, gold);

        btnPanel.add(btnRefresh);
        btnPanel.add(btnServir);
        btnPanel.add(btnFacture);

        cmdPanel.add(btnPanel, BorderLayout.SOUTH);

        // =========================
        // SPLIT
        // =========================
        JSplitPane split = new JSplitPane(
                JSplitPane.VERTICAL_SPLIT,
                menuPanel,
                cmdPanel
        );

        split.setDividerLocation(300);
        split.setBorder(null);

        add(split, BorderLayout.CENTER);

        setVisible(true);
    }

    // =========================
    // STYLE HELPERS
    // =========================

    private void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(8, 15, 8, 15));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void styleTable(JTable table) {
        table.setRowHeight(32);
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));
        table.setSelectionBackground(primary);
        table.setSelectionForeground(Color.WHITE);
        table.setGridColor(gold);

        JTableHeader header = table.getTableHeader();
        header.setBackground(primary);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("SansSerif", Font.BOLD, 14));
    }

    private void hideColumn(JTable table, int col) {
        table.getColumnModel().getColumn(col).setMinWidth(0);
        table.getColumnModel().getColumn(col).setMaxWidth(0);
        table.getColumnModel().getColumn(col).setWidth(0);
    }
}