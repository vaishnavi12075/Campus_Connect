package com.example.student_management.exception;

public class DuplicateDepartmentCodeException extends RuntimeException {
    public DuplicateDepartmentCodeException(String message){
        super(message);
    }
}
