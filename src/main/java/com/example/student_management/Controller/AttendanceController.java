
package com.example.student_management.Controller;

import com.example.student_management.Service.AttendanceService;

import com.example.student_management.dto.*;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(
            AttendanceService attendanceService) {

        this.attendanceService = attendanceService;
    }

    // -----------------------------------------
    // 1. CREATE ATTENDANCE SESSION
    // FACULTY ONLY
    // -----------------------------------------

    @PostMapping("/attendance/sessions")
    @PreAuthorize("hasRole('FACULTY')")
    public ResponseEntity<AttendanceSessionResponse> createSession(
            @Valid @RequestBody AttendanceSessionRequest request,
            Authentication authentication) {

        AttendanceSessionResponse response =
                attendanceService.createSession(
                        request,
                        authentication
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // -----------------------------------------
    // 2. GET ATTENDANCE SESSION
    // ADMIN / FACULTY
    // -----------------------------------------

    @GetMapping("/attendance/sessions/{sessionId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FACULTY')")
    public ResponseEntity<AttendanceSessionResponse> getSession(
            @PathVariable Integer sessionId,
            Authentication authentication) {

        AttendanceSessionResponse response =
                attendanceService.getSession(
                        sessionId,
                        authentication
                );

        return ResponseEntity.ok(response);
    }

    // -----------------------------------------
    // 3. MARK ATTENDANCE
    // FACULTY ONLY
    // -----------------------------------------

    @PostMapping("/attendance/sessions/{sessionId}/records")
    @PreAuthorize("hasRole('FACULTY')")
    public ResponseEntity<List<AttendanceRecordResponse>> markAttendance(
            @PathVariable Integer sessionId,
            @Valid @RequestBody AttendanceBatchRequest request,
            Authentication authentication) {

        List<AttendanceRecordResponse> records =
                attendanceService.markAttendance(
                        sessionId,
                        request,
                        authentication
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(records);
    }

    // -----------------------------------------
    // 4. UPDATE ATTENDANCE
    // FACULTY ONLY
    // -----------------------------------------

    @PutMapping(
            "/attendance/sessions/{sessionId}/records/{studentId}"
    )
    @PreAuthorize("hasRole('FACULTY')")
    public ResponseEntity<AttendanceRecordResponse> updateAttendance(
            @PathVariable Integer sessionId,
            @PathVariable Integer studentId,
            @Valid @RequestBody AttendanceStatusUpdateRequest request,
            Authentication authentication) {

        AttendanceRecordResponse response =
                attendanceService.updateAttendance(
                        sessionId,
                        studentId,
                        request,
                        authentication
                );

        return ResponseEntity.ok(response);
    }

    // -----------------------------------------
    // 5. GET COURSE ATTENDANCE
    // ADMIN / ASSIGNED FACULTY
    // -----------------------------------------

    @GetMapping("/courses/{courseId}/attendance")
    @PreAuthorize("hasAnyRole('ADMIN', 'FACULTY')")
    public ResponseEntity<List<AttendanceRecordResponse>>
    getCourseAttendance(
            @PathVariable Integer courseId,
            Authentication authentication) {

        List<AttendanceRecordResponse> records =
                attendanceService.getCourseAttendance(
                        courseId,
                        authentication
                );

        return ResponseEntity.ok(records);
    }

    // -----------------------------------------
    // 6. GET OWN ATTENDANCE
    // STUDENT ONLY
    // -----------------------------------------

    @GetMapping("/students/me/attendance")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<List<AttendanceRecordResponse>>
    getMyAttendance(Authentication authentication) {

        List<AttendanceRecordResponse> records =
                attendanceService.getMyAttendance(authentication);

        return ResponseEntity.ok(records);
    }

    // -----------------------------------------
    // 7. GET OWN ATTENDANCE SUMMARY
    // STUDENT ONLY
    // -----------------------------------------

    @GetMapping("/students/me/attendance/summary")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<List<AttendanceSummaryResponse>>
    getMyAttendanceSummary(Authentication authentication) {

        List<AttendanceSummaryResponse> summaries =
                attendanceService.getMyAttendanceSummary(
                        authentication
                );

        return ResponseEntity.ok(summaries);
    }
}
