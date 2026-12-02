package com.example.student_management.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class DepartmentRequest {
    @NotBlank(message="Department name is required")
    @Size(min=2,max=100,message="department name must be between 2 and 100 characters")
    private String name;
    @NotBlank(message = "Department code is required")
    @Size(min = 2, max = 10,
            message = "Department code must be between 2 and 10 characters")
    private String code;

    @Size(max = 500,
            message = "Description cannot exceed 500 characters")
    private String description;
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }



}
