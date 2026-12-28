
package dao;

import config.Database;
import model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDao {

    public List<Student> findAll() {
        List<Student> students = new ArrayList<>();

        String sql = "SELECT ID, FIRSTNAME, LASTNAME, DATEBIRTH FROM students";

        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Student s = new Student(
                    rs.getInt("ID"),
                    rs.getString("FIRSTNAME"),
                    rs.getString("LASTNAME"),
                    rs.getDate("DATEBIRTH")
                );

                students.add(s);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return students;
    }

    public boolean add(Student s) {
        String sql = "INSERT INTO students (FIRSTNAME, LASTNAME, DATEBIRTH) VALUES (?, ?, ?)";

        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, s.getFirstName());
            ps.setString(2, s.getLastName());
            ps.setDate(3, s.getDateBirth());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public Student findById(int id) {

        String sql = "SELECT ID, FIRSTNAME, LASTNAME, DATEBIRTH " +
                     "FROM students WHERE ID = ?";

        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    Student student = new Student();

                    student.setId(rs.getInt("ID"));
                    student.setFirstName(rs.getString("FIRSTNAME"));
                    student.setLastName(rs.getString("LASTNAME"));
                    student.setDateBirth(rs.getDate("DATEBIRTH"));

                    return student;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM students WHERE ID = ?";

        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean update(Student s) {
        String sql = "UPDATE students SET FIRSTNAME=?, LASTNAME=?, DATEBIRTH=? WHERE ID=?";

        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, s.getFirstName());
            ps.setString(2, s.getLastName());
            ps.setDate(3, s.getDateBirth());
            ps.setInt(4, s.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public Student findByUserId(int userId) {

        String sql = "SELECT ID, FIRSTNAME, LASTNAME, DATEBIRTH "
                   + "FROM students WHERE USER_ID = ?";

        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new Student(
                        rs.getInt("ID"),
                        rs.getString("FIRSTNAME"),
                        rs.getString("LASTNAME"),
                        rs.getDate("DATEBIRTH")
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}
