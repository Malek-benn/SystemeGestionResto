
package dao;

import java.sql.*;
import java.util.*;
import model.Facture;
import util.SingletonConnection;

public class FactureDAO implements IdDAO<Facture> {

    Connection cn = SingletonConnection.getInstance();

    @Override
    public Facture findById(int id) {
        String sql = "SELECT * FROM facture WHERE id = ?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Facture(
                    rs.getInt("id"),
                    rs.getDate("date_emission").toLocalDate(),
                    rs.getDouble("montant_total"),
                    rs.getInt("commande_id")
                );
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public List<Facture> getAll() {
        List<Facture> liste = new ArrayList<>();
        String sql = "SELECT * FROM facture";
        try {
            Statement st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                liste.add(new Facture(
                    rs.getInt("id"),
                    rs.getDate("date_emission").toLocalDate(),
                    rs.getDouble("montant_total"),
                    rs.getInt("commande_id")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return liste;
    }

    @Override
    public int add(Facture f) {
        String sql = "INSERT INTO facture (montant_total, commande_id) VALUES (?, ?)";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setDouble(1, f.getMontantTotal());
            ps.setInt(2, f.getCommandeId());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
		return (int) f.getMontantTotal();
    }

    @Override
    public void update(Facture f) {
        String sql = "UPDATE facture SET montant_total=?, commande_id=? WHERE id=?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setDouble(1, f.getMontantTotal());
            ps.setInt(2, f.getCommandeId());
            ps.setInt(3, f.getId());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @Override
    public void delete(Facture f) {
        String sql = "DELETE FROM facture WHERE id=?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, f.getId());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
}