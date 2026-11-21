package com.example.student_management.Repository;
import com.example.student_management.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.student_management.Service.StudentService;
import java.util.List;
//here student.long means the entity this repository manages and long is the datatype of student id
//also the function can be kept empty as jpa already provides basic database operations
public interface StudentRepository extends JpaRepository<Student,Integer> {
    List<Student> findByYear(Integer year);
    boolean existsByEmail(String email);
    List<Student> findByFirstNameContainingIgnoreCase(String firstName);
    List<Student>findByLastNameContainingIgnoreCase(String lastName);
    List<Student> findByFirstNameContainingIgnoreCaseAndLastNameContainingIgnoreCase(
            String firstName,
            String lastName
    );
    List<Student> findByDepartment(String department);
    List<Student> findByYearAndDepartment(Integer year,String department);




}
