package com.ooad.registration.factory;

import com.ooad.registration.model.Admin;
import com.ooad.registration.model.Instructor;
import com.ooad.registration.model.Student;
import com.ooad.registration.model.User;

/**
 * UserFactory — Factory Method (Creational) design pattern.
 *
 * Design Pattern: FACTORY METHOD
 * Encapsulates the creation of different User subtypes (Student, Instructor, Admin).
 * The client code doesn't need to know the concrete class being instantiated —
 * it simply passes a role string and receives the appropriate User subtype.
 *
 * Design Principle: OCP (Open/Closed Principle)
 * New user types can be added by extending User and adding a new case here,
 * without modifying the existing subtypes.
 *
 * Design Principle: SRP (Single Responsibility)
 * Object creation logic is separated from business logic.
 */
public class UserFactory {

    /**
     * Creates a User instance based on the given role.
     *
     * @param role     The user role: "STUDENT", "INSTRUCTOR", or "ADMIN"
     * @param name     The user's full name
     * @param email    The user's email address
     * @param password The user's password
     * @return A concrete User subtype instance
     * @throws IllegalArgumentException if the role is unknown
     */
    public static User createUser(String role, String name, String email, String password) {
        switch (role.toUpperCase()) {
            case "STUDENT":
                return new Student(name, email, password);
            case "INSTRUCTOR":
                return new Instructor(name, email, password);
            case "ADMIN":
                return new Admin(name, email, password);
            default:
                throw new IllegalArgumentException("Unknown user role: " + role);
        }
    }
}
