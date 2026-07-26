package com.cognizant.uams.repository;

import com.cognizant.uams.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Integer> {
    // Custom Method: Find all enrollments for a specific student
    List<Enrollment> findByStudentId(Integer studentId);
}