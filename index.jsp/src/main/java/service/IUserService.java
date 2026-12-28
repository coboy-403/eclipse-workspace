
package service;

import dao.User;

public interface IUserService {

    public User login(String username, String password);

}
