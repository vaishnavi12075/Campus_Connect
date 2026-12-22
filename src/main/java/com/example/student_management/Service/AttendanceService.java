
package com.example.student_management.Service;

import com.example.student_management.*;

import com.example.student_management.Repository.AttendanceRecordRepository;
import com.example.student_management.Repository.AttendanceSessionRepository;
import com.example.student_management.Repository.CourseRepository;
import com.example.student_management.Repository.EnrollmentRepository;
import com.example.student_management.Repository.UserRepository;

import com.example.student_management.dto.*;

import com.example.student_management.exception.*;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional
public class AttendanceService {

    private final AttendanceSessionRepository sessionRepository;
    private final AttendanceRecordRepository recordRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final UserRepository userRepository;

    public AttendanceService(
            AttendanceSessionRepository sessionRepository,
            AttendanceRecordRepository recordRepository,
            CourseRepository courseRepository,
            EnrollmentRepository enrollmentRepository,
            UserRepository userRepository) {

        this.sessionRepository = sessionRepository;
        this.recordRepository = recordRepository;
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.userRepository = userRepository;
    }

    // -------------------------------------------------
    // HELPER 1: CHECK WHETHER USER IS ADMIN
    // -------------------------------------------------

    private boolean isAdmin(Authentication authentication) {

        return authentication.getAuthorities()
                .stream()
                .anyMatch(authority ->
                        authority.getAuthority().equals("ROLE_ADMIN")
                );
    }

    // -------------------------------------------------
    // HELPER 2: CHECK FACULTY OWNERSHIP OF COURSE
    // -------------------------------------------------

    private void verifyFacultyOwnership(
            Course course,
            Authentication authentication) {

        String email = authentication.getName();

        boolean assignedFaculty =
                course.getFaculty()
                        .getEmail()
                        .equalsIgnoreCase(email);

        if (!assignedFaculty) {

            throw new AccessDeniedException(
                    "You are not assigned to this course"
            );
        }
    }

    // -------------------------------------------------
    // HELPER 3: CHECK SESSION ACCESS
    // -------------------------------------------------

    private void verifySessionAccess(
            AttendanceSession session,
            Authentication authentication) {

        if (isAdmin(authentication)) {
            return;
        }

        verifyFacultyOwnership(
                session.getCourse(),
                authentication
        );
    }

    // -------------------------------------------------
    // HELPER 4: FIND LOGGED-IN STUDENT
    // -------------------------------------------------

    private Student getAuthenticatedStudent(
            Authentication authentication) {

        User user = userRepository
                .findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new AttendanceResourceNotFoundException(
                                "User account not found"
                        )
                );

        if (user.getRole() != Role.STUDENT) {

            throw new AccessDeniedException(
                    "Only students can access this resource"
            );
        }

        Student student = user.getStudent();

        if (student == null) {

            throw new AttendanceResourceNotFoundException(
                    "Student profile is not linked to this account"
            );
        }

        return student;
    }

    // -------------------------------------------------
    // HELPER 5: CONVERT SESSION ENTITY TO RESPONSE DTO
    // -------------------------------------------------

    private AttendanceSessionResponse convertSessionToResponse(
            AttendanceSession session) {

        AttendanceSessionResponse response =
                new AttendanceSessionResponse();

        Course course = session.getCourse();
        User faculty = session.getFaculty();

        response.setSessionId(session.getSessionId());

        response.setCourseId(course.getCourseId());
        response.setCourseName(course.getCourseName());
        response.setCourseCode(course.getCourseCode());

        response.setFacultyId(faculty.getId());
        response.setFacultyEmail(faculty.getEmail());

        response.setClassDate(session.getClassDate());

        return response;
    }

    // -------------------------------------------------
    // HELPER 6: CONVERT RECORD ENTITY TO RESPONSE DTO
    // -------------------------------------------------

    private AttendanceRecordResponse convertRecordToResponse(
            AttendanceRecord record) {

        AttendanceRecordResponse response =
                new AttendanceRecordResponse();

        AttendanceSession session = record.getSession();
        Student student = record.getStudent();
        Course course = session.getCourse();

        response.setAttendanceId(record.getAttendanceId());

        response.setSessionId(session.getSessionId());
        response.setClassDate(session.getClassDate());

        response.setCourseId(course.getCourseId());
        response.setCourseName(course.getCourseName());
        response.setCourseCode(course.getCourseCode());

        response.setStudentId(student.getId());

        response.setStudentName(
                student.getFirstName() + " " +
                        student.getLastName()
        );

        response.setStudentEmail(student.getEmail());

        response.setAttendanceStatus(
                record.getAttendanceStatus()
        );

        return response;
    }

    // -------------------------------------------------
    // 1. CREATE ATTENDANCE SESSION
    // FACULTY ONLY
    // -------------------------------------------------

    public AttendanceSessionResponse createSession(
            AttendanceSessionRequest request,
            Authentication authentication) {

        // Step 1: Retrieve course

        Course course = courseRepository
                .findById(request.getCourseId())
                .orElseThrow(() ->
                        new AttendanceResourceNotFoundException(
                                "Course not found with ID: " +
                                        request.getCourseId()
                        )
                );

        // Step 2: Verify faculty assignment

        verifyFacultyOwnership(course, authentication);

        // Step 3: Check whether course has enrolled students

        List<Enrollment> enrollments =
                enrollmentRepository.findByCourse_CourseId(
                        course.getCourseId()
                );

        if (enrollments.isEmpty()) {

            throw new IllegalArgumentException(
                    "Cannot create attendance session for a course " +
                            "without enrolled students"
            );
        }

        // Step 4: Check duplicate session

        boolean sessionExists =
                sessionRepository
                        .existsByCourse_CourseIdAndClassDate(
                                course.getCourseId(),
                                request.getClassDate()
                        );

        if (sessionExists) {

            throw new AttendanceAlreadyExistsException(
                    "Attendance session already exists for this course " +
                            "on this date"
            );
        }

        // Step 5: Create session entity

        AttendanceSession session = new AttendanceSession();

        session.setCourse(course);

        // Faculty is obtained from the course itself.
        // It is not accepted from the request.

        session.setFaculty(course.getFaculty());

        session.setClassDate(request.getClassDate());

        // Step 6: Save

        try {

            AttendanceSession savedSession =
                    sessionRepository.save(session);

            return convertSessionToResponse(savedSession);

        } catch (DataIntegrityViolationException ex) {

            throw new AttendanceAlreadyExistsException(
                    "Attendance session already exists for this course " +
                            "on this date"
            );
        }
    }

    // -------------------------------------------------
    // 2. GET ATTENDANCE SESSION
    // ADMIN / ASSIGNED FACULTY
    // -------------------------------------------------

    @Transactional(readOnly = true)
    public AttendanceSessionResponse getSession(
            Integer sessionId,
            Authentication authentication) {

        AttendanceSession session =
                sessionRepository.findById(sessionId)
                        .orElseThrow(() ->
                                new AttendanceSessionNotFoundException(
                                        "Attendance session not found"
                                )
                        );

        verifySessionAccess(session, authentication);

        return convertSessionToResponse(session);
    }

    // -------------------------------------------------
    // 3. MARK ATTENDANCE FOR ALL ENROLLED STUDENTS
    // ASSIGNED FACULTY ONLY
    // -------------------------------------------------

    public List<AttendanceRecordResponse> markAttendance(
            Integer sessionId,
            AttendanceBatchRequest request,
            Authentication authentication) {

        // Step 1: Retrieve session

        AttendanceSession session =
                sessionRepository.findById(sessionId)
                        .orElseThrow(() ->
                                new AttendanceSessionNotFoundException(
                                        "Attendance session not found"
                                )
                        );

        // Step 2: Verify faculty ownership

        verifyFacultyOwnership(
                session.getCourse(),
                authentication
        );

        // Step 3: Retrieve all enrollments for the course

        List<Enrollment> enrollments =
                enrollmentRepository.findByCourse_CourseId(
                        session.getCourse().getCourseId()
                );

        if (enrollments.isEmpty()) {

            throw new IllegalArgumentException(
                    "No students are enrolled in this course"
            );
        }

        // Step 4: Prevent duplicate attendance submission

        List<AttendanceRecord> existingRecords =
                recordRepository.findBySession_SessionId(sessionId);

        if (!existingRecords.isEmpty()) {

            throw new AttendanceAlreadyExistsException(
                    "Attendance has already been submitted for this session"
            );
        }

        // Step 5: Collect enrolled student IDs

        Set<Integer> enrolledStudentIds = new HashSet<>();

        for (Enrollment enrollment : enrollments) {

            enrolledStudentIds.add(
                    enrollment.getStudent().getId()
            );
        }

        // Step 6: Validate submitted students

        Set<Integer> submittedStudentIds = new HashSet<>();

        for (AttendanceMarkRequest markRequest :
                request.getAttendanceRecords()) {

            Integer studentId = markRequest.getStudentId();

            // Prevent duplicate student in request

            if (!submittedStudentIds.add(studentId)) {

                throw new IllegalArgumentException(
                        "Duplicate student ID in attendance request: " +
                                studentId
                );
            }

            // Student must be enrolled in the course

            if (!enrolledStudentIds.contains(studentId)) {

                throw new IllegalArgumentException(
                        "Student " + studentId +
                                " is not enrolled in this course"
                );
            }
        }

        // Step 7: Ensure complete attendance sheet

        if (!submittedStudentIds.equals(enrolledStudentIds)) {

            throw new IllegalArgumentException(
                    "Attendance must be submitted for every enrolled student"
            );
        }

        // Step 8: Create attendance records

        List<AttendanceRecord> recordsToSave =
                new ArrayList<>();

        for (AttendanceMarkRequest markRequest :
                request.getAttendanceRecords()) {

            Enrollment enrollment = enrollments.stream()
                    .filter(e ->
                            e.getStudent().getId()
                                    .equals(markRequest.getStudentId())
                    )
                    .findFirst()
                    .orElseThrow(() ->
                            new IllegalArgumentException(
                                    "Student enrollment not found"
                            )
                    );

            AttendanceRecord record = new AttendanceRecord();

            record.setSession(session);

            record.setStudent(enrollment.getStudent());

            record.setAttendanceStatus(
                    markRequest.getAttendanceStatus()
            );

            recordsToSave.add(record);
        }

        // Step 9: Save all records together

        try {

            List<AttendanceRecord> savedRecords =
                    recordRepository.saveAll(recordsToSave);

            return savedRecords.stream()
                    .map(this::convertRecordToResponse)
                    .toList();

        } catch (DataIntegrityViolationException ex) {

            throw new AttendanceAlreadyExistsException(
                    "Attendance records already exist for this session"
            );
        }
    }

    // -------------------------------------------------
    // 4. UPDATE ATTENDANCE
    // ASSIGNED FACULTY ONLY
    // -------------------------------------------------

    public AttendanceRecordResponse updateAttendance(
            Integer sessionId,
            Integer studentId,
            AttendanceStatusUpdateRequest request,
            Authentication authentication) {

        // Step 1: Retrieve session

        AttendanceSession session =
                sessionRepository.findById(sessionId)
                        .orElseThrow(() ->
                                new AttendanceSessionNotFoundException(
                                        "Attendance session not found"
                                )
                        );

        // Step 2: Verify faculty assignment

        verifyFacultyOwnership(
                session.getCourse(),
                authentication
        );

        // Step 3: Retrieve the student's attendance record

        AttendanceRecord record =
                recordRepository
                        .findBySession_SessionIdAndStudent_Id(
                                sessionId,
                                studentId
                        )
                        .orElseThrow(() ->
                                new AttendanceRecordNotFoundException(
                                        "Attendance record not found for " +
                                                "this student and session"
                                )
                        );

        // Step 4: Update status

        record.setAttendanceStatus(
                request.getAttendanceStatus()
        );

        // Step 5: Save updated record

        AttendanceRecord updatedRecord =
                recordRepository.save(record);

        return convertRecordToResponse(updatedRecord);
    }

    // -------------------------------------------------
    // 5. GET COURSE ATTENDANCE
    // ADMIN / ASSIGNED FACULTY
    // -------------------------------------------------

    @Transactional(readOnly = true)
    public List<AttendanceRecordResponse> getCourseAttendance(
            Integer courseId,
            Authentication authentication) {

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new AttendanceResourceNotFoundException(
                                "Course not found"
                        )
                );

        if (!isAdmin(authentication)) {

            verifyFacultyOwnership(course, authentication);
        }

        List<AttendanceRecord> records =
                recordRepository
                        .findBySession_Course_CourseId(courseId);

        return records.stream()
                .map(this::convertRecordToResponse)
                .toList();
    }

    // -------------------------------------------------
    // 6. GET OWN ATTENDANCE
    // STUDENT ONLY
    // -------------------------------------------------

    @Transactional(readOnly = true)
    public List<AttendanceRecordResponse> getMyAttendance(
            Authentication authentication) {

        Student student =
                getAuthenticatedStudent(authentication);

        List<AttendanceRecord> records =
                recordRepository.findByStudent_Id(
                        student.getId()
                );

        return records.stream()
                .map(this::convertRecordToResponse)
                .toList();
    }

    // -------------------------------------------------
    // 7. GET OWN ATTENDANCE SUMMARY
    // STUDENT ONLY
    // -------------------------------------------------

    @Transactional(readOnly = true)
    public List<AttendanceSummaryResponse> getMyAttendanceSummary(
            Authentication authentication) {

        Student student =
                getAuthenticatedStudent(authentication);

        // Retrieve courses in which the student is enrolled

        List<Enrollment> enrollments =
                enrollmentRepository.findByStudent_Id(
                        student.getId()
                );

        List<AttendanceSummaryResponse> summaries =
                new ArrayList<>();

        for (Enrollment enrollment : enrollments) {

            Course course = enrollment.getCourse();

            // Retrieve this student's records for this course

            List<AttendanceRecord> records =
                    recordRepository
                            .findByStudent_IdAndSession_Course_CourseId(
                                    student.getId(),
                                    course.getCourseId()
                            );

            long totalClasses = records.size();

            long classesAttended = records.stream()
                    .filter(record ->
                            record.getAttendanceStatus()
                                    == AttendanceStatus.PRESENT
                    )
                    .count();

            long classesAbsent =
                    totalClasses - classesAttended;

            double percentage = 0.0;

            if (totalClasses > 0) {

                percentage =
                        (classesAttended * 100.0) / totalClasses;
            }

            // Build summary DTO

            AttendanceSummaryResponse summary =
                    new AttendanceSummaryResponse();

            summary.setCourseId(course.getCourseId());
            summary.setCourseName(course.getCourseName());
            summary.setCourseCode(course.getCourseCode());

            summary.setTotalClasses(totalClasses);
            summary.setClassesAttended(classesAttended);
            summary.setClassesAbsent(classesAbsent);

            summary.setAttendancePercentage(
                    Math.round(percentage * 100.0) / 100.0
            );

            summaries.add(summary);
        }

        return summaries;
    }
}
