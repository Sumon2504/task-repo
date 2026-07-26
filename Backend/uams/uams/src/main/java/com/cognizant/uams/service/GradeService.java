package com.cognizant.uams.service;

import com.cognizant.uams.entity.Grade;
import com.cognizant.uams.exception.ResourceNotFoundException;
import com.cognizant.uams.repository.GradeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GradeService {

    @Autowired
    private GradeRepository gradeRepository;

    @Autowired
    private StudentService studentService;

    @Autowired
    private CourseService courseService;

    // 1. Submit a new grade
    public Grade submitGrade(Grade grade) {
        // Validate student and course
        studentService.getStudentDetails(grade.getStudentId());
        courseService.getCourseDetails(grade.getCourseId());

        return gradeRepository.save(grade);
    }

    // 2. Update an existing grade
    public Grade updateGrade(Integer gradeId, Grade updatedGrade) {
        Grade existingGrade = gradeRepository.findById(gradeId)
                .orElseThrow(() -> new ResourceNotFoundException("Grade record not found with ID: " + gradeId));

        existingGrade.setGrade(updatedGrade.getGrade());
        existingGrade.setRemarks(updatedGrade.getRemarks());

        return gradeRepository.save(existingGrade);
    }

    // 3. Get all grades for a specific course
    public List<Grade> getGradesByCourse(Integer courseId) {
        // Validate course exists
        courseService.getCourseDetails(courseId);
        return gradeRepository.findByCourseId(courseId);
    }
}