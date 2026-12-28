package service;

import dao.UserDao;
import model.User;

public class UserService {

    private UserDao dao = new UserDao();

    public User login(String username, String password) {

        if (username == null || username.trim().isEmpty()) {
            return null;
        }

        if (password == null || password.trim().isEmpty()) {
            return null;
        }

        return dao.login(username, password);
    }
}