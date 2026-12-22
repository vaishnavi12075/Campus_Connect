
package com.example.student_management.exception;

public class EnrollmentAlreadyExistsException
        extends RuntimeException {

    public EnrollmentAlreadyExistsException(String message) {
        super(message);
    }
}
