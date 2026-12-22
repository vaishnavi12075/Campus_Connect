
package com.example.student_management.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public class AttendanceBatchRequest {

    @NotEmpty(message = "Attendance records cannot be empty")
    @Valid
    private List<AttendanceMarkRequest> attendanceRecords;

    public List<AttendanceMarkRequest> getAttendanceRecords() {
        return attendanceRecords;
    }

    public void setAttendanceRecords(
            List<AttendanceMarkRequest> attendanceRecords) {

        this.attendanceRecords = attendanceRecords;
    }
}
