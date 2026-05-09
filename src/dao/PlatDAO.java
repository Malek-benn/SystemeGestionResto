// dao/PlatDAO.java
package dao;

import java.sql.*;
import java.util.*;
import java.math.BigDecimal;
import model.Plat;
import util.SingletonConnection;

public class PlatDAO implements IdDAO<Plat> {

    Connection cn = SingletonConnection.getInstance();

    @Override
    public Plat findById(int id) {
        String sql = "SELECT * FROM plat WHERE id = ?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Plat(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getDouble("prix"),
                    rs.getBoolean("disponible"),
                    rs.getInt("menu_id")
                );
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public List<Plat> getAll() {
        List<Plat> liste = new ArrayList<>();
        String sql = "SELECT * FROM plat";
        try {
            Statement st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                liste.add(new Plat(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getDouble("prix"),
                    rs.getBoolean("disponible"),
                    rs.getInt("menu_id")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return liste;
    }

    @Override
    public int add(Plat p) {

        String sql =
            "INSERT INTO plat (nom, prix, disponible, menu_id) VALUES (?, ?, ?, ?)";

        try {

            PreparedStatement ps =
                cn.prepareStatement(sql);

            ps.setString(1, p.getNom());
            ps.setDouble(2, p.getPrix());
            ps.setBoolean(3, p.isDisponible());
            ps.setInt(4, p.getMenuId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    @Override
    public void update(Plat p) {

        String sql =
            "UPDATE plat SET nom=?, prix=?, disponible=?, menu_id=? WHERE id=?";

        try {

            PreparedStatement ps =
                cn.prepareStatement(sql);

            ps.setString(1, p.getNom());
            ps.setDouble(2, p.getPrix());
            ps.setBoolean(3, p.isDisponible());
            ps.setInt(4, p.getMenuId());
            ps.setInt(5, p.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(Plat p) {

        String sqlLigne =
            "DELETE FROM ligne_commande WHERE plat_id=?";

        String sqlPlat =
            "DELETE FROM plat WHERE id=?";

        try {
            PreparedStatement ps1 =
                cn.prepareStatement(sqlLigne);

            ps1.setInt(1, p.getId());

            ps1.executeUpdate();
            
            PreparedStatement ps2 =
                cn.prepareStatement(sqlPlat);

            ps2.setInt(1, p.getId());

            ps2.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}