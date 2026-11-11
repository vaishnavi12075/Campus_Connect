package com.example.student_management.Service;
import com.example.student_management.Student;
import com.example.student_management.Repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import com.example.student_management.dto.StudentRequest;
import com.example.student_management.dto.StudentPatchRequest;


@Service
public class StudentService {
    private final StudentRepository studentRepo;
    public StudentService(StudentRepository studentRepo){
        this.studentRepo=studentRepo;
    }
    public Student registerStudent(StudentRequest request){
        Student student=new Student();
        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setDept(request.getDept());
        student.setYear(request.getYear());
        return studentRepo.save(student);
    }
    public List<Student> getAllStudents(){
        return studentRepo.findAll();
    }
    public boolean deleteStudent(Integer id){
        if(!studentRepo.existsById(id)){
            return false;
        }
        studentRepo.deleteById(id);
        return true;

    }
//    here if we write exception handling in place of this null then if there is no particular user it does not return null...so it is preferred to write null..

    public Student getStudentById(Integer id){
        return studentRepo.findById(id).orElse(null);
    }
    public Student updateStudent(Integer id,StudentRequest request){
        Student student =studentRepo.findById(id).orElse(null);
        if(student==null){
            return null;
        }
        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setDept(request.getDept());
        student.setYear(request.getYear());
        return studentRepo.save(student);
    }
    public Student patchStudent(Integer id,StudentPatchRequest request){
        Student student=studentRepo.findById(id).orElse(null);
        if(student==null) {
            return null;
        }
        if(request.getName()!=null){
            student.setName(request.getName());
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
        return studentRepo.save(student);


    }
    public List<Student> getStudentByYear(Integer year){
        return studentRepo.findByYear(year);
    }


}
