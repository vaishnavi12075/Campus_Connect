
package com.example.student_management.Service;

import com.example.student_management.Course;
import com.example.student_management.department;
import com.example.student_management.User;
import com.example.student_management.Role;

import com.example.student_management.Repository.CourseRepository;
import com.example.student_management.Repository.DepartmentRepository;
import com.example.student_management.Repository.UserRepository;

import com.example.student_management.dto.CourseRequest;
import com.example.student_management.dto.CourseResponse;
import com.example.student_management.dto.CourseUpdateRequest;

import com.example.student_management.exception.CourseNotFoundException;
import com.example.student_management.exception.DuplicateCourseCodeException;
import com.example.student_management.exception.InvalidFacultyAssignmentException;
import com.example.student_management.exception.CourseInUseException;
import com.example.student_management.exception.DepartmentNotFoundException;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
@Transactional
public class CourseService {

    private final CourseRepository courseRepository;
    private final DepartmentRepository departmentRepository;
    private final UserRepository userRepository;

    // Constructor injection
    public CourseService(
            CourseRepository courseRepository,
            DepartmentRepository departmentRepository,
            UserRepository userRepository) {

        this.courseRepository = courseRepository;
        this.departmentRepository = departmentRepository;
        this.userRepository = userRepository;
    }

    // Converts Course entity into CourseResponse DTO
    private CourseResponse convertToResponse(Course course) {

        CourseResponse response = new CourseResponse();

        response.setCourseId(course.getCourseId());
        response.setCourseName(course.getCourseName());
        response.setCourseCode(course.getCourseCode());
        response.setDescription(course.getDescription());

        response.setDepartmentId(course.getDept().getId());
        response.setDepartmentName(course.getDept().getName());

        response.setFacultyId(course.getFaculty().getId());
        response.setFacultyEmail(course.getFaculty().getEmail());

        return response;
    }

    // Checks whether department exists
    private department getDepartment(Integer departmentId) {

        return departmentRepository.findById(departmentId)
                .orElseThrow(() ->
                        new DepartmentNotFoundException(
                                "Department not found with ID: " + departmentId
                        )
                );
    }

    // Checks whether faculty exists and has FACULTY role
    private User getFaculty(Integer facultyId) {

        User faculty = userRepository.findById(facultyId)
                .orElseThrow(() ->
                        new InvalidFacultyAssignmentException(
                                "Faculty user not found with ID: " + facultyId
                        )
                );

        if (faculty.getRole() != Role.FACULTY) {
            throw new InvalidFacultyAssignmentException(
                    "Selected user does not have FACULTY role"
            );
        }

        if (!faculty.isEnabled()) {
            throw new InvalidFacultyAssignmentException(
                    "Selected faculty account is disabled"
            );
        }

        return faculty;
    }

    // CREATE COURSE
    public CourseResponse createCourse(CourseRequest request) {

        String courseCode = request.getCourseCode()
                .trim()
                .toUpperCase(Locale.ROOT);

        // Step 1: Check duplicate course code
        if (courseRepository.existsByCourseCodeIgnoreCase(courseCode)) {

            throw new DuplicateCourseCodeException(
                    "Course code " + courseCode + " already exists"
            );
        }

        // Step 2: Retrieve department
        department dept = getDepartment(request.getDepartmentId());

        // Step 3: Retrieve and validate faculty
        User faculty = getFaculty(request.getFacultyId());

        // Step 4: Create Course entity
        Course course = new Course();

        course.setCourseName(request.getCourseName().trim());
        course.setCourseCode(courseCode);
        course.setDescription(request.getDescription());

        // Step 5: Establish relationships
        course.setDept(dept);
        course.setFaculty(faculty);

        // Step 6: Save course in database
        Course savedCourse = courseRepository.save(course);

        // Step 7: Convert entity into response DTO
        return convertToResponse(savedCourse);
    }

    // GET ALL COURSES
    @Transactional(readOnly = true)
    public List<CourseResponse> getAllCourses() {

        List<Course> courses = courseRepository.findAll();

        return courses.stream()
                .map(this::convertToResponse)
                .toList();
    }

    // GET COURSE BY ID
    @Transactional(readOnly = true)
    public CourseResponse getCourseById(Integer id) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new CourseNotFoundException(
                                "Course not found with ID: " + id
                        )
                );

        return convertToResponse(course);
    }

    // UPDATE COURSE
    public CourseResponse updateCourse(
            Integer id,
            CourseUpdateRequest request) {

        // Step 1: Find existing course
        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new CourseNotFoundException(
                                "Course not found with ID: " + id
                        )
                );

        String courseCode = request.getCourseCode()
                .trim()
                .toUpperCase(Locale.ROOT);

        // Step 2: Check duplicate code if code has changed
        if (!course.getCourseCode().equalsIgnoreCase(courseCode)
                && courseRepository.existsByCourseCodeIgnoreCase(courseCode)) {

            throw new DuplicateCourseCodeException(
                    "Course code " + courseCode + " already exists"
            );
        }

        // Step 3: Retrieve department
        department dept = getDepartment(request.getDepartmentId());

        // Step 4: Retrieve and validate faculty
        User faculty = getFaculty(request.getFacultyId());

        // Step 5: Update fields
        course.setCourseName(request.getCourseName().trim());
        course.setCourseCode(courseCode);
        course.setDescription(request.getDescription());

        // Step 6: Update relationships
        course.setDept(dept);
        course.setFaculty(faculty);

        // Step 7: Save updated course
        Course updatedCourse = courseRepository.save(course);

        return convertToResponse(updatedCourse);
    }

    // DELETE COURSE
    public void deleteCourse(Integer id) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new CourseNotFoundException(
                                "Course not found with ID: " + id
                        )
                );

        try {

            courseRepository.delete(course);

            // Force SQL execution here so FK violations can be caught
            courseRepository.flush();

        } catch (DataIntegrityViolationException ex) {

            throw new CourseInUseException(
                    "Cannot delete this course because it is referenced by other records"
            );
        }
    }

    // GET COURSES BELONGING TO A DEPARTMENT
    @Transactional(readOnly = true)
    public List<CourseResponse> getCoursesByDepartment(Integer departmentId) {

        // Verify department exists
        getDepartment(departmentId);

        List<Course> courses =
                courseRepository.findByDept_Id(departmentId);

        return courses.stream()
                .map(this::convertToResponse)
                .toList();
    }

    // GET COURSES ASSIGNED TO A FACULTY MEMBER
    @Transactional(readOnly = true)
    public List<CourseResponse> getCoursesForFaculty(String email) {

        List<Course> courses =
                courseRepository.findByFaculty_EmailIgnoreCase(email);

        return courses.stream()
                .map(this::convertToResponse)
                .toList();
    }
}
