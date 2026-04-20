package com.ooad.registration.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Instructor entity — extends User.
 * Instructors can create courses and view enrolled students.
 *
 * Design Principle: LSP — Instructor is substitutable for User.
 */
@Entity
@DiscriminatorValue("INSTRUCTOR")
public class Instructor extends User {

    private String specialization;

    @OneToMany(mappedBy = "instructor", cascade = CascadeType.ALL)
    private List<Course> createdCourses = new ArrayList<>();

    // --- Constructors ---

    public Instructor() {}

    public Instructor(String name, String email, String password) {
        super(name, email, password);
    }

    // --- Getters & Setters ---

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public List<Course> getCreatedCourses() { return createdCourses; }
    public void setCreatedCourses(List<Course> createdCourses) { this.createdCourses = createdCourses; }

    @Override
    public String getRole() {
        return "INSTRUCTOR";
    }
}
