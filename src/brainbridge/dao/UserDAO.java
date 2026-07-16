package brainbridge.dao;

import brainbridge.model.User;

import java.util.List;

public interface UserDAO {

    boolean register(User user);

    User login(String email, String password);

    List<User> viewUsers();

    boolean deleteUser(int userId);

}