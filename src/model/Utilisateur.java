package model;

public class Utilisateur {
    private int id;
    private String nom;
    private String mot_de_passe;
    private String role;

    public Utilisateur() {}

    public Utilisateur(int id, String nom, String mot_de_passe, String role) {
        this.id = id;
        this.nom = nom;
        this.mot_de_passe = mot_de_passe;
        this.role = role;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getMot_de_passe() { return mot_de_passe; }
    public void setMot_de_passe(String mot_de_passe) { this.mot_de_passe = mot_de_passe; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

}