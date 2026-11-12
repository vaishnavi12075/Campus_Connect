package com.example.student_management;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import java.time.LocalDate;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
@Entity
@Table(name="students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    @Column(nullable= false,unique=true)
    private String email;

    @Column(nullable=false)
    private String department;

    @Column (nullable=false)
    private Integer year;

    @Column(name="first_name")
    private String firstName;

    @Column(name="last_name")
    private String lastName;

    @Column(name="phone_number")
    private String phoneNumber;

    @Column(name="date_of_birth")
    private LocalDate dateOfBirth;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private String address;

    @Column(name="enrollment_date")
    private LocalDate enrollmentDate;

    @Enumerated(EnumType.STRING)
    @Column(name="student_status")
    private StudentStatus studentStatus;





    public Student(){

    }
    public Integer getId(){
        return id;
    }
    public void setId(Integer id){
        this.id=id;
    }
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
        return department;
    }
    public void setDept(String department){
        this.department=department;
    }
    public Integer getYear(){
        return year;
    }
    public void setYear(Integer year){
        this.year=year;
    }
    public String getFirstName(){ return firstName; }
    public void setFirstName(String firstName){ this.firstName=firstName; }
    public String getLastName(){ return lastName; }
    public void setLastName(String lastName) { this.lastName=lastName; }
    public String getPhoneNumber(){ return phoneNumber; }
    public void setPhoneNumber(String phoneNumber){ this.phoneNumber=phoneNumber; }
    public LocalDate getDateOfBirth(){ return dateOfBirth;}
    public void setDateOfBirth(LocalDate dateOfBirth){ this.dateOfBirth=dateOfBirth;}
    public Gender getGender(){ return gender;}
    public void setGender(Gender gender){ this.gender=gender;}
    public String getAddress(){return address;}
    public void setAddress(String address){ this.address=address; }
    public LocalDate getEnrollmentDate(){ return enrollmentDate;}
    public void setEnrollmentDate(LocalDate enrollmentDate){ this.enrollmentDate=enrollmentDate; }
    public StudentStatus getStudentStatus(){ return studentStatus;}
    public void setStudentStatus(StudentStatus studentStatus){ this.studentStatus=studentStatus; }


}
