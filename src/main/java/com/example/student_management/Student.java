package com.example.student_management;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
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

    public Student(){

    }
    public Student(Integer id,String name,String email,String department,Integer year){
        this.id=id;
        this.name=name;
        this.email=email;
        this.department=department;
        this.year=year;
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



}
