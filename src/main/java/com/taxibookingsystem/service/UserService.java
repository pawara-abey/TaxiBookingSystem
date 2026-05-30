package com.taxibookingsystem.service;

import com.taxibookingsystem.model.User;
import com.taxibookingsystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // CREATE
    public void createUser(User user) {
        userRepository.save(user);
    }

    // READ all
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // READ by ID
    public User getUserById(String userId) {
        return userRepository.findById(userId).orElse(null);
    }

    // Login check
    public User findByUsernameAndPassword(String username, String password) {
        return userRepository.findByUsernameAndPassword(username, password).orElse(null);
    }

    // UPDATE
    public void updateUser(String userId, String email, String role) {
        User user = getUserById(userId);
        if (user != null) {
            user.setEmail(email);
            user.setRole(role);
            userRepository.save(user);
        }
    }

    // DELETE
    public void deleteUser(String userId) {
        userRepository.deleteById(userId);
    }
}
