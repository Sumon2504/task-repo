package com.cognizant.uams.controller;

import com.cognizant.uams.entity.Student;
import com.cognizant.uams.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // POST Request to register a student
    // URL: http://localhost:8082/api/students/register
    @PostMapping("/register")
    public ResponseEntity<Student> registerStudent(@RequestBody Student student) {
        Student savedStudent = studentService.registerStudent(student);
        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
    }

    // GET Request to fetch a student's details
    // URL: http://localhost:8082/api/students/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentDetails(@PathVariable("id") Integer studentId) {
        Student student = studentService.getStudentDetails(studentId);
        return new ResponseEntity<>(student, HttpStatus.OK);
    }

    // PUT Request to update a student's profile
    // URL: http://localhost:8082/api/students/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<Student> updateProfile(@PathVariable("id") Integer studentId, @RequestBody Student student) {
        Student updatedStudent = studentService.updateProfile(studentId, student);
        return new ResponseEntity<>(updatedStudent, HttpStatus.OK);
    }
}