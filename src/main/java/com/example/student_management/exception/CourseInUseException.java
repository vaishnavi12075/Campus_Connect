package com.example.student_management.exception;

public class CourseInUseException extends RuntimeException{
    public CourseInUseException(String message){
        super(message);

    }
}
