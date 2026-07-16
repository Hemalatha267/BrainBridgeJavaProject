package brainbridge.dao;

import brainbridge.model.User;
import brainbridge.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAOImpl implements UserDAO {

    @Override
    public boolean register(User user) {

        String sql = "INSERT INTO users(name,email,password,roll_no,department,semester,role) VALUES(?,?,?,?,?,?,?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getRollNo());
            ps.setString(5, user.getDepartment());
            ps.setInt(6, user.getSemester());
            ps.setString(7, user.getRole());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {

            if (e.getMessage().contains("Duplicate entry")) {
                System.out.println("Email already exists!");
            } else {
                e.printStackTrace();
            }
        }

        return false;
    }


    @Override
    public User login(String email, String password) {

        System.out.println("Email Entered : " + email);
        System.out.println("Password Entered : " + password);

        String sql = "SELECT * FROM users WHERE email=? AND password=?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, email.trim());
            ps.setString(2, password.trim());

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("User Found : " + rs.getString("email"));

                User user = new User();

                user.setUserId(rs.getInt("user_id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                user.setRollNo(rs.getString("roll_no"));
                user.setDepartment(rs.getString("department"));
                user.setSemester(rs.getInt("semester"));
                user.setRole(rs.getString("role"));

                return user;
            }

            System.out.println("No user found!");

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<User> viewUsers() {
        return List.of();
    }

    @Override
    public boolean deleteUser(int userId) {
        return false;
    }
}