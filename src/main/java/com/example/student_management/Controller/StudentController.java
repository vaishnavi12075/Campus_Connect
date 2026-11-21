package com.example.student_management.Controller;
import com.example.student_management.Student;
import com.example.student_management.Service.StudentService;
import com.example.student_management.dto.StudentResponse;
import org.springframework.web.bind.annotation.*;
import com.example.student_management.dto.StudentRequest;
import com.example.student_management.dto.StudentPatchRequest;
//hepls in adding response entity
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;

import java.util.List;
@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;
    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }
    @PostMapping
    public ResponseEntity<StudentResponse> registerStudent(@Valid @RequestBody StudentRequest request){
        StudentResponse student=studentService.registerStudent(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }
//    ResponseEntity.ok(...) explicitly returns 200.
//
//
//
//ResponseEntity.status(HttpStatus.CREATED).body(...) explicitly returns 201.
//
//
//
//ResponseEntity.notFound().build() explicitly returns 404.
//
//
//
//ResponseEntity.noContent().build() explicitly returns 204.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Integer id){
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
//    with responsentity here the return method student gets changed into responseentity<student>
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getStudentById(@PathVariable Integer id){
        StudentResponse student=studentService.getStudentById(id);

        return ResponseEntity.ok(student);


    }
    @GetMapping("/search")
    public ResponseEntity<List<Student>> searchStudents(
            @RequestParam(required = false) String firstName,
            @RequestParam(required = false) String lastName) {
        List<Student> students;
        if(firstName!=null &&lastName!=null){
            students=studentService.searchByFullName(firstName,lastName);

        }else if(lastName!=null){
            students=studentService.searchByLastName(lastName);

        }else if(firstName!=null){
            students=studentService.searchByFirstName(firstName);
        }else{
            return ResponseEntity.badRequest().build();

        }
        return ResponseEntity.ok(students);

    }

//    here student is the entity object name
//    by using responseentity here the method returns responsseentity also along with the thing 200 OK.

    @GetMapping
    public ResponseEntity<List<StudentResponse>> getAllStudents(
        @RequestParam(required = false) Integer year,
        @RequestParam(required = false) String department
        ){

        List<StudentResponse> students=studentService.filterStudents(year,department);

        return ResponseEntity.ok(students);
    }
    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> updateStudent(@PathVariable Integer id, @Valid @RequestBody StudentRequest request){
        StudentResponse updatedStudent=studentService.updateStudent(id,request);
        return ResponseEntity.ok(updatedStudent);
    }
    @PatchMapping("/{id}")
    public ResponseEntity<StudentResponse> patchStudent(@PathVariable Integer id,@Valid @RequestBody StudentPatchRequest request){
        StudentResponse updated=studentService.patchStudent(id,request);
        return ResponseEntity.ok(updated);
    }
    @GetMapping("/year/{year}")
    public ResponseEntity<List<StudentResponse>> getStudentByYear(@PathVariable Integer year){
    List<StudentResponse> students=studentService.getStudentByYear(year);
    return ResponseEntity.ok(students);

    }
}