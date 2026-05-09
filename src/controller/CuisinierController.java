package controller;

import gui.CuisinierGUI;

import dao.PlatDAO;
import dao.CommandeDAO;

import model.Plat;
import model.Commande;

import java.awt.event.*;
import java.util.List;

import javax.swing.JOptionPane;

public class CuisinierController {

    private CuisinierGUI view;

    private PlatDAO platDAO;
    private CommandeDAO commandeDAO;

    public CuisinierController(
            CuisinierGUI view,
            PlatDAO platDAO,
            CommandeDAO commandeDAO
    ) {

        this.view = view;
        this.platDAO = platDAO;
        this.commandeDAO = commandeDAO;

        loadPlats();
        loadCommandes();

        // =========================
        // ACTIONS PLATS
        // =========================

        view.btnAjouter.addActionListener(e -> ajouter());

        view.btnModifier.addActionListener(e -> modifier());

        view.btnSupprimer.addActionListener(e -> supprimer());

        view.btnRefreshPlat.addActionListener(e -> loadPlats());

        // =========================
        // ACTIONS COMMANDES
        // =========================

        view.btnRefreshCommande.addActionListener(e -> loadCommandes());

        view.btnCommencer.addActionListener(e -> commencerPreparation());

        view.btnPrete.addActionListener(e -> marquerPrete());

        view.btnAnnuler.addActionListener(e -> annulerCommande());

        // =========================
        // CLICK TABLE PLATS
        // =========================

        view.tablePlat.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent e) {

                int row = view.tablePlat.getSelectedRow();

                if (row == -1) {
                    return;
                }

                view.txtNom.setText(
                    view.modelPlat.getValueAt(row, 1).toString()
                );

                view.txtPrix.setText(
                    view.modelPlat.getValueAt(row, 2).toString()
                );
            }
        });
    }

    // =========================
    // SAFE DOUBLE
    // =========================

    private double safeDouble(String text) {

        try {

            return Double.parseDouble(text.trim());

        } catch (Exception e) {

            return -1;
        }
    }

    // =========================
    // LOAD PLATS
    // =========================

    private void loadPlats() {

        view.modelPlat.setRowCount(0);

        List<Plat> plats = platDAO.getAll();

        for (Plat p : plats) {

            view.modelPlat.addRow(
                new Object[]{
                    p.getId(),
                    p.getNom(),
                    p.getPrix()
                }
            );
        }
    }

    // =========================
    // LOAD COMMANDES
    // =========================

    private void loadCommandes() {

        view.modelCommande.setRowCount(0);

        List<Commande> commandes = commandeDAO.getAll();

        for (Commande c : commandes) {

            view.modelCommande.addRow(
                new Object[]{
                    c.getId(),
                    c.getDateHeure(),
                    c.getStatut(),
                    c.getTableNum(),
                    c.getServeuseId(),
                    c.getClientId()
                }
            );
        }
    }

    // =========================
    // AJOUTER PLAT
    // =========================

    private void ajouter() {

        try {

            String nom =
                view.txtNom.getText().trim();

            String prixText =
                view.txtPrix.getText().trim();

            // VALIDATION

            if (nom.isEmpty() || prixText.isEmpty()) {

                JOptionPane.showMessageDialog(
                    view,
                    "Nom et prix sont obligatoires !"
                );

                return;
            }

            double prix = safeDouble(prixText);

            if (prix < 0) {

                JOptionPane.showMessageDialog(
                    view,
                    "Prix invalide !"
                );

                return;
            }

            // CREATION PLAT

            Plat p = new Plat();

            p.setNom(nom);

            p.setPrix(prix);

            // IMPORTANT :
            // Associer le plat au menu ID = 1

            p.setMenuId(1);

            // AJOUT DB

            platDAO.add(p);

            // REFRESH TABLE

            loadPlats();

            JOptionPane.showMessageDialog(
                view,
                "Plat ajouté !"
            );

            // CLEAR FIELDS

            view.txtNom.setText("");

            view.txtPrix.setText("");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                view,
                "Erreur lors de l'ajout du plat !"
            );

            e.printStackTrace();
        }
    }

    // =========================
    // MODIFIER PLAT
    // =========================

    private void modifier() {

        try {

            int row =
                view.tablePlat.getSelectedRow();

            if (row == -1) {

                JOptionPane.showMessageDialog(
                    view,
                    "Sélectionnez un plat !"
                );

                return;
            }

            int id =
                (int) view.modelPlat.getValueAt(row, 0);

            String nom =
                view.txtNom.getText().trim();

            String prixText =
                view.txtPrix.getText().trim();

            if (nom.isEmpty() || prixText.isEmpty()) {

                JOptionPane.showMessageDialog(
                    view,
                    "Nom et prix sont obligatoires !"
                );

                return;
            }

            double prix = safeDouble(prixText);

            if (prix < 0) {

                JOptionPane.showMessageDialog(
                    view,
                    "Prix invalide !"
                );

                return;
            }

            Plat p = new Plat();

            p.setId(id);

            p.setNom(nom);

            p.setPrix(prix);

            // IMPORTANT

            p.setMenuId(1);

            platDAO.update(p);

            loadPlats();

            JOptionPane.showMessageDialog(
                view,
                "Plat modifié !"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                view,
                "Erreur lors de la modification !"
            );

            e.printStackTrace();
        }
    }

    // =========================
    // SUPPRIMER PLAT
    // =========================

    private void supprimer() {

        try {

            int row =
                view.tablePlat.getSelectedRow();

            if (row == -1) {

                JOptionPane.showMessageDialog(
                    view,
                    "Sélectionnez un plat !"
                );

                return;
            }

            int id =
                (int) view.modelPlat.getValueAt(row, 0);

            Plat p = new Plat();

            p.setId(id);

            platDAO.delete(p);

            loadPlats();

            JOptionPane.showMessageDialog(
                view,
                "Plat supprimé !"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                view,
                "Erreur lors de la suppression !"
            );

            e.printStackTrace();
        }
    }

    // =========================
    // COMMANDES
    // =========================

    private void commencerPreparation() {

        try {

            int row =
                view.tableCommande.getSelectedRow();

            if (row == -1) {

                JOptionPane.showMessageDialog(
                    view,
                    "Sélectionnez une commande !"
                );

                return;
            }

            int id =
                (int) view.modelCommande.getValueAt(row, 0);

            commandeDAO.updateStatus(
                id,
                "en_preparation"
            );

            loadCommandes();

            JOptionPane.showMessageDialog(
                view,
                "Préparation commencée !"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    private void marquerPrete() {

        try {

            int row =
                view.tableCommande.getSelectedRow();

            if (row == -1) {

                JOptionPane.showMessageDialog(
                    view,
                    "Sélectionnez une commande !"
                );

                return;
            }

            int id =
                (int) view.modelCommande.getValueAt(row, 0);

            commandeDAO.updateStatus(
                id,
                "prete"
            );

            loadCommandes();

            JOptionPane.showMessageDialog(
                view,
                "Commande prête !"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    private void annulerCommande() {

        try {

            int row =
                view.tableCommande.getSelectedRow();

            if (row == -1) {

                JOptionPane.showMessageDialog(
                    view,
                    "Sélectionnez une commande !"
                );

                return;
            }

            int id =
                (int) view.modelCommande.getValueAt(row, 0);

            commandeDAO.updateStatus(
                id,
                "annulee"
            );

            loadCommandes();

            JOptionPane.showMessageDialog(
                view,
                "Commande annulée !"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}