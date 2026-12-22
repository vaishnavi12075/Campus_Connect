
package com.example.student_management.Repository;

import com.example.student_management.AttendanceSession;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface AttendanceSessionRepository
        extends JpaRepository<AttendanceSession, Integer> {

    boolean existsByCourse_CourseIdAndClassDate(
            Integer courseId,
            LocalDate classDate
    );

    List<AttendanceSession> findByCourse_CourseId(
            Integer courseId
    );

    List<AttendanceSession> findByFaculty_EmailIgnoreCase(
            String email
    );

    List<AttendanceSession> findByCourse_CourseIdAndFaculty_EmailIgnoreCase(
            Integer courseId,
            String email
    );
}
