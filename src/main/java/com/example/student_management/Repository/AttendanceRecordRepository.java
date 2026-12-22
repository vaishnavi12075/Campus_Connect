
package com.example.student_management.Repository;

import com.example.student_management.AttendanceRecord;
import com.example.student_management.AttendanceStatus;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AttendanceRecordRepository
        extends JpaRepository<AttendanceRecord, Integer> {

    boolean existsBySession_SessionIdAndStudent_Id(
            Integer sessionId,
            Integer studentId
    );

    List<AttendanceRecord> findBySession_SessionId(
            Integer sessionId
    );

    List<AttendanceRecord> findByStudent_Id(
            Integer studentId
    );

    List<AttendanceRecord> findByStudent_IdAndSession_Course_CourseId(
            Integer studentId,
            Integer courseId
    );

    List<AttendanceRecord> findBySession_Course_CourseId(
            Integer courseId
    );

    long countByStudent_IdAndSession_Course_CourseIdAndAttendanceStatus(
            Integer studentId,
            Integer courseId,
            AttendanceStatus attendanceStatus
    );
    Optional<AttendanceRecord> findBySession_SessionIdAndStudent_Id(
            Integer sessionId,
            Integer studentId
    );
}
