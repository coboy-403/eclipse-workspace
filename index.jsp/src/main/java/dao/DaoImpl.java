
package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DaoImpl implements IDao {

    private final String s1 = "com.mysql.cj.jdbc.Driver";
    private final String s2 = "jdbc:mysql://localhost:3306/DB_SOC_ISI_FTA?serverTimezone=UTC";
    private final String s3 = "root";
    private final String s4 = "";

    private Connection getConnection() throws Exception {
        Class.forName(s1);
        return DriverManager.getConnection(s2, s3, s4);
    }

    @Override
    public void addStudent(Student st) {
        String sql = "INSERT INTO STUDENTS(FIRSTNAME, LASTNAME, DATEBIRTH) VALUES(?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, st.getFirstNameStudent());
            ps.setString(2, st.getLastNameStudent());
            ps.setDate(3, st.getDateBirthStudent());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Student> getAllStudent() {
        List<Student> stds = new ArrayList<>();

        String sql = "SELECT * FROM STUDENTS";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Student etd = new Student();

                etd.setIdStudent(rs.getInt("ID"));
                etd.setFirstNameStudent(rs.getString("FIRSTNAME"));
                etd.setLastNameStudent(rs.getString("LASTNAME"));
                etd.setDateBirthStudent(rs.getDate("DATEBIRTH"));

                stds.add(etd);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return stds;
    }

    @Override
    public Student getStudentById(int id) {
        Student st = null;

        String sql = "SELECT * FROM STUDENTS WHERE ID = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    st = new Student();

                    st.setIdStudent(rs.getInt("ID"));
                    st.setFirstNameStudent(rs.getString("FIRSTNAME"));
                    st.setLastNameStudent(rs.getString("LASTNAME"));
                    st.setDateBirthStudent(rs.getDate("DATEBIRTH"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return st;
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

            ps.setString(1, st.getFirstNameStudent());
            ps.setString(2, st.getLastNameStudent());
            ps.setDate(3, st.getDateBirthStudent());
            ps.setInt(4, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
