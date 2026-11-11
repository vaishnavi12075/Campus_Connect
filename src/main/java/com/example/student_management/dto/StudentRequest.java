package com.example.student_management.dto;
import jakarta.validation.constraints.*;


public class StudentRequest {
    @NotBlank(message="Name is required")
    @Size(min=2,max=50,
    message="Name must be between 2 and 50 characters")
    private String name;

    @NotBlank(message="Email is required")
    @Email(message="Enter a valid email address")
    private String email;

    @NotBlank(message = "Department is required")
    private String dept;

    @NotNull(message = "Year is required")
    @Min(value=1,message="Year must be atleast 1")
    @Max(value=9,message="Year cannot exceed 9")
    private Integer year;
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email=email;

    }
    public String getDept(){
        return dept;
    }
    public void setDept(String dept){
        this.dept=dept;
    }
    public Integer getYear(){
        return year;
    }
    public void setYear(Integer year){
        this.year=year;
    }
}
