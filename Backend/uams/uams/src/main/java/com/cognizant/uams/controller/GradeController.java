package com.cognizant.uams.controller;

import com.cognizant.uams.entity.Grade;
import com.cognizant.uams.service.GradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grades")
public class GradeController {

    @Autowired
    private GradeService gradeService;

    // POST Request: Faculty submits a new grade for a student
    // URL: http://localhost:8082/api/grades/submit
    @PostMapping("/submit")
    public ResponseEntity<Grade> submitGrade(@RequestBody Grade grade) {
        Grade savedGrade = gradeService.submitGrade(grade);
        return new ResponseEntity<>(savedGrade, HttpStatus.CREATED);
    }

    // PUT Request: Faculty updates an existing grade (e.g., if there was a typo)
    // URL: http://localhost:8082/api/grades/update/{gradeId}
    @PutMapping("/update/{gradeId}")
    public ResponseEntity<Grade> updateGrade(@PathVariable("gradeId") Integer gradeId, @RequestBody Grade grade) {
        Grade updatedGrade = gradeService.updateGrade(gradeId, grade);
        return new ResponseEntity<>(updatedGrade, HttpStatus.OK);
    }

    // GET Request: Faculty views all grades they have submitted for a specific course
    // URL: http://localhost:8082/api/grades/course/{courseId}
    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<Grade>> getGradesByCourse(@PathVariable("courseId") Integer courseId) {
        List<Grade> grades = gradeService.getGradesByCourse(courseId);
        return new ResponseEntity<>(grades, HttpStatus.OK);
    }
}