package com.example.student_management.Controller;

import com.example.student_management.Service.StudentAccountService;
import com.example.student_management.dto.StudentAccountRequest;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/users")
public class AdminUserController {

    private final StudentAccountService studentAccountService;

    public AdminUserController(
            StudentAccountService studentAccountService) {

        this.studentAccountService = studentAccountService;
    }

    @PostMapping("/students/{studentId}")
    public ResponseEntity<String> createStudentAccount(
            @PathVariable Integer studentId,
            @Valid @RequestBody StudentAccountRequest request) {

        studentAccountService.createStudentAccount(
                studentId,
                request
        );

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Student account created successfully");
    }
}