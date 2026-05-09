package gui;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;

public class ClientGUI extends JFrame {

    public JTable table;
    public DefaultTableModel model;

    public JTextField txtQuantite = new JTextField();

    // BUTTONS
    public JButton btnCommander =
            new JButton("Ajouter au panier");

    public JButton btnValider =
            new JButton("Valider commande");

    public JButton btnRefresh =
            new JButton("Actualiser");

    public ClientGUI() {

        // =========================
        // COLORS (Tunisian Theme)
        // =========================

        Color backgroundColor = new Color(245, 236, 220); // beige
        Color cardColor = new Color(255, 248, 240);
        Color primaryColor = new Color(153, 51, 0); // terracotta
        Color accentColor = new Color(204, 153, 0); // gold

        // =========================
        // FRAME
        // =========================

        setTitle("Dar El Medina - Menu Client");
        setSize(900, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));

        getContentPane().setBackground(backgroundColor);

        // =========================
        // HEADER
        // =========================

        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(primaryColor);
        headerPanel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel title = new JLabel("DAR EL MEDINA");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Serif", Font.BOLD, 28));

        JLabel subtitle = new JLabel("Menu Tunisien");
        subtitle.setForeground(new Color(255, 230, 180));
        subtitle.setFont(new Font("SansSerif", Font.ITALIC, 14));

        JPanel textPanel = new JPanel();
        textPanel.setBackground(primaryColor);
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));

        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        textPanel.add(title);
        textPanel.add(subtitle);

        headerPanel.add(textPanel);

        add(headerPanel, BorderLayout.NORTH);

        // =========================
        // TABLE
        // =========================

        model = new DefaultTableModel(
                new String[]{
                        "ID",
                        "Nom",
                        "Description",
                        "Prix"
                },
                0
        );

        table = new JTable(model);

        // Hide ID column
        table.getColumnModel().getColumn(0).setMinWidth(0);
        table.getColumnModel().getColumn(0).setMaxWidth(0);
        table.getColumnModel().getColumn(0).setWidth(0);

        // Hide Description column
        table.getColumnModel().getColumn(2).setMinWidth(0);
        table.getColumnModel().getColumn(2).setMaxWidth(0);
        table.getColumnModel().getColumn(2).setWidth(0);

        // Table style
        table.setRowHeight(35);
        table.setFont(new Font("SansSerif", Font.PLAIN, 15));
        table.setSelectionBackground(primaryColor);
        table.setSelectionForeground(Color.WHITE);
        table.setGridColor(accentColor);

        JTableHeader header = table.getTableHeader();
        header.setBackground(primaryColor);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("SansSerif", Font.BOLD, 15));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(new CompoundBorder(
                new EmptyBorder(10, 20, 10, 20),
                new LineBorder(accentColor, 2, true)
        ));

        add(scrollPane, BorderLayout.CENTER);

        // =========================
        // BOTTOM PANEL
        // =========================

        JPanel panelBas = new JPanel(new GridBagLayout());
        panelBas.setBackground(backgroundColor);
        panelBas.setBorder(new EmptyBorder(10, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblQuantite = new JLabel("Quantité :");
        lblQuantite.setFont(new Font("SansSerif", Font.BOLD, 14));

        txtQuantite.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txtQuantite.setPreferredSize(new Dimension(120, 35));
        txtQuantite.setBorder(new LineBorder(accentColor, 1, true));

        styleButton(btnRefresh, accentColor, primaryColor);
        styleButton(btnCommander, primaryColor, Color.WHITE);
        styleButton(btnValider, new Color(0, 120, 70), Color.WHITE);

        gbc.gridx = 0;
        gbc.gridy = 0;
        panelBas.add(lblQuantite, gbc);

        gbc.gridx = 1;
        panelBas.add(txtQuantite, gbc);

        gbc.gridx = 2;
        panelBas.add(btnRefresh, gbc);

        gbc.gridx = 3;
        panelBas.add(btnCommander, gbc);

        gbc.gridx = 4;
        panelBas.add(btnValider, gbc);

        add(panelBas, BorderLayout.SOUTH);

        setVisible(true);
    }

    // =========================
    // BUTTON STYLE METHOD
    // =========================

    private void styleButton(
            JButton button,
            Color bgColor,
            Color textColor
    ) {

        button.setBackground(bgColor);
        button.setForeground(textColor);

        button.setFocusPainted(false);

        button.setFont(
                new Font("SansSerif", Font.BOLD, 14)
        );

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        button.setBorder(
                new EmptyBorder(10, 18, 10, 18)
        );
    }
}