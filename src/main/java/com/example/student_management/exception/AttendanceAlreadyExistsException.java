
package com.example.student_management.exception;

public class AttendanceAlreadyExistsException
        extends RuntimeException {

    public AttendanceAlreadyExistsException(String message) {
        super(message);
    }
}
