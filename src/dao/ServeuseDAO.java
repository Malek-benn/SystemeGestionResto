package dao;
import java.sql.*;
import java.util.*;
import model.Serveuse;
import util.SingletonConnection;

public class ServeuseDAO implements IdDAO<Serveuse> {

 Connection cn = SingletonConnection.getInstance();

 @Override
 public Serveuse findById(int id) {
     String sql = "SELECT u.*, s.badge FROM utilisateur u " +
                  "JOIN serveuse s ON u.id = s.utilisateur_id WHERE u.id = ?";
     try {
         PreparedStatement ps = cn.prepareStatement(sql);
         ps.setInt(1, id);
         ResultSet rs = ps.executeQuery();
         if (rs.next()) {
             return new Serveuse(
                 rs.getInt("id"),
                 rs.getString("nom"),
                 rs.getString("mot_de_passe"),
                 rs.getString("badge")
             );
         }
     } catch (Exception e) { e.printStackTrace(); }
     return null;
 }

 @Override
 public List<Serveuse> getAll() {
     List<Serveuse> liste = new ArrayList<>();
     String sql = "SELECT u.*, s.badge FROM utilisateur u " +
                  "JOIN serveuse s ON u.id = s.utilisateur_id";
     try {
         Statement st = cn.createStatement();
         ResultSet rs = st.executeQuery(sql);
         while (rs.next()) {
             liste.add(new Serveuse(
                 rs.getInt("id"),
                 rs.getString("nom"),
                 rs.getString("mot_de_passe"),
                 rs.getString("badge")
             ));
         }
     } catch (Exception e) { e.printStackTrace(); }
     return liste;
 }

 @Override
 public int add(Serveuse s) {
     String sqlU = "INSERT INTO utilisateur (nom, mot_de_passe, role) VALUES (?, ?, 'serveuse')";
     String sqlS = "INSERT INTO serveuse (utilisateur_id, badge) VALUES (?, ?)";
     try {
         PreparedStatement ps = cn.prepareStatement(sqlU, Statement.RETURN_GENERATED_KEYS);
         ps.setString(1, s.getNom());
         ps.setString(2, s.getMot_de_passe());
         ps.executeUpdate();

         ResultSet keys = ps.getGeneratedKeys();
         if (keys.next()) {
             int newId = keys.getInt(1);
             PreparedStatement ps2 = cn.prepareStatement(sqlS);
             ps2.setInt(1, newId);
             ps2.setString(2, s.getBadge());
             ps2.executeUpdate();
         }
     } catch (Exception e) { e.printStackTrace(); }
	 return 0;
 }

 @Override
 public void update(Serveuse s) {
     String sqlU = "UPDATE utilisateur SET nom=?, mot_de_passe=? WHERE id=?";
     String sqlS = "UPDATE serveuse SET badge=? WHERE utilisateur_id=?";
     try {
         PreparedStatement ps1 = cn.prepareStatement(sqlU);
         ps1.setString(1, s.getNom());
         ps1.setString(2, s.getMot_de_passe());
         ps1.setInt(3, s.getId());
         ps1.executeUpdate();

         PreparedStatement ps2 = cn.prepareStatement(sqlS);
         ps2.setString(1, s.getBadge());
         ps2.setInt(2, s.getId());
         ps2.executeUpdate();
     } catch (Exception e) { e.printStackTrace(); }
 }

 @Override
 public void delete(Serveuse s) {
     String sqlS = "DELETE FROM serveuse WHERE utilisateur_id=?";
     String sqlU = "DELETE FROM utilisateur WHERE id=?";
     try {
         PreparedStatement ps1 = cn.prepareStatement(sqlS);
         ps1.setInt(1, s.getId());
         ps1.executeUpdate();

         PreparedStatement ps2 = cn.prepareStatement(sqlU);
         ps2.setInt(1, s.getId());
         ps2.executeUpdate();
     } catch (Exception e) { e.printStackTrace(); }
 }
}