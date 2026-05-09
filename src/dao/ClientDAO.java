// dao/ClientDAO.java
package dao;

import java.sql.*;
import java.util.*;
import model.Client;
import util.SingletonConnection;

public class ClientDAO implements IdDAO<Client> {

    Connection cn = SingletonConnection.getInstance();

    @Override
    public Client findById(int id) {
        String sql = "SELECT u.*, c.table_num FROM utilisateur u " +
                     "JOIN client c ON u.id = c.utilisateur_id WHERE u.id = ?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Client(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("mot_de_passe"),
                    rs.getInt("table_num")
                );
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public List<Client> getAll() {
        List<Client> liste = new ArrayList<>();
        String sql = "SELECT u.*, c.table_num FROM utilisateur u " +
                     "JOIN client c ON u.id = c.utilisateur_id";
        try {
            Statement st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                liste.add(new Client(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("mot_de_passe"),
                    rs.getInt("table_num")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return liste;
    }

    @Override
    public int add(Client c) {
        String sqlU = "INSERT INTO utilisateur (nom, mot_de_passe, role) VALUES (?, ?, 'client')";
        String sqlC = "INSERT INTO client (utilisateur_id, table_num) VALUES (?, ?)";
        try {
            PreparedStatement ps = cn.prepareStatement(sqlU, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, c.getNom());
            ps.setString(2, c.getMot_de_passe());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                int newId = keys.getInt(1);
                // Insérer dans client
                PreparedStatement ps2 = cn.prepareStatement(sqlC);
                ps2.setInt(1, newId);
                ps2.setInt(2, c.getTableNum());
                ps2.executeUpdate();
            }
        } catch (Exception e) { e.printStackTrace(); }
		return 0;
    }

    @Override
    public void update(Client c) {
        String sqlU = "UPDATE utilisateur SET nom=?, mot_de_passe=? WHERE id=?";
        String sqlC = "UPDATE client SET table_num=? WHERE utilisateur_id=?";
        try {
            PreparedStatement ps1 = cn.prepareStatement(sqlU);
            ps1.setString(1, c.getNom());
            ps1.setString(2, c.getMot_de_passe());
            ps1.setInt(3, c.getId());
            ps1.executeUpdate();

            PreparedStatement ps2 = cn.prepareStatement(sqlC);
            ps2.setInt(1, c.getTableNum());
            ps2.setInt(2, c.getId());
            ps2.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @Override
    public void delete(Client c) {
        String sqlC = "DELETE FROM client WHERE utilisateur_id=?";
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