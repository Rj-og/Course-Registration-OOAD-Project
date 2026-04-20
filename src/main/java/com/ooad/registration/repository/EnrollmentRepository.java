package com.ooad.registration.repository;

import com.ooad.registration.model.Course;
import com.ooad.registration.model.Enrollment;
import com.ooad.registration.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Enrollment entity.
 * Tracks the enrollment relationship between students and courses.
 */
@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    List<Enrollment> findByStudent(Student student);

    List<Enrollment> findByStudentAndStatus(Student student, String status);

    Optional<Enrollment> findByStudentAndCourse(Student student, Course course);

    boolean existsByStudentAndCourseAndStatus(Student student, Course course, String status);
}
