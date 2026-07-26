package com.cognizant.uams.service;

import com.cognizant.uams.entity.Course;
import com.cognizant.uams.exception.ResourceNotFoundException;
import com.cognizant.uams.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    // 1. Add a new course
    public Course addCourse(Course course) {
        return courseRepository.save(course);
    }

    // 2. Get course details
    public Course getCourseDetails(Integer courseId) {
        return courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with ID: " + courseId));
    }

    // 3. Update a course
    public Course updateCourse(Integer courseId, Course updatedCourse) {
        Course existingCourse = getCourseDetails(courseId);

        existingCourse.setCourseName(updatedCourse.getCourseName());
        existingCourse.setCredits(updatedCourse.getCredits());
        existingCourse.setDepartment(updatedCourse.getDepartment());
        existingCourse.setSemesterOffered(updatedCourse.getSemesterOffered());

        return courseRepository.save(existingCourse);
    }

    // 4. List all courses for a specific semester
    public List<Course> listCoursesBySemester(String semester) {
        return courseRepository.findBySemesterOffered(semester);
    }
}