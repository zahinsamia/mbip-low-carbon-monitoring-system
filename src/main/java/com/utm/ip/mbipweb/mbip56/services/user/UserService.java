package com.utm.ip.mbipweb.mbip56.services.user;

import com.utm.ip.mbipweb.mbip56.models.user.User;

import java.util.List;

public interface UserService {
    List<User> getAllUsers();
    User addUser(User user);
    User getUserById(String id);
    User updateUser(User user);
    boolean deleteUser(String id);
    User authenticateUser(String username, String password);
}






