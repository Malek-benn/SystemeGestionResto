package model;


public class Serveuse extends Utilisateur {
 private String badge;

 public Serveuse() {}
 public Serveuse(int id, String nom, String motDePasse, String badge) {
     super(id, nom, motDePasse, "serveuse");
     this.badge = badge;
 }

 public String getBadge() { return badge; }
 public void setBadge(String badge) { this.badge = badge; }
}