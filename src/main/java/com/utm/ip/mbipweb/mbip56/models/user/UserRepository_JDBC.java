package com.utm.ip.mbipweb.mbip56.models.user;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
@Primary
public class UserRepository_JDBC implements UserRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<UserDAO> getAllUsers() {
        String sql = "SELECT * FROM users";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(UserDAO.class));
    }

    @Override
    public UserDAO addUser(UserDAO user) {
        String sql = "INSERT INTO users (username, password, email, contact, area) VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, user.getUsername(), user.getPassword(), user.getEmail(), user.getContact(),
                user.getArea());
        return user; // or return a UserDAO with ID if you are generating it within the database
    }

    @Override
    public UserDAO getUserById(String id) {
        String sql = "SELECT * FROM users WHERE user_id = ?";
        List<UserDAO> users = jdbcTemplate.query(sql, new Object[] { id }, new BeanPropertyRowMapper<>(UserDAO.class));
        if (users != null && !users.isEmpty()) {
            return users.get(0); // Return the first user found
        }
        return null; // User not found
    }

    @Override
    public UserDAO updateUser(UserDAO user) {
        String sql = "UPDATE users SET username = ?, email = ?, password = ?, contact = ?, area = ? WHERE user_id = ?";
        jdbcTemplate.update(sql, user.getUsername(), user.getEmail(), user.getPassword(), user.getContact(),
                user.getArea(), user.getUserId());
        return user; // Assuming you want to return the updated user
    }

    @Override
    public boolean deleteUser(String id) {
        String sql = "DELETE FROM users WHERE user_id = ?";
        int rowsAffected = jdbcTemplate.update(sql, id);
        return rowsAffected > 0;
    }

    @Override
    public UserDAO findByUsername(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";
        List<UserDAO> users = jdbcTemplate.query(sql, new Object[] { username },
                new BeanPropertyRowMapper<>(UserDAO.class));
        if (users != null && !users.isEmpty()) {
            return users.get(0); // Return the first user found
        }
        return null; // User not found
    }

    @Override
    public UserDAO authenticateUser(String username, String password) {
        UserDAO user = findByUsername(username);
        if (user != null && user.getPassword().equals(password)) { // This is not secure and is for illustrative
                                                                   // purposes only.
            return user;
        }
        return null;
    }
}
