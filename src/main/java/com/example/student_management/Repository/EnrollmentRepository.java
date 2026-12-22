
package com.example.student_management.Repository;

import com.example.student_management.Enrollment;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnrollmentRepository
        extends JpaRepository<Enrollment, Integer> {

    boolean existsByStudent_IdAndCourse_CourseId(
            Integer studentId,
            Integer courseId
    );

    List<Enrollment> findByStudent_Id(Integer studentId);

    List<Enrollment> findByCourse_CourseId(Integer courseId);

    List<Enrollment> findByCourse_Faculty_EmailIgnoreCase(
            String email
    );
}
