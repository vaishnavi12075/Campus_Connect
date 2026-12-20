package com.example.student_management;
import jakarta.persistence.*;

@Entity
@Table(
        name="courses",
        uniqueConstraints = {
                @UniqueConstraint(
                        name="uk_course_code",
                        columnNames="course_code"

                )

        }
)

public class Course {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer courseId;

    @Column(name="course_name",nullable=false,length=100)
    private String courseName;

    @Column(name = "course_code", nullable = false, length = 20)
    private String courseCode;

    @Column(length = 500)
    private String description;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "department_id", nullable = false)
    private department dept;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "faculty_id", nullable = false)
    private User faculty;

    public Course(){

    }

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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public department getDept() {
        return dept;
    }

    public void setDept(department dept) {
        this.dept = dept;
    }

    public User getFaculty() {
        return faculty;
    }

    public void setFaculty(User faculty) {
        this.faculty = faculty;
    }



}
