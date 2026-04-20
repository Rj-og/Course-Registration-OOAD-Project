package com.ooad.registration.model;

import jakarta.persistence.*;

/**
 * Admin entity — extends User.
 * Admins approve or reject courses created by instructors.
 *
 * Design Principle: LSP — Admin is substitutable for User.
 */
@Entity
@DiscriminatorValue("ADMIN")
public class Admin extends User {

    private String roleLevel;

    // --- Constructors ---

    public Admin() {}

    public Admin(String name, String email, String password) {
        super(name, email, password);
    }

    // --- Getters & Setters ---

    public String getRoleLevel() { return roleLevel; }
    public void setRoleLevel(String roleLevel) { this.roleLevel = roleLevel; }

    @Override
    public String getRole() {
        return "ADMIN";
    }
}
