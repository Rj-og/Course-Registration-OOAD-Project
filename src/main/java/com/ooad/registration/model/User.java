package com.ooad.registration.model;

import jakarta.persistence.*;

/**
 * Abstract base class for all user types (Student, Instructor, Admin).
 *
 * Design Principle: LSP (Liskov Substitution Principle) — All subtypes
 * (Student, Instructor, Admin) can be used wherever User is expected.
 *
 * Design Principle: SRP (Single Responsibility) — User only holds
 * common identity attributes; role-specific behavior is in subclasses.
 *
 * Uses JPA Single Table Inheritance so all user types share one DB table
 * with a discriminator column.
 */
@Entity
@Table(name = "users")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "user_type", discriminatorType = DiscriminatorType.STRING)
public abstract class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    // --- Constructors ---

    public User() {}

    public User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    // --- Getters & Setters ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    /**
     * Returns the role type string for this user.
     * Subclasses define their own discriminator value.
     */
    public abstract String getRole();
}
