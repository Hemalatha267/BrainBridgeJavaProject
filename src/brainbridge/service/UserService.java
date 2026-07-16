package brainbridge.service;

import brainbridge.dao.UserDAO;
import brainbridge.dao.UserDAOImpl;
import brainbridge.model.User;

import java.util.List;

public class UserService {

    private UserDAO userDAO = new UserDAOImpl();

    public boolean register(User user) {
        return userDAO.register(user);
    }

    public User login(String email, String password) {
        return userDAO.login(email, password);
    }

    public List<User> viewUsers() {
        return userDAO.viewUsers();
    }

    public boolean deleteUser(int userId) {
        return userDAO.deleteUser(userId);
    }
}