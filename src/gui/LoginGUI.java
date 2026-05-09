package gui;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class LoginGUI extends JFrame {

    public JTextField txtUsername = new JTextField(15);
    public JPasswordField txtPassword = new JPasswordField(15);
    public JButton btnLogin = new JButton("Se Connecter");

    public LoginGUI() {

        // Frame settings
        setTitle("Dar El Medina - Login");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        // Tunisian-inspired colors
        Color backgroundColor = new Color(245, 236, 220); // beige
        Color cardColor = new Color(255, 248, 240);
        Color primaryColor = new Color(153, 51, 0); // terracotta
        Color accentColor = new Color(204, 153, 0); // gold

        // Main background
        JPanel backgroundPanel = new JPanel(new GridBagLayout());
        backgroundPanel.setBackground(backgroundColor);

        // Login card
        JPanel cardPanel = new JPanel();
        cardPanel.setPreferredSize(new Dimension(350, 230));
        cardPanel.setBackground(cardColor);
        cardPanel.setLayout(new GridBagLayout());
        cardPanel.setBorder(new CompoundBorder(
                new LineBorder(accentColor, 2, true),
                new EmptyBorder(20, 20, 20, 20)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Restaurant title
        JLabel title = new JLabel("DAR EL MEDINA");
        title.setFont(new Font("Serif", Font.BOLD, 26));
        title.setForeground(primaryColor);

        JLabel subtitle = new JLabel("Restaurant Tunisien");
        subtitle.setFont(new Font("SansSerif", Font.ITALIC, 14));
        subtitle.setForeground(Color.DARK_GRAY);

        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(cardColor);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        titlePanel.add(title);
        titlePanel.add(subtitle);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        cardPanel.add(titlePanel, gbc);

        // Username
        gbc.gridwidth = 1;
        gbc.gridy++;

        JLabel lblUser = new JLabel("Nom d'utilisateur");
        lblUser.setFont(new Font("SansSerif", Font.BOLD, 13));
        cardPanel.add(lblUser, gbc);

        gbc.gridx = 1;

        txtUsername.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txtUsername.setBorder(new LineBorder(accentColor, 1, true));
        cardPanel.add(txtUsername, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy++;

        JLabel lblPass = new JLabel("Mot de passe");
        lblPass.setFont(new Font("SansSerif", Font.BOLD, 13));
        cardPanel.add(lblPass, gbc);

        gbc.gridx = 1;

        txtPassword.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txtPassword.setBorder(new LineBorder(accentColor, 1, true));
        cardPanel.add(txtPassword, gbc);

        // Login button
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;

        btnLogin.setBackground(primaryColor);
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.setFont(new Font("SansSerif", Font.BOLD, 15));
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogin.setBorder(new EmptyBorder(10, 20, 10, 20));

        cardPanel.add(btnLogin, gbc);

        backgroundPanel.add(cardPanel);

        add(backgroundPanel);
        setVisible(true);
    }
}