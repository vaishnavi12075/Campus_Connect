
package com.example.student_management.dto;

import com.example.student_management.AttendanceStatus;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class AttendanceMarkRequest {

    @NotNull(message = "Student ID is required")
    @Positive(message = "Student ID must be positive")
    private Integer studentId;

    @NotNull(message = "Attendance status is required")
    private AttendanceStatus attendanceStatus;

    public Integer getStudentId() {
        return studentId;
    }

    public void setStudentId(Integer studentId) {
        this.studentId = studentId;
    }

    public AttendanceStatus getAttendanceStatus() {
        return attendanceStatus;
    }

    public void setAttendanceStatus(
            AttendanceStatus attendanceStatus) {

        this.attendanceStatus = attendanceStatus;
    }
}
