package com.example.student_management.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
//this represents the information submitted by the user during login time
public class LoginRequest {
    @NotBlank(message="email is required")
    @Email(message="enter a valid email")
    private String email;

    @NotBlank(message="Password is required")

    private String password;

    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email=email;
    }
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


}
