
package com.example.student_management.exception;

public class AttendanceSessionNotFoundException
        extends RuntimeException {

    public AttendanceSessionNotFoundException(String message) {
        super(message);
    }
}
