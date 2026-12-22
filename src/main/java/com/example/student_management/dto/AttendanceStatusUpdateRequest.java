
package com.example.student_management.dto;

import com.example.student_management.AttendanceStatus;

import jakarta.validation.constraints.NotNull;

public class AttendanceStatusUpdateRequest {

    @NotNull(message = "Attendance status is required")
    private AttendanceStatus attendanceStatus;

    public AttendanceStatus getAttendanceStatus() {
        return attendanceStatus;
    }

    public void setAttendanceStatus(
            AttendanceStatus attendanceStatus) {

        this.attendanceStatus = attendanceStatus;
    }
}
