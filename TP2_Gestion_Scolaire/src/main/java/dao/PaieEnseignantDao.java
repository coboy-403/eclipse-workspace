package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import model.Enseignant;
import model.PaieEnseignant;

public class PaieEnseignantDao {

    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://localhost:3306/db_soc_isi_fta?useUnicode=true&useJDBCCompliantTimezoneShift=true&useLegacyDatetimeCode=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private Connection getConnection() throws Exception {
        Class.forName(DRIVER);
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public List<Enseignant> getAllEnseignants() {
        List<Enseignant> list = new ArrayList<>();
        String sql = "SELECT id, firstname, lastname, email, specialite FROM enseignants ORDER BY lastname, firstname";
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
                list.add(e);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public void upsertHeures(int enseignantId, int matiereId, double heures, Double tarifOverride) {
        String sql = "INSERT INTO enseignant_matieres (enseignant_id, matiere_id, heures_effectuees, tarif_heure) "
                   + "VALUES (?, ?, ?, ?) "
                   + "ON DUPLICATE KEY UPDATE heures_effectuees = VALUES(heures_effectuees), tarif_heure = VALUES(tarif_heure)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, enseignantId);
            ps.setInt(2, matiereId);
            ps.setDouble(3, heures);
            if (tarifOverride == null) {
                ps.setNull(4, Types.DECIMAL);
            } else {
                ps.setDouble(4, tarifOverride);
            }
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<PaieEnseignant> getDetailsPaie() {
        List<PaieEnseignant> list = new ArrayList<>();
        String sql = "SELECT e.id AS eid, CONCAT(e.firstname, ' ', e.lastname) AS prof, "
                   + "m.ID AS mid, m.NOM AS matiere, em.heures_effectuees, "
                   + "COALESCE(em.tarif_heure, m.TARIF_HEURE) AS tarif, "
                   + "(em.heures_effectuees * COALESCE(em.tarif_heure, m.TARIF_HEURE)) AS montant "
                   + "FROM enseignant_matieres em "
                   + "JOIN enseignants e ON e.id = em.enseignant_id "
                   + "JOIN matieres m ON m.ID = em.matiere_id "
                   + "ORDER BY e.lastname, m.NOM";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                PaieEnseignant p = new PaieEnseignant();
                p.setEnseignantId(rs.getInt("eid"));
                p.setProfNom(rs.getString("prof"));
                p.setMatiereId(rs.getInt("mid"));
                p.setMatiereNom(rs.getString("matiere"));
                p.setHeuresEffectuees(rs.getDouble("heures_effectuees"));
                p.setTarifHeure(rs.getDouble("tarif"));
                p.setMontantMatiere(rs.getDouble("montant"));
                list.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}