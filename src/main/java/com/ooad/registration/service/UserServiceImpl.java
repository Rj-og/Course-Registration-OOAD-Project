package com.ooad.registration.service;

import com.ooad.registration.factory.UserFactory;
import com.ooad.registration.model.User;
import com.ooad.registration.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Implementation of UserService.
 * Uses UserFactory (Factory pattern) for creating user instances.
 *
 * Design Principle: SRP — Only handles user-related business logic.
 */
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    // Constructor injection (DIP — depends on UserRepository interface)
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User register(String name, String email, String password, String role) {
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email already registered: " + email);
        }

        // Factory Pattern: delegate object creation to UserFactory
        User user = UserFactory.createUser(role, name, email, password);
        return userRepository.save(user);
    }

    @Override
    public Optional<User> login(String email, String password) {
        return userRepository.findByEmailAndPassword(email, password);
    }

    @Override
    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }
}
