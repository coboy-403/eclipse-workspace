
package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDaoImpl implements IUserDao {

    private final String driver = "com.mysql.cj.jdbc.Driver";

    private final String url =
        "jdbc:mysql://localhost:3306/db_soc_isi_fta?useSSL=false&serverTimezone=UTC";

    private final String user = "root";
    private final String password = "";

    private Connection getConnection() throws Exception {
        Class.forName(driver);
        return DriverManager.getConnection(url, user, password);
    }

    @Override
    public User login(String username, String password) {

        String sql = "SELECT * FROM users WHERE USERNAME = ? AND PASSWORD = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username.trim());
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    User u = new User();

                    u.setId(rs.getInt("ID"));
                    u.setUsername(rs.getString("USERNAME"));
                    u.setPassword(rs.getString("PASSWORD"));
                    u.setRole(rs.getString("ROLE"));

                    return u;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}
