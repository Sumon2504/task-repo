package com.cognizant.uams.controller;

import com.cognizant.uams.entity.Enrollment;
import com.cognizant.uams.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    // POST Request: Enroll a student in a course
    // URL: http://localhost:8082/api/enrollments/enroll?studentId=1&courseId=2
    @PostMapping("/enroll")
    public ResponseEntity<Enrollment> enrollCourse(
            @RequestParam("studentId") Integer studentId,
            @RequestParam("courseId") Integer courseId) {

        Enrollment enrollment = enrollmentService.enrollCourse(studentId, courseId);
        return new ResponseEntity<>(enrollment, HttpStatus.CREATED);
    }

    // PUT Request: Drop a course (Updates status to DROPPED)
    // URL: http://localhost:8082/api/enrollments/drop/1
    @PutMapping("/drop/{enrollmentId}")
    public ResponseEntity<Enrollment> dropCourse(@PathVariable("enrollmentId") Integer enrollmentId) {

        Enrollment droppedEnrollment = enrollmentService.dropCourse(enrollmentId);
        return new ResponseEntity<>(droppedEnrollment, HttpStatus.OK);
    }

    // GET Request: View all enrollments for a specific student
    // URL: http://localhost:8082/api/enrollments/student/1
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<Enrollment>> getEnrolledCourses(@PathVariable("studentId") Integer studentId) {

        List<Enrollment> enrollments = enrollmentService.getEnrolledCourses(studentId);
        return new ResponseEntity<>(enrollments, HttpStatus.OK);
    }
}