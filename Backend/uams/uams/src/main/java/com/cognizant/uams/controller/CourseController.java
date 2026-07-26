package com.cognizant.uams.controller;

import com.cognizant.uams.entity.Course;
import com.cognizant.uams.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    // POST Request: Add a brand new course to the catalog
    // URL: http://localhost:8082/api/courses/add
    @PostMapping("/add")
    public ResponseEntity<Course> addCourse(@RequestBody Course course) {
        Course savedCourse = courseService.addCourse(course);
        return new ResponseEntity<>(savedCourse, HttpStatus.CREATED);
    }

    // PUT Request: Update an existing course (e.g., change credit hours)
    // URL: http://localhost:8082/api/courses/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<Course> updateCourse(@PathVariable("id") Integer courseId, @RequestBody Course course) {
        Course updatedCourse = courseService.updateCourse(courseId, course);
        return new ResponseEntity<>(updatedCourse, HttpStatus.OK);
    }

    // GET Request: Get the details of one specific course
    // URL: http://localhost:8082/api/courses/details/{id}
    @GetMapping("/details/{id}")
    public ResponseEntity<Course> getCourseDetails(@PathVariable("id") Integer courseId) {
        Course course = courseService.getCourseDetails(courseId);
        return new ResponseEntity<>(course, HttpStatus.OK);
    }

    // GET Request: Get a list of all courses offered in a specific semester
    // URL: http://localhost:8082/api/courses/semester/{semester}
    @GetMapping("/semester/{semester}")
    public ResponseEntity<List<Course>> listCoursesBySemester(@PathVariable("semester") String semester) {
        List<Course> courses = courseService.listCoursesBySemester(semester);
        return new ResponseEntity<>(courses, HttpStatus.OK);
    }
}