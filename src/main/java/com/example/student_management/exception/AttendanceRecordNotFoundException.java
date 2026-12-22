
package com.example.student_management.exception;

public class AttendanceRecordNotFoundException
        extends RuntimeException {

    public AttendanceRecordNotFoundException(String message) {
        super(message);
    }
}
