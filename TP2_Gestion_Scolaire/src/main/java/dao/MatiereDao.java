
package dao;

import config.Database;
import model.Matiere;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatiereDao {

    // Afficher toutes les matières
    public List<Matiere> findAll() {
        List<Matiere> liste = new ArrayList<>();

        String sql = "SELECT * FROM matieres ORDER BY NOM";

        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Matiere m = new Matiere(
                    rs.getInt("ID"),
                    rs.getString("NOM")
                );

                liste.add(m);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }

    // Ajouter une matière
    public boolean add(Matiere m) {
        String sql = "INSERT INTO matieres (NOM) VALUES (?)";

        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, m.getNom());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Modifier une matière
    public boolean update(Matiere m) {
        String sql = "UPDATE matieres SET NOM = ? WHERE ID = ?";

        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, m.getNom());
            ps.setInt(2, m.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Supprimer une matière
    public boolean delete(int id) {
        String sql = "DELETE FROM matieres WHERE ID = ?";

        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
