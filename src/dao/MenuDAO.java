// dao/MenuDAO.java
package dao;

import java.sql.*;
import java.util.*;
import model.Menu;
import util.SingletonConnection;

public class MenuDAO implements IdDAO<Menu> {

    Connection cn = SingletonConnection.getInstance();

    @Override
    public Menu findById(int id) {
        String sql = "SELECT * FROM menu WHERE id = ?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Menu(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("description")
                );
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public List<Menu> getAll() {
        List<Menu> liste = new ArrayList<>();
        String sql = "SELECT * FROM menu";
        try {
            Statement st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                liste.add(new Menu(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("description")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return liste;
    }

    @Override
    public int add(Menu m) {
        String sql = "INSERT INTO menu (nom, description) VALUES (?, ?)";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, m.getNom());
            ps.setString(2, m.getDescription());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
		return 0;
    }

    @Override
    public void update(Menu m) {
        String sql = "UPDATE menu SET nom=?, description=? WHERE id=?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, m.getNom());
            ps.setString(2, m.getDescription());
            ps.setInt(3, m.getId());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @Override
    public void delete(Menu m) {
        String sql = "DELETE FROM menu WHERE id=?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, m.getId());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
}