
package com.example.student_management.Controller;

import com.example.student_management.Service.CourseService;

import com.example.student_management.dto.CourseRequest;
import com.example.student_management.dto.CourseResponse;
import com.example.student_management.dto.CourseUpdateRequest;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.security.core.Authentication;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CourseController {

    private final CourseService courseService;

    // Constructor injection
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // CREATE COURSE
    @PostMapping("/courses")
    public ResponseEntity<CourseResponse> createCourse(
            @Valid @RequestBody CourseRequest request) {

        CourseResponse response =
                courseService.createCourse(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // GET ALL COURSES
    @GetMapping("/courses")
    public ResponseEntity<List<CourseResponse>> getAllCourses() {

        List<CourseResponse> courses =
                courseService.getAllCourses();

        return ResponseEntity.ok(courses);
    }

    // GET COURSE BY ID
    @GetMapping("/courses/{id}")
    public ResponseEntity<CourseResponse> getCourseById(
            @PathVariable Integer id) {

        CourseResponse response =
                courseService.getCourseById(id);

        return ResponseEntity.ok(response);
    }

    // UPDATE COURSE
    @PutMapping("/courses/{id}")
    public ResponseEntity<CourseResponse> updateCourse(
            @PathVariable Integer id,
            @Valid @RequestBody CourseUpdateRequest request) {

        CourseResponse response =
                courseService.updateCourse(id, request);

        return ResponseEntity.ok(response);
    }

    // DELETE COURSE
    @DeleteMapping("/courses/{id}")
    public ResponseEntity<Void> deleteCourse(
            @PathVariable Integer id) {

        courseService.deleteCourse(id);

        return ResponseEntity.noContent().build();
    }

    // GET COURSES BY DEPARTMENT
    @GetMapping("/departments/{departmentId}/courses")
    public ResponseEntity<List<CourseResponse>> getCoursesByDepartment(
            @PathVariable Integer departmentId) {

        List<CourseResponse> courses =
                courseService.getCoursesByDepartment(departmentId);

        return ResponseEntity.ok(courses);
    }

    // GET COURSES ASSIGNED TO AUTHENTICATED FACULTY
    @GetMapping("/faculty/me/courses")
    public ResponseEntity<List<CourseResponse>> getMyCourses(
            Authentication authentication) {

        String email = authentication.getName();

        List<CourseResponse> courses =
                courseService.getCoursesForFaculty(email);

        return ResponseEntity.ok(courses);
    }
}
