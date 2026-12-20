
package com.example.student_management.Repository;

import com.example.student_management.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
//jparepository---save(),findAll(),findById(),delete(),existsById(),
public interface CourseRepository extends JpaRepository<Course, Integer> {
//    this checks if the course is already registered or not
    boolean existsByCourseCodeIgnoreCase(String courseCode);
//find all course records wth a specific department id
    List<Course> findByDept_Id(Integer departmentId);
//returns all the courses assigned to a faculty memeber thriugh faculty user id
    List<Course> findByFaculty_Id(Integer facultyId);
//returns courses assigned ot the faculty identified through email
    List<Course> findByFaculty_EmailIgnoreCase(String email);


}
