package com.cognizant.uams.service;

import com.cognizant.uams.entity.Student;
import com.cognizant.uams.exception.ResourceNotFoundException;
import com.cognizant.uams.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // 1. Register a new student
    public Student registerStudent(Student student) {
        return studentRepository.save(student);
    }

    // 2. Get student details (Throws our custom exception if not found)
    public Student getStudentDetails(Integer studentId) {
        return studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + studentId));
    }

    // 3. Update an existing student's profile
    public Student updateProfile(Integer studentId, Student updatedStudent) {
        // Fetch the existing student (this also handles the not-found check)
        Student existingStudent = getStudentDetails(studentId);

        // Update the fields
        existingStudent.setName(updatedStudent.getName());
        existingStudent.setEmail(updatedStudent.getEmail());
        existingStudent.setContactNumber(updatedStudent.getContactNumber());
        existingStudent.setDepartment(updatedStudent.getDepartment());
        existingStudent.setEnrollmentYear(updatedStudent.getEnrollmentYear());

        // Save the changes
        return studentRepository.save(existingStudent);
    }
}