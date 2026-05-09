package model;

//Commande.java
import java.time.LocalDateTime;

public class Commande {
	 private int id;
	 private LocalDateTime dateHeure;
	 private String statut;
	 private int tableNum;
	 private int serveuseId;
	 private int clientId;
	
	 public Commande() {}
	 public Commande(int id, LocalDateTime dateHeure, String statut, int tableNum, int serveuseId, int clientId) {
	     this.id = id;
	     this.dateHeure = dateHeure;
	     this.statut = statut;
	     this.tableNum = tableNum;
	     this.serveuseId = serveuseId;
	     this.clientId = clientId;
	 }
	
	 public int getId() { return id; }
	 public void setId(int id) { this.id = id; }
	 public LocalDateTime getDateHeure() { return dateHeure; }
	 public void setDateHeure(LocalDateTime dateHeure) { this.dateHeure = dateHeure; }
	 public String getStatut() { return statut; }
	 public void setStatut(String statut) { this.statut = statut; }
	 public int getTableNum() { return tableNum; }
	 public void setTableNum(int tableNum) { this.tableNum = tableNum; }
	 public int getServeuseId() { return serveuseId; }
	 public void setServeuseId(int serveuseId) { this.serveuseId = serveuseId; }
	 public int getClientId() { return clientId; }
	 public void setClientId(int clientId) { this.clientId = clientId; }
}