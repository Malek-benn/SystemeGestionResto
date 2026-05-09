package model;

public class Cuisinier extends Utilisateur {

 public Cuisinier() {}
 public Cuisinier(int id, String nom, String motDePasse) {
     super(id, nom, motDePasse, "cuisinier");
 }
}