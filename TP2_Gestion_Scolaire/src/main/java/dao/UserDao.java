
package dao;

import config.Database;
import model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDao {


public User login(String username, String password) {

    String sql = "SELECT * FROM users WHERE USERNAME = ? AND PASSWORD = ?";

    try (Connection cn = Database.getConnection();
         PreparedStatement ps = cn.prepareStatement(sql)) {

        System.out.println("Database: " + cn.getCatalog());
        System.out.println("Username reçu: [" + username + "]");
        System.out.println("Password length: " +
            (password == null ? 0 : password.length()));

        ps.setString(1, username.trim());
        ps.setString(2, password);

        try (ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                System.out.println("LOGIN TROUVÉ");

                User user = new User();
                user.setId(rs.getInt("ID"));
                user.setUsername(rs.getString("USERNAME"));
                user.setPassword(rs.getString("PASSWORD"));
                user.setRole(rs.getString("ROLE"));

                return user;
            }

            System.out.println("LOGIN NON TROUVÉ");
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return null;
}

}
