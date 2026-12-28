
package service;

import dao.IUserDao;
import dao.User;
import dao.UserDaoImpl;

public class UserServiceImp implements IUserService {

    private IUserDao dao = new UserDaoImpl();

    @Override
    public User login(String username, String password) {
        return dao.login(username, password);
    }
}
