package dao;

import config.Database;
import model.StudentMatiere;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentMatiereDao {

    // Afficher les matières d'un étudiant
    public List<StudentMatiere> findByStudent(int studentId) {

        List<StudentMatiere> liste = new ArrayList<>();

        String sql = "SELECT sm.student_id, sm.matiere_id, sm.coefficient, sm.note, m.nom " +
                     "FROM student_matieres sm " +
                     "JOIN matieres m ON sm.matiere_id = m.id " +
                     "WHERE sm.student_id = ? " +
                     "ORDER BY m.nom";

        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    StudentMatiere sm = new StudentMatiere();
                    sm.setStudentId(rs.getInt("student_id"));
                    sm.setMatiereId(rs.getInt("matiere_id"));

                    double coeff = rs.getDouble("coefficient");
                    sm.setCoefficient(rs.wasNull() || coeff <= 0 ? 1.0 : coeff);

                    double note = rs.getDouble("note");
                    sm.setNote(rs.wasNull() ? null : note);

                    sm.setMatiereNom(rs.getString("nom"));
                    liste.add(sm);
                }
            }

        } catch (SQLException e) {
            System.err.println("[StudentMatiereDao.findByStudent] " + e.getMessage());
            e.printStackTrace();
        }

        return liste;
    }

    // Affecter une matière à un étudiant (avec coefficient)
    public boolean add(int studentId, int matiereId, double coefficient) {

        String sql = "INSERT INTO student_matieres (student_id, matiere_id, coefficient) VALUES (?, ?, ?)";

        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setInt(2, matiereId);
            ps.setDouble(3, coefficient > 0 ? coefficient : 1.0);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("[StudentMatiereDao.add] " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Modifier la note et le coefficient
    public boolean update(int studentId, int matiereId, Double note, double coefficient) {

        String sql = "UPDATE student_matieres " +
                     "SET note = ?, coefficient = ? " +
                     "WHERE student_id = ? AND matiere_id = ?";

        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            if (note == null) {
                ps.setNull(1, Types.DECIMAL);
            } else {
                ps.setDouble(1, note);
            }

            ps.setDouble(2, coefficient > 0 ? coefficient : 1.0);
            ps.setInt(3, studentId);
            ps.setInt(4, matiereId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("[StudentMatiereDao.update] " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Retirer une matière d'un étudiant
    public boolean delete(int studentId, int matiereId) {

        String sql = "DELETE FROM student_matieres WHERE student_id = ? AND matiere_id = ?";

        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setInt(2, matiereId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("[StudentMatiereDao.delete] " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}