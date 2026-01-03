package com.utm.ip.mbipweb.mbip56.models.user;

import java.io.Serializable;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;
// public class User {

    private int user_id;
    private String username;
    private String email; // Added email field
    //private String password;
    private transient String password;
    private boolean role;
    private String contact; // New field for contact number
    private String area;    // New field for area

    // Default constructor
    public User() {
    }

    // Parameterized constructor
    public User(int user_id, String username, String email, String password, boolean role, String contact, String area) {
        this.user_id = user_id;
        this.username = username;
        this.email = email; // Set email
        this.password = password;
        this.role = role;
        this.contact = contact;
        this.area = area;
    }

    // Getters and setters for all fields
    public int getUserId() {
        return user_id;
    }

    public void setUserId(int user_id) {
        this.user_id = user_id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean getRole() {
        return role;
    }

    public void setRole(boolean role) {
        this.role = role;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    // Additional method to initialize from UserDAO
    public void fromDAO(final UserDAO dao) {
        this.user_id = dao.getUserId();
        this.username = dao.getUsername();
        this.email = dao.getEmail(); // Make sure to include this line
        this.password = dao.getPassword();
        this.role = dao.isRole();
        this.contact = dao.getContact();
        this.area = dao.getArea();
    }
    public UserDAO toDAO(){
        UserDAO dao = new UserDAO();
        dao.setUserId(this.user_id);
        dao.setUsername(this.username);
        dao.setPassword(this.password);
        dao.setEmail(this.email);
        dao.setArea(this.area);
        dao.setContact(this.contact);
        dao.setRole(this.role);
        return dao;
    }


    // Constructor that accepts UserDAO
    public User(final UserDAO dao) {
        this.fromDAO(dao);
    }

    @Override
    public String toString() {
        return "User{" +
                "user_id='" + user_id + '\'' +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' + // Include email in toString
                ", password='" + password + '\'' +
                ", role='" + role + '\'' +
                ", contact='" + contact + '\'' +
                ", area='" + area + '\'' +
                '}';
    }
}
