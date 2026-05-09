package dao;

import java.sql.*;
import java.util.*;

import model.Commande;
import util.SingletonConnection;

public class CommandeDAO implements IdDAO<Commande> {

    Connection cn = SingletonConnection.getInstance();

    @Override
    public Commande findById(int id) {
        String sql = "SELECT * FROM commande WHERE id = ?";

        try {
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new Commande(
                    rs.getInt("id"),
                    rs.getTimestamp("date_heure").toLocalDateTime(),
                    rs.getString("statut"),
                    rs.getInt("table_num"),
                    rs.getInt("serveur_id"),
                    rs.getInt("client_id")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<Commande> getAll() {

        List<Commande> liste = new ArrayList<>();

        String sql = "SELECT * FROM commande";

        try {

            Statement st = cn.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                liste.add(
                    new Commande(
                        rs.getInt("id"),
                        rs.getTimestamp("date_heure").toLocalDateTime(),
                        rs.getString("statut"),
                        rs.getInt("table_num"),
                        rs.getInt("serveur_id"),
                        rs.getInt("client_id")
                    )
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return liste;
    }

    public int add(Commande c) {

        int idGenerated = -1;

        try {

            String sql =
                "INSERT INTO commande(date_heure, statut, table_num, serveur_id, client_id) " +
                "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps =
                cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setTimestamp(1, Timestamp.valueOf(c.getDateHeure()));
            ps.setString(2, c.getStatut());
            ps.setInt(3, c.getTableNum());
            ps.setInt(4, c.getServeuseId());
            ps.setInt(5, c.getClientId());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                idGenerated = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return idGenerated;
    }

    @Override
    public void update(Commande c) {

        String sql =
            "UPDATE commande SET statut=?, table_num=?, serveur_id=?, client_id=? WHERE id=?";

        try {

            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, c.getStatut());
            ps.setInt(2, c.getTableNum());
            ps.setInt(3, c.getServeuseId());
            ps.setInt(4, c.getClientId());
            ps.setInt(5, c.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(Commande c) {

        String sql = "DELETE FROM commande WHERE id=?";

        try {

            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, c.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateStatus(int id, String status) {

        try {

            String sql =
                "UPDATE commande SET statut=? WHERE id=?";

            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, status);
            ps.setInt(2, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Commande> getByStatus(String status) {

        List<Commande> liste = new ArrayList<>();

        try {

            String sql =
                "SELECT * FROM commande WHERE statut=?";

            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, status);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                liste.add(
                    new Commande(
                        rs.getInt("id"),
                        rs.getTimestamp("date_heure").toLocalDateTime(),
                        rs.getString("statut"),
                        rs.getInt("table_num"),
                        rs.getInt("serveur_id"),
                        rs.getInt("client_id")
                    )
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return liste;
    }
}