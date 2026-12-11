package com.example.student_management.dto;
import jakarta.validation.constraints.*;
import com.example.student_management.Gender;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class StudentRequest {
    @NotBlank(message="first Name is required")
    @Size(min=2,max=50,
    message="firstName must be between 2 and 50 characters")
    private String firstName;

    @NotBlank(message="Last Name is required")
    @Size(min=2,max=50,
            message="Last Name must be between 2 and 50 characters")
    private String lastName;


    @NotBlank(message="Email is required")
    @Email(message="Enter a valid email address")
    private String email;

    @NotBlank(message="phone number is required")
    @Pattern(regexp="^[+]?[0-9]{10,15}$", message="enter a valid phone number")
    private String phoneNumber;

    @NotNull(message = "Department ID is required")
    private Integer departmentId;

    @Past(message = "Date of birth must be in the past")
    private LocalDate dateOfBirth;

    private Gender gender;

    @Size(max = 500,
            message = "Address cannot exceed 500 characters")
    private String address;

    @NotNull(message = "Year is required")
    @Min(value=1,message="Year must be atleast 1")
    @Max(value=9,message="Year cannot exceed 9")
    private Integer year;

    public String getFirstName(){
        return firstName;
    }
    public void setFirstName(String firstName){
        this.firstName=firstName;
    }
    public String getLastName(){
        return lastName;
    }
    public void setLastName(String lastName){
        this.lastName=lastName;
    }


    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email=email;

    }
    public Integer getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Integer departmentId) {
        this.departmentId = departmentId;
    }
    public Integer getYear(){
        return year;
    }
    public void setYear(Integer year){
        this.year=year;
    }
    public String getPhoneNumber(){ return phoneNumber; }
    public void setPhoneNumber(String phoneNumber){ this.phoneNumber=phoneNumber; }
    public LocalDate getDateOfBirth(){ return dateOfBirth;}
    public void setDateOfBirth(LocalDate dateOfBirth){ this.dateOfBirth=dateOfBirth;}
    public Gender getGender(){ return gender;}
    public void setGender(Gender gender){ this.gender=gender;}
    public String getAddress(){return address;}
    public void setAddress(String address){ this.address=address; }
}
