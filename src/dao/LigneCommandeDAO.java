package dao;

import java.sql.*;
import java.util.*;
import model.LigneCommande;
import util.SingletonConnection;

public class LigneCommandeDAO {

    Connection cn = SingletonConnection.getInstance();

    public LigneCommande findById(int commandeId, int platId) {
        String sql = "SELECT * FROM ligne_commande WHERE commande_id=? AND plat_id=?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, commandeId);
            ps.setInt(2, platId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new LigneCommande(
                    rs.getInt("commande_id"),
                    rs.getInt("plat_id"),
                    rs.getInt("quantite"),
                    rs.getBigDecimal("prix_unitaire")
                );
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    public List<LigneCommande> getByCommande(int commandeId) {
        List<LigneCommande> liste = new ArrayList<>();
        String sql = "SELECT * FROM ligne_commande WHERE commande_id=?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, commandeId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                liste.add(new LigneCommande(
                    rs.getInt("commande_id"),
                    rs.getInt("plat_id"),
                    rs.getInt("quantite"),
                    rs.getBigDecimal("prix_unitaire")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return liste;
    }

    public void add(LigneCommande lc) {
        String sql = "INSERT INTO ligne_commande (commande_id, plat_id, quantite, prix_unitaire) VALUES (?, ?, ?, ?)";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, lc.getCommandeId());
            ps.setInt(2, lc.getPlatId());
            ps.setInt(3, lc.getQte());
            ps.setBigDecimal(4, lc.getPrixUnitaire());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void update(LigneCommande lc) {
        String sql = "UPDATE ligne_commande SET quantite=?, prix_unitaire=? WHERE commande_id=? AND plat_id=?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, lc.getQte());
            ps.setBigDecimal(2, lc.getPrixUnitaire());
            ps.setInt(3, lc.getCommandeId());
            ps.setInt(4, lc.getPlatId());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void delete(LigneCommande lc) {
        String sql = "DELETE FROM ligne_commande WHERE commande_id=? AND plat_id=?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, lc.getCommandeId());
            ps.setInt(2, lc.getPlatId());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public List<LigneCommande> findByCommandeId(int commandeId) {

        List<LigneCommande> liste = new ArrayList<>();

        String sql =
                "SELECT * FROM ligne_commande WHERE commande_id=?";

        try {

            PreparedStatement ps =
                    cn.prepareStatement(sql);

            ps.setInt(1, commandeId);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                LigneCommande lc = new LigneCommande(
                        rs.getInt("commande_id"),
                        rs.getInt("plat_id"),
                        rs.getInt("quantite"),
                        rs.getBigDecimal("prix_unitaire")
                );

                liste.add(lc);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return liste;
    }
}