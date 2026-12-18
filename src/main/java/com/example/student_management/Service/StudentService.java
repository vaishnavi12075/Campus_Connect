package com.example.student_management.Service;
import com.example.student_management.Student;
import com.example.student_management.Repository.StudentRepository;
import com.example.student_management.StudentStatus;
import com.example.student_management.exception.DuplicateEmailException;
import org.springframework.stereotype.Service;
import java.util.List;
import com.example.student_management.dto.StudentRequest;
import com.example.student_management.dto.StudentPatchRequest;
import com.example.student_management.dto.StudentResponse;
import java.time.LocalDate;
import com.example.student_management.exception.StudentNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.example.student_management.department;
import com.example.student_management.Repository.DepartmentRepository;
import com.example.student_management.exception.DepartmentNotFoundException;
import org.springframework.transaction.annotation.Transactional;



@Service
@Transactional

public class StudentService {
    private final StudentRepository studentRepo;
    private final DepartmentRepository departmentRepo;
    public StudentService(StudentRepository studentRepo,DepartmentRepository departmentRepo){
        this.studentRepo=studentRepo;
        this.departmentRepo=departmentRepo;
    }
    private StudentResponse convertToResponse(Student student) {

        StudentResponse response = new StudentResponse();

        response.setId(student.getId());
        response.setFirstName(student.getFirstName());
        response.setLastName(student.getLastName());
        response.setEmail(student.getEmail());
        response.setPhoneNumber(student.getPhoneNumber());
        department dept = student.getDepartment();

        if (dept != null) {
            response.setDepartmentId(dept.getId());
            response.setDepartmentName(dept.getName());
            response.setDepartmentCode(dept.getCode());
        }
        response.setYear(student.getYear());
        response.setDateOfBirth(student.getDateOfBirth());
        response.setGender(student.getGender());
        response.setAddress(student.getAddress());
        response.setEnrollmentDate(student.getEnrollmentDate());
        response.setStudentStatus(student.getStudentStatus());



        return response;
    }
    private void assignDepartment(Student student, Integer departmentId) {

        department dept = departmentRepo.findById(departmentId)
                .orElseThrow(() ->
                        new DepartmentNotFoundException(
                                "Department not found with id: " + departmentId
                        )
                );

        student.setDepartment(dept);

        // Temporary compatibility with the old String department field.
        // Keep this only if Student.java still has that field.

    }
//    here the register student method creates a new entity object and flls the information
//    received from studentrequest,and sends it to postgresql through studentrepository

    public StudentResponse registerStudent(StudentRequest request) {
        if(studentRepo.existsByEmail(request.getEmail())){
            throw new DuplicateEmailException("Email is already registered");
        }
        Student student = new Student();

        // Temporarily maintain the old name field



        // Student details
        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setEmail(request.getEmail());
        assignDepartment(student, request.getDepartmentId());




        student.setYear(request.getYear());

        // Additional details
        student.setPhoneNumber(request.getPhoneNumber());
        student.setDateOfBirth(request.getDateOfBirth());
        student.setGender(request.getGender());
        student.setAddress(request.getAddress());

        // Backend-managed field
        student.setEnrollmentDate(LocalDate.now());
        student.setStudentStatus(StudentStatus.PENDING_VERIFICATION);

        // Save entity in PostgreSQL
        Student savedStudent = studentRepo.save(student);

        // Convert saved entity into response DTO
        return convertToResponse(savedStudent);
    }
    public Page<StudentResponse> getAllStudents(Pageable pageable){
        Page<Student> studentPage=studentRepo.findAll(pageable);
        return studentPage.map(this::convertToResponse);
    }
    public boolean deleteStudent(Integer id){
        if(!studentRepo.existsById(id)){
            throw new StudentNotFoundException("Student not found with id:"+id);
        }
        studentRepo.deleteById(id);
        return true;

    }
//    here if we write exception handling in place of this null then if there is no particular user it does not return null...so it is preferred to write null..

    public StudentResponse getStudentById(Integer id){
        Student student=studentRepo.findById(id).orElseThrow(()->
                new StudentNotFoundException("Student not found with id:"+id));

        return convertToResponse(student);

    }
    public StudentResponse updateStudent(Integer id,StudentRequest request){
        Student student =studentRepo.findById(id).orElseThrow(()->
                new StudentNotFoundException("Student not found with id:"+id));


        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setEmail(request.getEmail());
        assignDepartment(student, request.getDepartmentId());



        student.setYear(request.getYear());
        student.setPhoneNumber(request.getPhoneNumber());
        student.setDateOfBirth(request.getDateOfBirth());
        student.setGender(request.getGender());
        student.setAddress(request.getAddress());

        Student updatedStudent=studentRepo.save(student);

        return convertToResponse(updatedStudent);


    }
    public StudentResponse patchStudent(Integer id,StudentPatchRequest request){
        Student student=studentRepo.findById(id).orElseThrow(()->
                new StudentNotFoundException(
                        "Student not found with id:"+id
                ));

        if(request.getFirstName()!=null){
            student.setFirstName(request.getFirstName());
        }
        if(request.getLastName()!=null){
            student.setLastName(request.getLastName());
        }
        if(request.getEmail()!=null){
            student.setEmail(request.getEmail());
        }
        if (request.getDepartmentId() != null) {
            assignDepartment(student, request.getDepartmentId());
        }
        if(request.getYear()!=null){
            student.setYear(request.getYear());
        }
        if (request.getPhoneNumber() != null) {
            student.setPhoneNumber(request.getPhoneNumber());
        }

        if (request.getDateOfBirth() != null) {
            student.setDateOfBirth(request.getDateOfBirth());
        }

        if (request.getGender() != null) {
            student.setGender(request.getGender());
        }

        if (request.getAddress() != null) {
            student.setAddress(request.getAddress());
        }



        Student updatedStudent=studentRepo.save(student);
        return convertToResponse(updatedStudent);


    }
    public Page<StudentResponse> getStudentByYear(Integer year,Pageable pageable){
        Page<Student> students=studentRepo.findByYear(year,pageable);

        return students.map(this::convertToResponse);
    }
    public List<StudentResponse> searchByFirstName(String firstName){
        return studentRepo.findByFirstNameContainingIgnoreCase(firstName).stream()
                .map(this::convertToResponse)
                .toList();

    }
    public List<StudentResponse> searchByLastName(String lastName) {
        return studentRepo.findByLastNameContainingIgnoreCase(lastName).stream()
                .map(this::convertToResponse)
                .toList();
    }

    public List<StudentResponse> searchByFullName(String firstName, String lastName) {

        return studentRepo
                .findByFirstNameContainingIgnoreCaseAndLastNameContainingIgnoreCase(
                        firstName, lastName).stream()
                .map(this::convertToResponse)
                .toList();
    }
    public Page<StudentResponse> filterStudents(
            Integer year,
            Integer deptId,
            Pageable pageable) {

        Page<Student> students = studentRepo.filterStudents(
                year,
                deptId,
                pageable
        );

        return students.map(this::convertToResponse);
    }
    public StudentResponse getStudentByEmail(String email) {

        Student student = studentRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException(
                        "Student not found with email: " + email
                ));

        return convertToResponse(student);
    }




}
