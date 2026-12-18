package com.example.student_management.Controller;
//accepts loginrequest dto--all the details entered in the loginrequest dto file
import com.example.student_management.Service.AuthService;
import com.example.student_management.dto.LoginRequest;
import com.example.student_management.dto.AuthResponse;
import com.example.student_management.Service.AuthService;


import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/auth")


public class AuthController {
    private final AuthService authService;
    public AuthController(AuthService authService) {
        this.authService = authService;
    }
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody LoginRequest request) {
        AuthResponse response=authService.login(request);

        return ResponseEntity.ok(response);
    }




}
