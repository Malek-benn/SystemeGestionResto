package model;

//Plat.java
import java.math.BigDecimal;

public class Plat {
 private int id;
 private String nom;
 private String description;
 private double prix;
 private boolean disponible;
 private int menuId;
 

 public Plat() {}
 public Plat(int id, String nom, double prix, boolean disponible, int menuId) {
     this.id = id;
     this.nom = nom;
     this.prix = prix;
     this.disponible = disponible;
     this.menuId = menuId;
 }

 public int getId() { return id; }
 public void setId(int id) { this.id = id; }
 public String getNom() { return nom; }
 public void setNom(String nom) { this.nom = nom; }
 public String getDescription() { return description; }
 public void setDescription(String description) { this.description = description; }
 public double getPrix() { return prix; }
 public void setPrix(double d) { this.prix = d; }
 public boolean isDisponible() { return disponible; }
 public void setDisponible(boolean disponible) { this.disponible = disponible; }
 public int getMenuId() { return menuId; }
 public void setMenuId(int menuId) { this.menuId = menuId; }
}