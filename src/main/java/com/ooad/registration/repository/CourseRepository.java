package com.ooad.registration.repository;

import com.ooad.registration.model.Course;
import com.ooad.registration.model.CourseStatus;
import com.ooad.registration.model.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for Course entity.
 * Provides query methods for course lookup by status, title, and instructor.
 */
@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findByStatus(CourseStatus status);

    List<Course> findByStatusIn(List<CourseStatus> statuses);

    List<Course> findByTitleContainingIgnoreCase(String keyword);

    List<Course> findByInstructor(Instructor instructor);
}
