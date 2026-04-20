package com.ooad.registration.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Course entity — represents an academic course in the system.
 * Courses have a lifecycle managed by CourseStatus (State diagram concept).
 */
@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 500)
    private String description;

    private int capacity;

    private int enrolledCount = 0;

    @Enumerated(EnumType.STRING)
    private CourseStatus status = CourseStatus.CREATED;

    @ManyToOne
    @JoinColumn(name = "instructor_id")
    private Instructor instructor;

    @ManyToMany(mappedBy = "enrolledCourses")
    private List<Student> students = new ArrayList<>();

    // --- Constructors ---

    public Course() {}

    public Course(String title, String description, int capacity, Instructor instructor) {
        this.title = title;
        this.description = description;
        this.capacity = capacity;
        this.instructor = instructor;
        this.status = CourseStatus.PENDING_APPROVAL;
    }

    // --- Business Logic ---

    public boolean isAvailable() {
        return (status == CourseStatus.OPEN || status == CourseStatus.APPROVED)
                && enrolledCount < capacity;
    }

    public void incrementEnrolledCount() {
        enrolledCount++;
        if (enrolledCount >= capacity) {
            status = CourseStatus.FULL;
        }
    }

    public void decrementEnrolledCount() {
        if (enrolledCount > 0) {
            enrolledCount--;
            if (status == CourseStatus.FULL) {
                status = CourseStatus.OPEN;
            }
        }
    }

    // --- Getters & Setters ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public int getEnrolledCount() { return enrolledCount; }
    public void setEnrolledCount(int enrolledCount) { this.enrolledCount = enrolledCount; }

    public CourseStatus getStatus() { return status; }
    public void setStatus(CourseStatus status) { this.status = status; }

    public Instructor getInstructor() { return instructor; }
    public void setInstructor(Instructor instructor) { this.instructor = instructor; }

    public List<Student> getStudents() { return students; }
    public void setStudents(List<Student> students) { this.students = students; }

    @Override
    public String toString() {
        return title;
    }
}
