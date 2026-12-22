
package com.example.student_management.dto;

public class AttendanceSummaryResponse {

    private Integer courseId;
    private String courseName;
    private String courseCode;

    private long totalClasses;
    private long classesAttended;
    private long classesAbsent;

    private double attendancePercentage;

    public Integer getCourseId() {
        return courseId;
    }

    public void setCourseId(Integer courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public long getTotalClasses() {
        return totalClasses;
    }

    public void setTotalClasses(long totalClasses) {
        this.totalClasses = totalClasses;
    }

    public long getClassesAttended() {
        return classesAttended;
    }

    public void setClassesAttended(long classesAttended) {
        this.classesAttended = classesAttended;
    }

    public long getClassesAbsent() {
        return classesAbsent;
    }

    public void setClassesAbsent(long classesAbsent) {
        this.classesAbsent = classesAbsent;
    }

    public double getAttendancePercentage() {
        return attendancePercentage;
    }

    public void setAttendancePercentage(
            double attendancePercentage) {

        this.attendancePercentage = attendancePercentage;
    }
}

