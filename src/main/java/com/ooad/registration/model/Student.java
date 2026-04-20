package com.ooad.registration.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Student entity — extends User.
 * Students can enroll in and drop courses.
 *
 * Design Principle: LSP — Student is substitutable for User.
 */
@Entity
@DiscriminatorValue("STUDENT")
public class Student extends User {

    private String department;

    @ManyToMany
    @JoinTable(
        name = "student_courses",
        joinColumns = @JoinColumn(name = "student_id"),
        inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private List<Course> enrolledCourses = new ArrayList<>();

    // --- Constructors ---

    public Student() {}

    public Student(String name, String email, String password) {
        super(name, email, password);
    }

    // --- Getters & Setters ---

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public List<Course> getEnrolledCourses() { return enrolledCourses; }
    public void setEnrolledCourses(List<Course> enrolledCourses) { this.enrolledCourses = enrolledCourses; }

    public void enrollInCourse(Course course) {
        enrolledCourses.add(course);
    }

    public void dropCourse(Course course) {
        enrolledCourses.remove(course);
    }

    @Override
    public String getRole() {
        return "STUDENT";
    }
}
