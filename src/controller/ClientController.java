package controller;

import gui.ClientGUI;
import dao.*;
import model.*;

import javax.swing.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

public class ClientController {

    private ClientGUI        view;
    private PlatDAO          platDAO;
    private CommandeDAO      commandeDAO;
    private LigneCommandeDAO ligneDAO;

    // platId → LigneCommande  (cumule si même plat ajouté 2x)
    private final Map<Integer, LigneCommande> panier = new LinkedHashMap<>();

    public ClientController(
            ClientGUI view,
            PlatDAO pDAO,
            CommandeDAO cDAO,
            LigneCommandeDAO lDAO
    ) {
        this.view        = view;
        this.platDAO     = pDAO;
        this.commandeDAO = cDAO;
        this.ligneDAO    = lDAO;

        loadTable();

        view.btnRefresh.addActionListener(e -> loadTable());
        view.btnCommander.addActionListener(e -> ajouterAuPanier());
        view.btnRetirer.addActionListener(e -> retirerDuPanier());
        view.btnVider.addActionListener(e -> viderPanier());
        view.btnValider.addActionListener(e -> validerCommande(1));
    }

    // ── MENU ────────────────────────────────────────────
    private void loadTable() {
        view.model.setRowCount(0);
        for (Plat p : platDAO.getAll()) {
            view.model.addRow(new Object[]{
                p.getId(), p.getNom(), p.getDescription(), p.getPrix()
            });
        }
    }

    // ── PANIER : AJOUTER ────────────────────────────────
    private void ajouterAuPanier() {
        int row = view.table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Sélectionnez un plat !");
            return;
        }

        String qteText = view.txtQuantite.getText().trim();
        if (qteText.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Entrez une quantité !");
            return;
        }

        int qte;
        try {
            qte = Integer.parseInt(qteText);
            if (qte <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Quantité invalide !");
            return;
        }

        int    platId = (int)    view.model.getValueAt(row, 0);
        double prix   = Double.parseDouble(
                            view.model.getValueAt(row, 3).toString());

        if (panier.containsKey(platId)) {
            // cumule la quantité si le plat est déjà dans le panier
            panier.get(platId).setQte(panier.get(platId).getQte() + qte);
        } else {
            LigneCommande lc = new LigneCommande();
            lc.setPlatId(platId);
            lc.setQte(qte);
            lc.setPrixUnitaire(BigDecimal.valueOf(prix));
            panier.put(platId, lc);
        }

        view.txtQuantite.setText("");
        refreshPanier();
    }

    // ── PANIER : RETIRER ────────────────────────────────
    private void retirerDuPanier() {
        int row = view.tablePanier.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Sélectionnez un article du panier.");
            return;
        }
        int platId = (int) view.modelPanier.getValueAt(row, 0);
        panier.remove(platId);
        refreshPanier();
    }

    // ── PANIER : VIDER ──────────────────────────────────
    private void viderPanier() {
        panier.clear();
        refreshPanier();
    }

    // ── PANIER : RAFRAÎCHIR ─────────────────────────────
    private void refreshPanier() {
        view.modelPanier.setRowCount(0);
        BigDecimal total = BigDecimal.ZERO;

        for (Map.Entry<Integer, LigneCommande> entry : panier.entrySet()) {
            LigneCommande lc = entry.getValue();
            Plat plat        = platDAO.findById(entry.getKey());
            String nom       = (plat != null) ? plat.getNom() : "Plat #" + entry.getKey();
            BigDecimal sous  = lc.getPrixUnitaire()
                                 .multiply(BigDecimal.valueOf(lc.getQte()));
            total = total.add(sous);

            view.modelPanier.addRow(new Object[]{
                entry.getKey(),
                nom,
                lc.getQte(),
                String.format("%.3f DT", lc.getPrixUnitaire()),
                String.format("%.3f DT", sous)
            });
        }

        view.lblTotal.setText(String.format("Total : %.3f DT", total));
    }

    // ── VALIDER COMMANDE ────────────────────────────────
    public void validerCommande(int clientId) {
        if (panier.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Le panier est vide !");
            return;
        }

        Commande cmd = new Commande();
        cmd.setDateHeure(LocalDateTime.now());
        cmd.setStatut("en_attente");
        cmd.setClientId(clientId);
        cmd.setServeuseId(1);
        cmd.setTableNum(1);

        int commandeId = commandeDAO.add(cmd);

        if (commandeId <= 0) {
            JOptionPane.showMessageDialog(view, "Erreur insertion commande !");
            return;
        }

        for (LigneCommande lc : panier.values()) {
            lc.setCommandeId(commandeId);
            ligneDAO.add(lc);
        }

        viderPanier();
        JOptionPane.showMessageDialog(view, "Commande #" + commandeId + " envoyée !");
    }
}