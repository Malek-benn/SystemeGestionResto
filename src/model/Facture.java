package model;

import java.time.LocalDate;

public class Facture {
 private int id;
 private LocalDate dateEmission;
 private double montantTotal;
 private int commandeId;

 public Facture() {}
 public Facture(int id, LocalDate dateEmission, double montantTotal, int commandeId) {
     this.id = id;
     this.dateEmission = dateEmission;
     this.montantTotal = montantTotal;
     this.commandeId = commandeId;
 }

 public int getId() { return id; }
 public void setId(int id) { this.id = id; }
 public LocalDate getDateEmission() { return dateEmission; }
 public void setDateEmission(LocalDate dateEmission) { this.dateEmission = dateEmission; }
 public double getMontantTotal() { return montantTotal; }
 public void setMontantTotal(double montantTotal) { this.montantTotal = montantTotal; }
 public int getCommandeId() { return commandeId; }
 public void setCommandeId(int commandeId) { this.commandeId = commandeId; }
}