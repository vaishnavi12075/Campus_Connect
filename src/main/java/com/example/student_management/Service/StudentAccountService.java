package com.example.student_management.Service;

import com.example.student_management.Role;
import com.example.student_management.Student;
import com.example.student_management.User;
import com.example.student_management.Repository.StudentRepository;
import com.example.student_management.Repository.UserRepository;
import com.example.student_management.dto.StudentAccountRequest;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentAccountService {

    private final StudentRepository studentRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public StudentAccountService(
            StudentRepository studentRepository,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.studentRepository = studentRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void createStudentAccount(
            Integer studentId,
            StudentAccountRequest request) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new RuntimeException("Student not found"));

        if (userRepository.existsByEmail(student.getEmail())) {
            throw new RuntimeException(
                    "An account already exists for this email"
            );
        }

        User user = new User();

        user.setEmail(student.getEmail());
        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );
        user.setRole(Role.STUDENT);
        user.setEnabled(true);
        user.setStudent(student);

        userRepository.save(user);
    }
}