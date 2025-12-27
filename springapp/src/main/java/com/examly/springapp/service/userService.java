package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;

import com.examly.springapp.model.User;

public class userService {

    private List<User> users = new ArrayList<>();
    private  int idCounter = 1;

    // Add User
    public User addUser(User user) {
        user.setId(idCounter++);
        users.add(user);
        return user;
    }

    // Get All Users
    public List<User> getAllUsers() {
        return users;
    }

    // Get User by ID
    public User getUserById(int id) {
        for (User user : users) {
            if (user.getId() == id) {
                return user;
            }
        }
        return null;
    }

    // Update User
    public User updateUser(int id, User updatedUser) {
        for (User user : users) {
            if (user.getId() == id) {
                user.setFullName(updatedUser.getFullName());
                user.setEmail(updatedUser.getEmail());
                return user;
            }
        }
        return null;
    }
}
