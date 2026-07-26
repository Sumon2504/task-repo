package com.cognizant.uams.repository;

import com.cognizant.uams.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Integer> {
    // Custom Method: Spring writes the SQL to find courses by the semesterOffered column!
    List<Course> findBySemesterOffered(String semesterOffered);
}