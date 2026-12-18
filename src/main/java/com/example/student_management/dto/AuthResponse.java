package com.example.student_management.dto;
//this dto represnts the response sent to the frontend after successful login
public class AuthResponse {
    private String token;
    private String email;
    private String role;
    private String tokenType;
    public AuthResponse(){

    }
    public AuthResponse(String token,String email,String role){
        this.token=token;
        this.email=email;
        this.role=role;
        this.tokenType="Bearer";

    }
    public String getToken() {
        return token;
    }
    public void setToken(String token){
        this.token=token;
    }


    public String getEmail() {
        return email;
    }
    public void setEmail(String email){
        this.email=email;
    }

    public String getRole() {
        return role;
    }
    public void setRole(String role){
        this.role=role;
    }

    public String getTokenType() {
        return tokenType;
    }
    public void setTokenType(String tokenType){
        this.tokenType=tokenType;
    }
}
