package controller;

import gui.ClientGUI;

import dao.PlatDAO;
import dao.CommandeDAO;
import dao.LigneCommandeDAO;

import model.Plat;
import model.Commande;
import model.LigneCommande;

import javax.swing.*;

import java.util.ArrayList;
import java.util.List;

import java.math.BigDecimal;

import java.time.LocalDateTime;

public class ClientController {

    private ClientGUI view;

    private PlatDAO platDAO;
    private CommandeDAO commandeDAO;
    private LigneCommandeDAO ligneDAO;

    private List<LigneCommande> panier =
            new ArrayList<>();

    public ClientController(
            ClientGUI view,
            PlatDAO pDAO,
            CommandeDAO cDAO,
            LigneCommandeDAO lDAO
    ) {

        this.view = view;

        this.platDAO = pDAO;
        this.commandeDAO = cDAO;
        this.ligneDAO = lDAO;

        loadTable();

        // =========================
        // ACTIONS
        // =========================

        view.btnRefresh.addActionListener(
            e -> loadTable()
        );

        // ADD TO CART

        view.btnCommander.addActionListener(
            e -> ajouterAuPanier()
        );

        // VALIDATE ORDER

        view.btnValider.addActionListener(
            e -> validerCommande(1)
        );
    }

    // =========================
    // LOAD TABLE
    // =========================

    private void loadTable() {

        view.model.setRowCount(0);

        List<Plat> plats = platDAO.getAll();

        for (Plat p : plats) {

            view.model.addRow(
                new Object[]{
                    p.getId(),
                    p.getNom(),
                    p.getDescription(),
                    p.getPrix()
                }
            );
        }
    }

    // =========================
    // AJOUT PANIER
    // =========================

    private void ajouterAuPanier() {

        try {

            int row =
                view.table.getSelectedRow();

            if (row == -1) {

                JOptionPane.showMessageDialog(
                    view,
                    "Sélectionnez un plat !"
                );

                return;
            }

            String qteText =
                view.txtQuantite.getText().trim();

            if (qteText.isEmpty()) {

                JOptionPane.showMessageDialog(
                    view,
                    "Entrez une quantité !"
                );

                return;
            }

            int quantite =
                Integer.parseInt(qteText);

            if (quantite <= 0) {

                JOptionPane.showMessageDialog(
                    view,
                    "Quantité invalide !"
                );

                return;
            }

            int platId =
                (int) view.model.getValueAt(row, 0);

            double prix =
                Double.parseDouble(
                    view.model.getValueAt(row, 3).toString()
                );

            LigneCommande lc =
                new LigneCommande();

            lc.setPlatId(platId);

            lc.setQte(quantite);

            lc.setPrixUnitaire(
                BigDecimal.valueOf(prix)
            );

            panier.add(lc);

            JOptionPane.showMessageDialog(
                view,
                "Plat ajouté au panier !"
            );

            view.txtQuantite.setText("");

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                view,
                "Quantité invalide !"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // VALIDER COMMANDE
    // =========================

    public void validerCommande(int clientId) {

        try {

            if (panier.isEmpty()) {

                JOptionPane.showMessageDialog(
                    view,
                    "Le panier est vide !"
                );

                return;
            }

            // CREATE ORDER

            Commande cmd =
                new Commande();

            cmd.setDateHeure(
                LocalDateTime.now()
            );

            cmd.setStatut(
                "en_attente"
            );

            cmd.setClientId(
                clientId
            );

            // IMPORTANT:
            // must exist in DB

            cmd.setServeuseId(1);

            cmd.setTableNum(1);

            // INSERT ORDER

            int commandeId =
                commandeDAO.add(cmd);

            // CHECK INSERT

            if (commandeId <= 0) {

                JOptionPane.showMessageDialog(
                    view,
                    "Erreur insertion commande !"
                );

                return;
            }

            // INSERT LIGNES

            for (LigneCommande lc : panier) {

                lc.setCommandeId(
                    commandeId
                );

                ligneDAO.add(lc);
            }

            // CLEAR PANIER

            panier.clear();

            JOptionPane.showMessageDialog(
                view,
                "Commande envoyée !"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                view,
                "Erreur lors de la commande !"
            );

            e.printStackTrace();
        }
    }
}