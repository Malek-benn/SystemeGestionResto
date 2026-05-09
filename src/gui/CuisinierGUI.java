package gui;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;

public class CuisinierGUI extends JFrame {

    // =========================
    // PLATS
    // =========================
    public JTable tablePlat;
    public DefaultTableModel modelPlat;

    public JTextField txtNom = new JTextField();
    public JTextField txtDesc = new JTextField();
    public JTextField txtPrix = new JTextField();

    public JButton btnAjouter = new JButton("Ajouter");
    public JButton btnModifier = new JButton("Modifier");
    public JButton btnSupprimer = new JButton("Supprimer");
    public JButton btnRefreshPlat = new JButton("Actualiser");

    // =========================
    // COMMANDES
    // =========================
    public JTable tableCommande;
    public DefaultTableModel modelCommande;

    public JButton btnCommencer = new JButton("En préparation");
    public JButton btnPrete = new JButton("Prête à servir");
    public JButton btnAnnuler = new JButton("Annuler");
    public JButton btnRefreshCommande = new JButton("Actualiser");

    // COLORS (Tunisian Theme)
    Color bg = new Color(245, 236, 220);
    Color primary = new Color(153, 51, 0);     // terracotta
    Color gold = new Color(204, 153, 0);
    Color card = new Color(255, 248, 240);

    public CuisinierGUI() {

        setTitle("Dar El Medina - Cuisine Dashboard");
        setSize(1100, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        getContentPane().setBackground(bg);

        // =========================
        // HEADER
        // =========================
        JPanel header = new JPanel();
        header.setBackground(primary);
        header.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("CUISINE - GESTION DES COMMANDES");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Serif", Font.BOLD, 26));

        header.add(title);
        add(header, BorderLayout.NORTH);

        // =========================
        // PLATS PANEL
        // =========================
        JPanel panelPlat = new JPanel(new BorderLayout(10, 10));
        panelPlat.setBackground(bg);

        JLabel lblPlat = new JLabel("🍽️ Gestion des Plats", SwingConstants.CENTER);
        lblPlat.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblPlat.setForeground(primary);

        panelPlat.add(lblPlat, BorderLayout.NORTH);

        modelPlat = new DefaultTableModel(
                new String[]{"ID", "Nom", "Prix"},
                0
        );

        tablePlat = new JTable(modelPlat);

        // hide ID
        hideColumn(tablePlat, 0);

        styleTable(tablePlat);

        panelPlat.add(new JScrollPane(tablePlat), BorderLayout.CENTER);

        // FORM PLATS
        JPanel formPlat = new JPanel(new GridLayout(2, 2, 10, 10));
        formPlat.setBackground(bg);

        formPlat.add(new JLabel("Nom :"));
        formPlat.add(txtNom);

        formPlat.add(new JLabel("Prix :"));
        formPlat.add(txtPrix);

        panelPlat.add(formPlat, BorderLayout.SOUTH);

        // BUTTONS PLATS
        JPanel btnPlat = new JPanel(new FlowLayout());
        btnPlat.setBackground(bg);

        styleButton(btnAjouter, primary);
        styleButton(btnModifier, gold);
        styleButton(btnSupprimer, new Color(150, 0, 0));
        styleButton(btnRefreshPlat, Color.DARK_GRAY);

        btnPlat.add(btnAjouter);
        btnPlat.add(btnModifier);
        btnPlat.add(btnSupprimer);
        btnPlat.add(btnRefreshPlat);

        panelPlat.add(btnPlat, BorderLayout.NORTH);

        // =========================
        // COMMANDES PANEL
        // =========================
        JPanel panelCommande = new JPanel(new BorderLayout(10, 10));
        panelCommande.setBackground(bg);

        JLabel lblCommande = new JLabel("🔥 Commandes en cours", SwingConstants.CENTER);
        lblCommande.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblCommande.setForeground(primary);

        panelCommande.add(lblCommande, BorderLayout.NORTH);

        modelCommande = new DefaultTableModel(
                new String[]{
                        "ID",
                        "Date",
                        "Statut",
                        "Table",
                        "Serveuse",
                        "Client"
                },
                0
        );

        tableCommande = new JTable(modelCommande);

        // hide ID
        hideColumn(tableCommande, 0);

        styleTable(tableCommande);

        panelCommande.add(new JScrollPane(tableCommande), BorderLayout.CENTER);

        // BUTTONS COMMANDES
        JPanel btnCmd = new JPanel(new FlowLayout());
        btnCmd.setBackground(bg);

        styleButton(btnCommencer, new Color(0, 120, 70));
        styleButton(btnPrete, primary);
        styleButton(btnAnnuler, new Color(150, 0, 0));
        styleButton(btnRefreshCommande, Color.DARK_GRAY);

        btnCmd.add(btnCommencer);
        btnCmd.add(btnPrete);
        btnCmd.add(btnAnnuler);
        btnCmd.add(btnRefreshCommande);

        panelCommande.add(btnCmd, BorderLayout.SOUTH);

        // =========================
        // SPLIT
        // =========================
        JSplitPane split = new JSplitPane(
                JSplitPane.VERTICAL_SPLIT,
                panelPlat,
                panelCommande
        );

        split.setDividerLocation(350);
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
        table.setRowHeight(30);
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