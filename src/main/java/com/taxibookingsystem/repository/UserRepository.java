package com.taxibookingsystem.repository;

import com.taxibookingsystem.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
    // Login ලෙස username + password check
    Optional<User> findByUsernameAndPassword(String username, String password);
    // Username unique check
    boolean existsByUsername(String username);
}
