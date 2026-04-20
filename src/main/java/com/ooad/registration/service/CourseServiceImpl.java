package com.ooad.registration.service;

import com.ooad.registration.model.Course;
import com.ooad.registration.model.CourseStatus;
import com.ooad.registration.model.Instructor;
import com.ooad.registration.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * Implementation of CourseService.
 *
 * Design Principle: SRP — Only handles course-related business logic.
 */
@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public Course createCourse(Instructor instructor, String title, String description, int capacity) {
        Course course = new Course(title, description, capacity, instructor);
        course.setStatus(CourseStatus.PENDING_APPROVAL);
        return courseRepository.save(course);
    }

    @Override
    public String approveCourse(Long courseId) {
        Optional<Course> opt = courseRepository.findById(courseId);
        if (opt.isEmpty()) return "Course not found";

        Course course = opt.get();
        course.setStatus(CourseStatus.OPEN);
        courseRepository.save(course);
        return "Course approved and opened for enrollment";
    }

    @Override
    public String rejectCourse(Long courseId) {
        Optional<Course> opt = courseRepository.findById(courseId);
        if (opt.isEmpty()) return "Course not found";

        Course course = opt.get();
        course.setStatus(CourseStatus.CLOSED);
        courseRepository.save(course);
        return "Course rejected";
    }

    @Override
    public List<Course> findAvailableCourses() {
        return courseRepository.findByStatusIn(
            Arrays.asList(CourseStatus.OPEN, CourseStatus.APPROVED)
        );
    }

    @Override
    public List<Course> searchCourses(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return findAvailableCourses();
        }
        return courseRepository.findByTitleContainingIgnoreCase(keyword.trim());
    }

    @Override
    public List<Course> findByStatus(CourseStatus status) {
        return courseRepository.findByStatus(status);
    }

    @Override
    public List<Course> findByInstructor(Instructor instructor) {
        return courseRepository.findByInstructor(instructor);
    }

    @Override
    public Optional<Course> findById(Long id) {
        return courseRepository.findById(id);
    }

    @Override
    public List<Course> findAll() {
        return courseRepository.findAll();
    }
}
