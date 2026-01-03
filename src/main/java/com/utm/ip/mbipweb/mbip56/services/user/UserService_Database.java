package com.utm.ip.mbipweb.mbip56.services.user;

import com.utm.ip.mbipweb.mbip56.models.user.User;
import com.utm.ip.mbipweb.mbip56.models.user.UserDAO;
import com.utm.ip.mbipweb.mbip56.models.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

//@Service
public class UserService_Database implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<User> getAllUsers() {
        return userRepository.getAllUsers().stream().map(User::new).collect(Collectors.toList());
    }

    @Override
    public User getUserById(String id) {
        UserDAO userDAO = userRepository.getUserById(id);
        if (userDAO != null) {
            return new User(userDAO);
        }
        return null;
    }

    @Override
    public User updateUser(User user) {
        UserDAO userDAO = user.toDAO();
        UserDAO updatedUserDAO = userRepository.updateUser(userDAO);
        if (updatedUserDAO != null) {
            return new User(updatedUserDAO);
        }
        return null;
    }

    @Override
    public boolean deleteUser(String id) {
        return userRepository.deleteUser(id);
    }

    @Override
    public User addUser(User user) {
        UserDAO userDAO = user.toDAO();
        userRepository.addUser(userDAO);
        return user;
    }

    @Override
    public User authenticateUser(String username, String password) {
        UserDAO userDAO = userRepository.findByUsername(username);
        if (userDAO != null && userDAO.getPassword().equals(password)) {
            return new User(userDAO);
        }
        return null;
    }

    // ... other methods implemented from UserService ...
}


