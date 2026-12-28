package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DaoImpl implements IDao {

    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://localhost:3306/DB_SOC_ISI_FTA?useUnicode=true&useJDBCCompliantTimezoneShift=true&useLegacyDatetimeCode=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private Connection getConnection() throws Exception {
        Class.forName(DRIVER);
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    @Override
    public void addStudent(Student st) {
        String sql = "INSERT INTO STUDENTS(FIRSTNAME, LASTNAME, DATEBIRTH) VALUES(?, ?, ?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, st.getFirstname());
            ps.setString(2, st.getLastname());
            ps.setDate(3, st.getDatebirth());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Student> getAllStudent() {
        List<Student> stds = new ArrayList<>();
        String sql = "SELECT ID, FIRSTNAME, LASTNAME, DATEBIRTH FROM STUDENTS ORDER BY ID";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Student etd = new Student();
                etd.setId(rs.getInt("ID"));
                etd.setFirstname(rs.getString("FIRSTNAME"));
                etd.setLastname(rs.getString("LASTNAME"));
                etd.setDatebirth(rs.getDate("DATEBIRTH"));
                stds.add(etd);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("NB STUDENTS = " + stds.size());
        return stds;
    }

    @Override
    public Student getStudentById(int id) {
        String sql = "SELECT ID, FIRSTNAME, LASTNAME, DATEBIRTH FROM STUDENTS WHERE ID = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Student st = new Student();
                    st.setId(rs.getInt("ID"));
                    st.setFirstname(rs.getString("FIRSTNAME"));
                    st.setLastname(rs.getString("LASTNAME"));
                    st.setDatebirth(rs.getDate("DATEBIRTH"));
                    return st;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void deleteStudent(int id) {
        String sql = "DELETE FROM STUDENTS WHERE ID = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateStudent(int id, Student st) {
        String sql = "UPDATE STUDENTS SET FIRSTNAME = ?, LASTNAME = ?, DATEBIRTH = ? WHERE ID = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, st.getFirstname());
            ps.setString(2, st.getLastname());
            ps.setDate(3, st.getDatebirth());
            ps.setInt(4, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}