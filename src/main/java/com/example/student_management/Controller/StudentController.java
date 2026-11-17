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
        boolean deleted=studentService.deleteStudent(id);
        if(!deleted){
            return ResponseEntity.notFound().build();
        }



        return ResponseEntity.noContent().build();
    }
//    with responsentity here the return method student gets changed into responseentity<student>
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getStudentById(@PathVariable Integer id){
        StudentResponse student=studentService.getStudentById(id);
        if(student==null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(student);


    }
//    here student is the entity object name
//    by using responseentity here the method returns responsseentity also along with the thing 200 OK.

    @GetMapping
    public ResponseEntity<List<StudentResponse>> getAllStudents(){
        List<StudentResponse> students=studentService.getAllStudents();

        return ResponseEntity.ok(students);
    }
    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> updateStudent(@PathVariable Integer id, @Valid @RequestBody StudentRequest request){
        StudentResponse updatedStudent=studentService.updateStudent(id,request);
        if(updatedStudent==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedStudent);
    }
    @PatchMapping("/{id}")
    public ResponseEntity<StudentResponse> patchStudent(@PathVariable Integer id,@Valid @RequestBody StudentPatchRequest request){
        StudentResponse updated=studentService.patchStudent(id,request);
        if(updated==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }
    @GetMapping("/year/{year}")
    public ResponseEntity<List<StudentResponse>> getStudentByYear(@PathVariable Integer year){
    List<StudentResponse> students=studentService.getStudentByYear(year);
    return ResponseEntity.ok(students);

    }
}