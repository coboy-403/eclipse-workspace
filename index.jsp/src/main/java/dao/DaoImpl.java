package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DaoImpl implements IDao {

	private final String s1 = "com.mysql.cj.jdbc.Driver";
	private final String s2 = "jdbc:mysql://localhost:3306/DB_SOC_ISI_FTA?useUnicode=true&useJDBCCompliantTimezoneShift=true&useLegacyDatetimeCode=false&serverTimezone=UTC";
	private final String s3 = "root";
	private final String s4 = "";

	@Override
	public void addStudent(Student st) {
		try {
			Class.forName(s1);
			Connection con = DriverManager.getConnection(s2, s3, s4);
			PreparedStatement ps = con.prepareStatement(
					"INSERT INTO STUDENTS(FIRSTNAME, LASTNAME, DATEBIRTH) VALUES(?, ?, ?)");
			ps.setString(1, st.getFirstNameStudent());
			ps.setString(2, st.getLastNameStudent());
			ps.setDate(3, st.getDateBirthStudent());
			ps.executeUpdate();
			ps.close();
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<Student> getAllStudent() {
		List<Student> stds = new ArrayList<Student>();
		try {
			Class.forName(s1);
			Connection con = DriverManager.getConnection(s2, s3, s4);
			PreparedStatement ps = con.prepareStatement("SELECT * FROM STUDENTS");
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				Student etd = new Student();
				etd.setIdStudent(rs.getInt("ID"));
				etd.setFirstNameStudent(rs.getString("FIRSTNAME"));
				etd.setLastNameStudent(rs.getString("LASTNAME"));
				etd.setDateBirthStudent(rs.getDate("DATEBIRTH"));
				stds.add(etd);
			}

			rs.close();
			ps.close();
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return stds;
	}

	@Override
	public Student getStudentById(int id) {
		Student st = new Student();
		try {
			Class.forName(s1);
			Connection connection = DriverManager.getConnection(s2, s3, s4);
			PreparedStatement ps = connection.prepareStatement("SELECT * FROM STUDENTS WHERE ID = ?");
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				st.setIdStudent(rs.getInt("ID"));
				st.setFirstNameStudent(rs.getString("FIRSTNAME"));
				st.setLastNameStudent(rs.getString("LASTNAME"));
				st.setDateBirthStudent(rs.getDate("DATEBIRTH"));
			}

			rs.close();
			ps.close();
			connection.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return st;
	}

	@Override
	public void deleteStudent(int id) {
		try {
			Class.forName(s1);
			Connection connection = DriverManager.getConnection(s2, s3, s4);
			PreparedStatement ps = connection.prepareStatement("DELETE FROM STUDENTS WHERE ID = ?");
			ps.setInt(1, id);
			ps.executeUpdate();
			ps.close();
			connection.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void updateStudent(int id, Student st) {
		try {
			Class.forName(s1);
			Connection con = DriverManager.getConnection(s2, s3, s4);
			PreparedStatement ps = con.prepareStatement(
					"UPDATE STUDENTS SET FIRSTNAME = ?, LASTNAME = ?, DATEBIRTH = ? WHERE ID = ?");
			ps.setString(1, st.getFirstNameStudent());
			ps.setString(2, st.getLastNameStudent());
			ps.setDate(3, st.getDateBirthStudent());
			ps.setInt(4, id);
			ps.executeUpdate();
			ps.close();
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}