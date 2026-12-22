
package com.example.student_management.exception;

public class EnrollmentNotFoundException
        extends RuntimeException {

    public EnrollmentNotFoundException(String message) {
        super(message);
    }
}
