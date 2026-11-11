package com.example.student_management.Repository;
import com.example.student_management.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
//here student.long means the entity this repository manages and long is the datatype of student id
//also the function can be kept empty as jpa already provides basic database operations
public interface StudentRepository extends JpaRepository<Student,Integer> {
    List<Student> findByYear(Integer year);

}
