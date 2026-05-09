package model;

import java.math.BigDecimal;

public class LigneCommande {
    private int commandeId;
    private int platId;
    private int qte;
    private BigDecimal prixUnitaire;

    public LigneCommande() {}

    public LigneCommande(int commandeId, int platId, int qte, BigDecimal prixUnitaire) {
        this.commandeId = commandeId;
        this.platId = platId;
        this.qte = qte;
        this.prixUnitaire = prixUnitaire;
    }

    public int getCommandeId() { return commandeId; }
    public void setCommandeId(int commandeId) { this.commandeId = commandeId; }
    public int getPlatId() { return platId; }
    public void setPlatId(int platId) { this.platId = platId; }
    public int getQte() { return qte; }
    public void setQte(int qte) { this.qte = qte; }
    public BigDecimal getPrixUnitaire() { return prixUnitaire; }
    public void setPrixUnitaire(BigDecimal prixUnitaire) { this.prixUnitaire = prixUnitaire; }

    public BigDecimal getSousTotal() {
        return prixUnitaire.multiply(BigDecimal.valueOf(qte));
    }
}