package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import model.Enseignant;

public class EnseignantDao {

    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://localhost:3306/db_soc_isi_fta?useUnicode=true&useJDBCCompliantTimezoneShift=true&useLegacyDatetimeCode=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private Connection getConnection() throws Exception {
        Class.forName(DRIVER);
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public List<Enseignant> findAll() {
        List<Enseignant> list = new ArrayList<>();
        String sql = "SELECT id, firstname, lastname, email, specialite, user_id FROM enseignants ORDER BY id DESC";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Enseignant e = new Enseignant();
                e.setId(rs.getInt("id"));
                e.setFirstname(rs.getString("firstname"));
                e.setLastname(rs.getString("lastname"));
                e.setEmail(rs.getString("email"));
                e.setSpecialite(rs.getString("specialite"));
                int uid = rs.getInt("user_id");
                e.setUserId(rs.wasNull() ? null : uid);
                list.add(e);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public Enseignant findById(int id) {
        String sql = "SELECT id, firstname, lastname, email, specialite, user_id FROM enseignants WHERE id = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Enseignant e = new Enseignant();
                    e.setId(rs.getInt("id"));
                    e.setFirstname(rs.getString("firstname"));
                    e.setLastname(rs.getString("lastname"));
                    e.setEmail(rs.getString("email"));
                    e.setSpecialite(rs.getString("specialite"));
                    int uid = rs.getInt("user_id");
                    e.setUserId(rs.wasNull() ? null : uid);
                    return e;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public void insert(Enseignant e) {
        String sql = "INSERT INTO enseignants(firstname, lastname, email, specialite, user_id) VALUES(?, ?, ?, ?, ?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, e.getFirstname());
            ps.setString(2, e.getLastname());
            ps.setString(3, e.getEmail());
            ps.setString(4, e.getSpecialite());
            if (e.getUserId() == null) {
                ps.setNull(5, Types.INTEGER);
            } else {
                ps.setInt(5, e.getUserId());
            }
            ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void update(Enseignant e) {
        String sql = "UPDATE enseignants SET firstname = ?, lastname = ?, email = ?, specialite = ? WHERE id = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, e.getFirstname());
            ps.setString(2, e.getLastname());
            ps.setString(3, e.getEmail());
            ps.setString(4, e.getSpecialite());
            ps.setInt(5, e.getId());
            ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM enseignants WHERE id = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}