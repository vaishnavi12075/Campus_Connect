package com.example.student_management.Repository;
import com.example.student_management.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
//here student.long means the entity this repository manages and long is the datatype of student id
//also the function can be kept empty as jpa already provides basic database operations
public interface StudentRepository extends JpaRepository<Student,Integer> {
    Page<Student> findByYear(Integer year,Pageable pageable);
    boolean existsByEmail(String email);
    List<Student> findByFirstNameContainingIgnoreCase(String firstName);
    List<Student>findByLastNameContainingIgnoreCase(String lastName);
    List<Student> findByFirstNameContainingIgnoreCaseAndLastNameContainingIgnoreCase(
            String firstName,
            String lastName
    );
    Page<Student> findByDepartment(String department,Pageable pageable);
    Page<Student> findByYearAndDepartment(Integer year,String department,Pageable pageable);
    @Query("""
    SELECT s FROM Student s
    WHERE (:year IS NULL OR s.year = :year)
    AND (:department IS NULL OR
         LOWER(s.department) = LOWER(:department))
    """)
    Page<Student> filterStudents(
            @Param("year") Integer year,
            @Param("department") String department,
            Pageable pageable
    );



}
