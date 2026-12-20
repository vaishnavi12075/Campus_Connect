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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import java.util.Set;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;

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


    }@GetMapping("/search")
    public ResponseEntity<List<StudentResponse>> searchStudents(
            @RequestParam(required = false) String firstName,
            @RequestParam(required = false) String lastName) {
        List<StudentResponse> students;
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
    public ResponseEntity<Page<StudentResponse>> getAllStudents(
        @RequestParam(required = false) Integer year,
        @RequestParam(required = false) Integer deptId,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue="10") int size,
        @RequestParam(defaultValue = "id") String sortBy,

        @RequestParam(defaultValue = "asc") String direction
        ){
        if(page<0){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "page number cannot be negative"
            );
        }
        if(size<1||size>100){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "page size must be between 1 and 100"
            );
        }
        if(!ALLOWED_SORT_FIELDS.contains(sortBy)){
            throw new IllegalArgumentException(
                    "Invalid sort field:"+sortBy
            );
        }
        Sort.Direction sortDirection;
        try{
            sortDirection=Sort.Direction.fromString(direction);

        }catch(IllegalArgumentException ex){
            throw new IllegalArgumentException(
                    "invalid sort direction.Use 'asc' or 'desc'."
            );
        }
        Sort sort=Sort.by(sortDirection,sortBy);

        Pageable pageable=PageRequest.of(
                page,size,sort
        );

        Page<StudentResponse> students=studentService.filterStudents(year,deptId,pageable);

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
//which also process the authentication that occurs over here
@GetMapping("/me")
public ResponseEntity<StudentResponse> getMyProfile(
        Authentication authentication) {

    String email = authentication.getName();

    StudentResponse student =
            studentService.getStudentByEmail(email);

    return ResponseEntity.ok(student);
}
    @GetMapping("/year/{year}")
    public ResponseEntity<Page<StudentResponse>> getStudentByYear(@PathVariable Integer year,Pageable pageable){
    Page<StudentResponse> students=studentService.getStudentByYear(year,pageable);
    return ResponseEntity.ok(students);

    }
    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of(
            "id",
            "firstName",
            "lastName",
            "email",
            "department",
            "year",
            "enrollmentDate"
    );
}