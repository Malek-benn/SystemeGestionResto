package controller;

import gui.ServeuseGUI;
import dao.*;
import model.*;

import java.math.BigDecimal;
import java.util.List;
import javax.swing.JOptionPane;

public class ServeuseController {

    private ServeuseGUI view;
    private CommandeDAO commandeDAO;
    private LigneCommandeDAO ligneDAO;
    private PlatDAO platDAO;

    private Commande currentCommande;

    public ServeuseController(
            ServeuseGUI view,
            CommandeDAO cDAO,
            LigneCommandeDAO lDAO,
            PlatDAO pDAO
    ) {

        this.view = view;
        this.commandeDAO = cDAO;
        this.ligneDAO = lDAO;
        this.platDAO = pDAO;

        loadMenu();
        loadCommandes();

        view.btnRefresh.addActionListener(e -> loadCommandes());

        view.btnCommander.addActionListener(e -> commander());

        view.btnServir.addActionListener(e -> marquerServie());

        view.btnFacture.addActionListener(e -> afficherFacture());
    }

    // =========================
    // LOAD MENU
    // =========================
    private void loadMenu() {

        view.modelMenu.setRowCount(0);

        List<Plat> plats = platDAO.getAll();

        for (Plat p : plats) {
            view.modelMenu.addRow(new Object[]{
                    p.getId(),
                    p.getNom(),
                    p.getPrix()
            });
        }
    }

    // =========================
    // LOAD COMMANDES
    // =========================
    private void loadCommandes() {

        view.model.setRowCount(0);

        List<Commande> list = commandeDAO.getAll();

        for (Commande c : list) {
            view.model.addRow(new Object[]{
                    c.getId(),
                    c.getTableNum(),
                    c.getDateHeure(),
                    c.getStatut()
            });
        }
    }

    // =========================
    // CREATE COMMAND
    // =========================
    private void commander() {

        try {

            int row = view.tableMenu.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(view, "Sélectionne un plat");
                return;
            }

            int platId = (int) view.modelMenu.getValueAt(row, 0);
            int qte = Integer.parseInt(view.txtQuantite.getText());

            // 1. create commande
            Commande c = new Commande();
            c.setStatut("en_attente");
            c.setTableNum(1); // default table
            c.setServeuseId(1);
            c.setClientId(1);

            commandeDAO.add(c);

            // 2. create ligne
            LigneCommande lc = new LigneCommande();
            lc.setCommandeId(c.getId());
            lc.setPlatId(platId);
            lc.setQte(qte);
            lc.setPrixUnitaire(new BigDecimal(10));

            ligneDAO.add(lc);

            JOptionPane.showMessageDialog(view, "Commande envoyée!");

            loadCommandes();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void marquerServie() {

        try {

            int row = view.table.getSelectedRow();

            int id = (int) view.model.getValueAt(row, 0);

            Commande c = commandeDAO.findById(id);

            c.setStatut("servie");

            commandeDAO.update(c);

            loadCommandes();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void afficherFacture() {
        JOptionPane.showMessageDialog(view, "Facture en cours...");
    }
}