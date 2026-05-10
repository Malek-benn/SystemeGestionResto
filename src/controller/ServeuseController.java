package controller;

import gui.ServeuseGUI;
import dao.*;
import model.*;

import java.math.BigDecimal;
import java.util.*;
import javax.swing.JOptionPane;

public class ServeuseController {

    private ServeuseGUI view;
    private CommandeDAO     commandeDAO;
    private LigneCommandeDAO ligneDAO;
    private PlatDAO          platDAO;

    // panier en mémoire : platId → ligne
    private final Map<Integer, LigneCommande> panier = new LinkedHashMap<>();

    public ServeuseController(
            ServeuseGUI view,
            CommandeDAO cDAO,
            LigneCommandeDAO lDAO,
            PlatDAO pDAO
    ) {
        this.view        = view;
        this.commandeDAO = cDAO;
        this.ligneDAO    = lDAO;
        this.platDAO     = pDAO;

        loadMenu();
        loadCommandes();

        view.btnRefresh.addActionListener(e -> loadCommandes());
        view.btnCommander.addActionListener(e -> ajouterAuPanier());
        view.btnSupprimerPanier.addActionListener(e -> retirerDuPanier());
        view.btnViderPanier.addActionListener(e -> viderPanier());
        view.btnValiderPanier.addActionListener(e -> validerCommande());
        view.btnServir.addActionListener(e -> marquerServie());
        view.btnFacture.addActionListener(e -> afficherFacture());
    }

    // ── MENU ────────────────────────────────────────────
    private void loadMenu() {
        view.modelMenu.setRowCount(0);
        for (Plat p : platDAO.getAll()) {
            view.modelMenu.addRow(new Object[]{
                p.getId(), p.getNom(), p.getPrix()
            });
        }
    }

    // ── COMMANDES ───────────────────────────────────────
    private void loadCommandes() {
        view.model.setRowCount(0);
        for (Commande c : commandeDAO.getAll()) {
            view.model.addRow(new Object[]{
                c.getId(), c.getTableNum(), c.getDateHeure(), c.getStatut()
            });
        }
    }

    // ── PANIER : AJOUTER ────────────────────────────────
    private void ajouterAuPanier() {
        int row = view.tableMenu.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Sélectionne un plat.");
            return;
        }

        int qte;
        try {
            qte = Integer.parseInt(view.txtQuantite.getText().trim());
            if (qte <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Quantité invalide.");
            return;
        }

        int    platId = (int)    view.modelMenu.getValueAt(row, 0);
        String nom    = (String) view.modelMenu.getValueAt(row, 1);
        double prix   = (double) view.modelMenu.getValueAt(row, 2);

        // si le plat est déjà dans le panier → on cumule la quantité
        if (panier.containsKey(platId)) {
            LigneCommande existing = panier.get(platId);
            existing.setQte(existing.getQte() + qte);
        } else {
            LigneCommande lc = new LigneCommande();
            lc.setPlatId(platId);
            lc.setQte(qte);
            lc.setPrixUnitaire(BigDecimal.valueOf(prix));
            panier.put(platId, lc);
        }

        refreshPanier();
    }

    // ── PANIER : RETIRER UNE LIGNE ──────────────────────
    private void retirerDuPanier() {
        int row = view.tablePanier.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Sélectionne un article du panier.");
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

    // ── PANIER : RAFRAÎCHIR L'AFFICHAGE ─────────────────
    private void refreshPanier() {
        view.modelPanier.setRowCount(0);
        for (Map.Entry<Integer, LigneCommande> entry : panier.entrySet()) {
            int        platId = entry.getKey();
            LigneCommande lc  = entry.getValue();
            Plat plat         = platDAO.findById(platId);
            String nom        = (plat != null) ? plat.getNom() : "Plat #" + platId;
            BigDecimal sous   = lc.getPrixUnitaire()
                                  .multiply(BigDecimal.valueOf(lc.getQte()));
            view.modelPanier.addRow(new Object[]{
                platId,
                nom,
                lc.getQte(),
                String.format("%.3f DT", lc.getPrixUnitaire()),
                String.format("%.3f DT", sous)
            });
        }
    }

    // ── VALIDER COMMANDE ────────────────────────────────
    private void validerCommande() {
        if (panier.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Le panier est vide.");
            return;
        }

        // ── créer la commande avec la date courante ──────────
        Commande c = new Commande();
        c.setDateHeure(java.time.LocalDateTime.now());   // ← FIX 1 : ne plus laisser null
        c.setStatut("en_attente");
        c.setTableNum(1);
        c.setServeuseId(1);
        c.setClientId(1);

        int newId = commandeDAO.add(c);                  // ← FIX 2 : récupérer l'id généré

        if (newId == -1) {
            JOptionPane.showMessageDialog(view, "Erreur lors de la création de la commande.");
            return;
        }

        c.setId(newId);                                  // ← appliquer l'id sur l'objet

        // ── insérer chaque ligne avec le bon commande_id ────
        for (LigneCommande lc : panier.values()) {
            lc.setCommandeId(newId);
            ligneDAO.add(lc);
        }

        JOptionPane.showMessageDialog(view, "Commande #" + newId + " envoyée !");
        viderPanier();
        loadCommandes();
    }

    // ── MARQUER SERVIE ──────────────────────────────────
    private void marquerServie() {
        int row = view.table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Sélectionne une commande.");
            return;
        }
        int id    = (int) view.model.getValueAt(row, 0);
        Commande c = commandeDAO.findById(id);
        c.setStatut("servie");
        commandeDAO.update(c);
        loadCommandes();
    }

    // ── FACTURE ─────────────────────────────────────────
    private void afficherFacture() {
        int row = view.table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Sélectionne une commande d'abord.");
            return;
        }

        int commandeId = (int) view.model.getValueAt(row, 0);
        int tableNum   = (int) view.model.getValueAt(row, 1);

        List<LigneCommande> lignes = ligneDAO.findByCommandeId(commandeId);
        if (lignes == null || lignes.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Aucune ligne trouvée pour cette commande.");
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("========== FACTURE ==========\n");
        sb.append("Table    : ").append(tableNum).append("\n");
        sb.append("Commande : #").append(commandeId).append("\n");
        sb.append("-----------------------------\n");

        BigDecimal total = BigDecimal.ZERO;
        for (LigneCommande lc : lignes) {
            Plat plat  = platDAO.findById(lc.getPlatId());
            String nom = (plat != null) ? plat.getNom() : "Plat #" + lc.getPlatId();
            BigDecimal sous = lc.getPrixUnitaire()
                                .multiply(BigDecimal.valueOf(lc.getQte()));
            total = total.add(sous);
            sb.append(String.format("%-20s x%-3d  %.3f DT%n", nom, lc.getQte(), sous));
        }

        sb.append("-----------------------------\n");
        sb.append(String.format("TOTAL        :  %.3f DT%n", total));
        sb.append("=============================");

        JOptionPane.showMessageDialog(view, sb.toString(), "Facture",
                JOptionPane.INFORMATION_MESSAGE);
    }
}