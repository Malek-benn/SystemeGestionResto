
package dao;

import java.sql.*;
import java.util.*;
import model.Cuisinier;
import util.SingletonConnection;

public class CuisinierDAO implements IdDAO<Cuisinier> {

    Connection cn = SingletonConnection.getInstance();

    @Override
    public Cuisinier findById(int id) {
        String sql = "SELECT u.* FROM utilisateur u " +
                     "JOIN cuisinier c ON u.id = c.utilisateur_id WHERE u.id = ?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Cuisinier(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("mot_de_passe")
                );
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public List<Cuisinier> getAll() {
        List<Cuisinier> liste = new ArrayList<>();
        String sql = "SELECT u.* FROM utilisateur u " +
                     "JOIN cuisinier c ON u.id = c.utilisateur_id";
        try {
            Statement st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                liste.add(new Cuisinier(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("mot_de_passe")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return liste;
    }

    @Override
    public int add(Cuisinier c) {
        String sqlU = "INSERT INTO utilisateur (nom, mot_de_passe, role) VALUES (?, ?, 'cuisinier')";
        String sqlC = "INSERT INTO cuisinier (utilisateur_id) VALUES (?)";
        try {
            PreparedStatement ps = cn.prepareStatement(sqlU, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, c.getNom());
            ps.setString(2, c.getMot_de_passe());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                int newId = keys.getInt(1);
                PreparedStatement ps2 = cn.prepareStatement(sqlC);
                ps2.setInt(1, newId);
                ps2.executeUpdate();
            }
        } catch (Exception e) { e.printStackTrace(); }
		return 0;
    }

    @Override
    public void update(Cuisinier c) {
        String sql = "UPDATE utilisateur SET nom=?, mot_de_passe=? WHERE id=?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, c.getNom());
            ps.setString(2, c.getMot_de_passe());
            ps.setInt(3, c.getId());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @Override
    public void delete(Cuisinier c) {
        String sqlC = "DELETE FROM cuisinier WHERE utilisateur_id=?";
        String sqlU = "DELETE FROM utilisateur WHERE id=?";
        try {
            PreparedStatement ps1 = cn.prepareStatement(sqlC);
            ps1.setInt(1, c.getId());
            ps1.executeUpdate();

            PreparedStatement ps2 = cn.prepareStatement(sqlU);
            ps2.setInt(1, c.getId());
            ps2.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
}