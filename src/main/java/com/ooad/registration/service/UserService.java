package com.ooad.registration.service;

import com.ooad.registration.model.User;

import java.util.Optional;

/**
 * Service interface for User operations.
 *
 * Design Principle: DIP (Dependency Inversion)
 * Controllers depend on this interface, not the concrete implementation.
 * This allows swapping implementations without changing controller code.
 */
public interface UserService {

    User register(String name, String email, String password, String role);

    Optional<User> login(String email, String password);

    Optional<User> findById(Long id);

    boolean emailExists(String email);
}
