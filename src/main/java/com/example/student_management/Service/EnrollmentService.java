
package com.example.student_management.Service;

import com.example.student_management.Course;
import com.example.student_management.Enrollment;
import com.example.student_management.Student;
import com.example.student_management.User;

import com.example.student_management.Repository.CourseRepository;
import com.example.student_management.Repository.EnrollmentRepository;
import com.example.student_management.Repository.StudentRepository;
import com.example.student_management.Repository.UserRepository;

import com.example.student_management.Role;

import com.example.student_management.dto.EnrollmentRequest;
import com.example.student_management.dto.EnrollmentResponse;

import com.example.student_management.exception.EnrollmentAlreadyExistsException;
import com.example.student_management.exception.EnrollmentNotFoundException;
import com.example.student_management.exception.EnrollmentResourceNotFoundException;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    public EnrollmentService(
            EnrollmentRepository enrollmentRepository,
            StudentRepository studentRepository,
            CourseRepository courseRepository,
            UserRepository userRepository) {

        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.userRepository = userRepository;
    }

    // Converts Enrollment entity into response DTO
    private EnrollmentResponse convertToResponse(
            Enrollment enrollment) {

        EnrollmentResponse response = new EnrollmentResponse();

        Student student = enrollment.getStudent();
        Course course = enrollment.getCourse();

        response.setEnrollmentId(enrollment.getEnrollmentId());

        response.setStudentId(student.getId());

        response.setStudentName(
                student.getFirstName() + " " +
                        student.getLastName()
        );

        response.setStudentEmail(student.getEmail());

        response.setCourseId(course.getCourseId());
        response.setCourseName(course.getCourseName());
        response.setCourseCode(course.getCourseCode());

        response.setEnrollmentDate(enrollment.getEnrollmentDate());

        return response;
    }

    // CREATE ENROLLMENT
    public EnrollmentResponse createEnrollment(
            EnrollmentRequest request) {

        // Step 1: Check whether student exists
        Student student = studentRepository
                .findById(request.getStudentId())
                .orElseThrow(() ->
                        new EnrollmentResourceNotFoundException(
                                "Student not found with ID: " +
                                        request.getStudentId()
                        )
                );

        // Step 2: Check whether course exists
        Course course = courseRepository
                .findById(request.getCourseId())
                .orElseThrow(() ->
                        new EnrollmentResourceNotFoundException(
                                "Course not found with ID: " +
                                        request.getCourseId()
                        )
                );

        // Step 3: Check duplicate enrollment
        boolean alreadyEnrolled =
                enrollmentRepository
                        .existsByStudent_IdAndCourse_CourseId(
                                student.getId(),
                                course.getCourseId()
                        );

        if (alreadyEnrolled) {
            throw new EnrollmentAlreadyExistsException(
                    "Student is already enrolled in this course"
            );
        }

        // Step 4: Create Enrollment object
        Enrollment enrollment = new Enrollment();

        // Step 5: Establish relationships
        enrollment.setStudent(student);
        enrollment.setCourse(course);

        // Step 6: Save in database
        Enrollment savedEnrollment =
                enrollmentRepository.save(enrollment);

        // Step 7: Convert entity to response
        return convertToResponse(savedEnrollment);
    }

    // GET ALL ENROLLMENTS - ADMIN
    @Transactional(readOnly = true)
    public List<EnrollmentResponse> getAllEnrollments() {

        List<Enrollment> enrollments =
                enrollmentRepository.findAll();

        return enrollments.stream()
                .map(this::convertToResponse)
                .toList();
    }

    // GET ENROLLMENTS FOR A PARTICULAR STUDENT - ADMIN
    @Transactional(readOnly = true)
    public List<EnrollmentResponse> getStudentEnrollments(
            Integer studentId) {

        // Verify student exists
        if (!studentRepository.existsById(studentId)) {
            throw new EnrollmentResourceNotFoundException(
                    "Student not found with ID: " + studentId
            );
        }

        List<Enrollment> enrollments =
                enrollmentRepository.findByStudent_Id(studentId);

        return enrollments.stream()
                .map(this::convertToResponse)
                .toList();
    }

    // GET OWN ENROLLMENTS - STUDENT
    @Transactional(readOnly = true)
    public List<EnrollmentResponse> getMyEnrollments(
            Authentication authentication) {

        String email = authentication.getName();

        // Retrieve logged-in user
        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new EnrollmentResourceNotFoundException(
                                "User account not found"
                        )
                );

        if (user.getRole() != Role.STUDENT) {
            throw new IllegalArgumentException(
                    "Only students can access this endpoint"
            );
        }

        // Retrieve linked student profile
        Student student = user.getStudent();

        if (student == null) {
            throw new EnrollmentResourceNotFoundException(
                    "Student profile is not linked to this account"
            );
        }

        // Retrieve only this student's enrollments
        List<Enrollment> enrollments =
                enrollmentRepository.findByStudent_Id(
                        student.getId()
                );

        return enrollments.stream()
                .map(this::convertToResponse)
                .toList();
    }

    // GET STUDENTS ENROLLED IN A COURSE
    // ADMIN can view all courses.
    // FACULTY can view only assigned courses.
    @Transactional(readOnly = true)
    public List<EnrollmentResponse> getCourseEnrollments(
            Integer courseId,
            Authentication authentication) {

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new EnrollmentResourceNotFoundException(
                                "Course not found with ID: " + courseId
                        )
                );

        boolean isAdmin = authentication.getAuthorities()
                .stream()
                .anyMatch(authority ->
                        authority.getAuthority().equals("ROLE_ADMIN")
                );

        if (!isAdmin) {

            String facultyEmail = authentication.getName();

            boolean isAssignedFaculty =
                    course.getFaculty()
                            .getEmail()
                            .equalsIgnoreCase(facultyEmail);

            if (!isAssignedFaculty) {
                throw new IllegalArgumentException(
                        "You are not assigned to this course"
                );
            }
        }

        List<Enrollment> enrollments =
                enrollmentRepository.findByCourse_CourseId(courseId);

        return enrollments.stream()
                .map(this::convertToResponse)
                .toList();
    }

    // DELETE ENROLLMENT - ADMIN
    public void deleteEnrollment(Integer enrollmentId) {

        Enrollment enrollment =
                enrollmentRepository.findById(enrollmentId)
                        .orElseThrow(() ->
                                new EnrollmentNotFoundException(
                                        "Enrollment not found with ID: " +
                                                enrollmentId
                                )
                        );

        enrollmentRepository.delete(enrollment);
    }
}
