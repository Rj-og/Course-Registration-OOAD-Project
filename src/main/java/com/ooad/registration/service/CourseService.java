package com.ooad.registration.service;

import com.ooad.registration.model.Course;
import com.ooad.registration.model.CourseStatus;
import com.ooad.registration.model.Instructor;

import java.util.List;
import java.util.Optional;

/**
 * Service interface for Course operations.
 *
 * Design Principle: DIP — Controllers depend on this abstraction.
 */
public interface CourseService {

    Course createCourse(Instructor instructor, String title, String description, int capacity);

    String approveCourse(Long courseId);

    String rejectCourse(Long courseId);

    List<Course> findAvailableCourses();

    List<Course> searchCourses(String keyword);

    List<Course> findByStatus(CourseStatus status);

    List<Course> findByInstructor(Instructor instructor);

    Optional<Course> findById(Long id);

    List<Course> findAll();
}
