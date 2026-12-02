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




@Service
public class StudentService {
    private final StudentRepository studentRepo;
    public StudentService(StudentRepository studentRepo){
        this.studentRepo=studentRepo;
    }
    private StudentResponse convertToResponse(Student student) {

        StudentResponse response = new StudentResponse();

        response.setId(student.getId());
        response.setFirstName(student.getFirstName());
        response.setLastName(student.getLastName());
        response.setEmail(student.getEmail());
        response.setPhoneNumber(student.getPhoneNumber());
        response.setDept(student.getDept());
        response.setYear(student.getYear());
        response.setDateOfBirth(student.getDateOfBirth());
        response.setGender(student.getGender());
        response.setAddress(student.getAddress());
        response.setEnrollmentDate(student.getEnrollmentDate());
        response.setStudentStatus(student.getStudentStatus());



        return response;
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
        student.setDept(request.getDept());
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
        student.setDept(request.getDept());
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
        if(request.getDept()!=null){
            student.setDept(request.getDept());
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
    public List<Student> searchByFirstName(String firstName){
        return studentRepo.findByFirstNameContainingIgnoreCase(firstName);

    }
    public List<Student> searchByLastName(String lastName) {
        return studentRepo.findByLastNameContainingIgnoreCase(lastName);
    }

    public List<Student> searchByFullName(
            String firstName, String lastName) {

        return studentRepo
                .findByFirstNameContainingIgnoreCaseAndLastNameContainingIgnoreCase(
                        firstName, lastName
                );
    }
    public Page<StudentResponse> filterStudents(
            Integer year,String department,Pageable pageable){
        Page<Student> students;
        if(year!=null&&department!=null){
            students= studentRepo.findByYearAndDepartment(year,department,pageable);
        }
        else if(year!=null) {
            students= studentRepo.findByYear(year,pageable);
        }
        else if(department!=null){
            students= studentRepo.findByDepartment(department,pageable);
        }else{
            students=studentRepo.findAll(pageable);


        }
        return students.map(this::convertToResponse);


    }



}
