package com.cognizant.uams.repository;

import com.cognizant.uams.entity.AcademicRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AcademicRecordRepository extends JpaRepository<AcademicRecord, Integer> {
    // Custom Method: Find the complete academic history for a student
    List<AcademicRecord> findByStudentId(Integer studentId);
}