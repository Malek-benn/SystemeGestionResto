package dao;

import java.sql.*;
import java.util.*;

import model.Client;
import model.Cuisinier;
import model.Serveuse;
import model.Utilisateur;
import util.SingletonConnection;


public class UtilisateurDAO implements IdDAO<Utilisateur> {

    Connection cn = SingletonConnection.getInstance();

    public Utilisateur findById(int id) {
        String sql = "SELECT * FROM utilisateur WHERE id = ?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Utilisateur(
                    rs.getInt("id"),
                    rs.getString("nom_utilisateur"),
                    rs.getString("mot_de_passe"),
                    rs.getString("roleUt")
                );
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public List<Utilisateur> getAll() {
        List<Utilisateur> liste = new ArrayList<>();
        String sql = "SELECT * FROM utilisateur";
        try {
            Statement st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                liste.add(new Utilisateur(
                    rs.getInt("id"),
                    rs.getString("nom_utilisateur"),
                    rs.getString("mot_de_passe"),
                    rs.getString("roleUt")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return liste;
    }

    @Override
    public int add(Utilisateur u) {
        String sql = "INSERT INTO utilisateur (nom_utilisateur, mot_de_passe, roleUt) VALUES (?, ?, ?)";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, u.getNom());
            ps.setString(2, u.getMot_de_passe());
            ps.setString(3, u.getRole());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
		return 0;
    }

    @Override
    public void update(Utilisateur u) {
        String sql = "UPDATE utilisateur SET nom_utilisateur=?, mot_de_passe=?, roleUt=? WHERE id=?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, u.getNom());
            ps.setString(2, u.getMot_de_passe());
            ps.setString(3, u.getRole());
            ps.setInt(4, u.getId());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @Override
    public void delete(Utilisateur u) {
        String sql = "DELETE FROM utilisateur WHERE id=?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, u.getId());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
    
    public Utilisateur login(String nom_utilisateur, String mot_de_passe) {
        Utilisateur user = null;

        try {
        	String sql = "SELECT * FROM utilisateur WHERE nom_utilisateur=? AND mot_de_passe=?";
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, nom_utilisateur);
            ps.setString(2, mot_de_passe);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                String role = rs.getString("roleUt");

                if(role.equals("client")) {
                    user = new Client();
                } else if(role.equals("serveur")) {
                    user = new Serveuse();
                } else if(role.equals("cuisinier")) {
                    user = new Cuisinier();
                }

                user.setId(rs.getInt("id"));
                user.setNom(rs.getString("nom_utilisateur"));
                user.setMot_de_passe(rs.getString("mot_de_passe"));
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return user;
    }
}