package com.cognizant.uams.service;

import com.cognizant.uams.entity.Course;
import com.cognizant.uams.entity.Enrollment;
import com.cognizant.uams.entity.Student;
import com.cognizant.uams.enums.EnrollmentStatus;
import com.cognizant.uams.exception.ResourceNotFoundException;
import com.cognizant.uams.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private StudentService studentService;

    @Autowired
    private CourseService courseService;

    // 1. Enroll a student in a course
    public Enrollment enrollCourse(Integer studentId, Integer courseId) {
        // Enforce business rules: Check if student and course exist first!
        Student student = studentService.getStudentDetails(studentId);
        Course course = courseService.getCourseDetails(courseId);

        Enrollment enrollment = new Enrollment();
        enrollment.setStudentId(student.getStudentId());
        enrollment.setCourseId(course.getCourseId());
        enrollment.setEnrollmentStatus(EnrollmentStatus.ENROLLED);

        return enrollmentRepository.save(enrollment);
    }

    // 2. Drop a course
    public Enrollment dropCourse(Integer enrollmentId) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment record not found with ID: " + enrollmentId));

        enrollment.setEnrollmentStatus(EnrollmentStatus.DROPPED);
        return enrollmentRepository.save(enrollment);
    }

    // 3. Get all enrollments for a student
    public List<Enrollment> getEnrolledCourses(Integer studentId) {
        // Ensure student exists
        studentService.getStudentDetails(studentId);
        return enrollmentRepository.findByStudentId(studentId);
    }
}