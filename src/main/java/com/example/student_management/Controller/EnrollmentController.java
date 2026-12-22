
package com.example.student_management.Controller;

import com.example.student_management.Service.EnrollmentService;

import com.example.student_management.dto.EnrollmentRequest;
import com.example.student_management.dto.EnrollmentResponse;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(
            EnrollmentService enrollmentService) {

        this.enrollmentService = enrollmentService;
    }

    // CREATE ENROLLMENT
    @PostMapping("/enrollments")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<EnrollmentResponse> createEnrollment(
            @Valid @RequestBody EnrollmentRequest request) {

        EnrollmentResponse response =
                enrollmentService.createEnrollment(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // GET ALL ENROLLMENTS
    @GetMapping("/enrollments")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<EnrollmentResponse>> getAllEnrollments() {

        List<EnrollmentResponse> enrollments =
                enrollmentService.getAllEnrollments();

        return ResponseEntity.ok(enrollments);
    }

    // GET OWN ENROLLMENTS
    @GetMapping("/students/me/courses")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<List<EnrollmentResponse>> getMyEnrollments(
            Authentication authentication) {

        List<EnrollmentResponse> enrollments =
                enrollmentService.getMyEnrollments(authentication);

        return ResponseEntity.ok(enrollments);
    }

    // GET ENROLLMENTS OF A PARTICULAR STUDENT
    @GetMapping("/students/{studentId}/courses")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<EnrollmentResponse>> getStudentEnrollments(
            @PathVariable Integer studentId) {

        List<EnrollmentResponse> enrollments =
                enrollmentService.getStudentEnrollments(studentId);

        return ResponseEntity.ok(enrollments);
    }

    // GET STUDENTS ENROLLED IN A COURSE
    @GetMapping("/courses/{courseId}/students")
    @PreAuthorize("hasAnyRole('ADMIN', 'FACULTY')")
    public ResponseEntity<List<EnrollmentResponse>> getCourseEnrollments(
            @PathVariable Integer courseId,
            Authentication authentication) {

        List<EnrollmentResponse> enrollments =
                enrollmentService.getCourseEnrollments(
                        courseId,
                        authentication
                );

        return ResponseEntity.ok(enrollments);
    }

    // DELETE ENROLLMENT
    @DeleteMapping("/enrollments/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteEnrollment(
            @PathVariable Integer id) {

        enrollmentService.deleteEnrollment(id);

        return ResponseEntity.noContent().build();
    }
}

