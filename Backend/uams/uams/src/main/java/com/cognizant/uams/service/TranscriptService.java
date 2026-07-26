package com.cognizant.uams.service;

import com.cognizant.uams.entity.AcademicRecord;
import com.cognizant.uams.entity.Student;
import com.cognizant.uams.repository.AcademicRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TranscriptService {

    @Autowired
    private AcademicRecordRepository academicRecordRepository;

    @Autowired
    private StudentService studentService;

    // 1. Get raw academic record
    public List<AcademicRecord> getAcademicRecord(Integer studentId) {
        // Validate that the student exists
        studentService.getStudentDetails(studentId);
        return academicRecordRepository.findByStudentId(studentId);
    }

    // 2. Generate a formatted Transcript summary
    public Map<String, Object> generateTranscript(Integer studentId) {
        Student student = studentService.getStudentDetails(studentId);
        List<AcademicRecord> records = academicRecordRepository.findByStudentId(studentId);

        // Bundle the data together
        Map<String, Object> transcript = new HashMap<>();
        transcript.put("Student Name", student.getName());
        transcript.put("Student ID", student.getStudentId());
        transcript.put("Department", student.getDepartment());
        transcript.put("Total Courses Completed", records.size());
        transcript.put("Grades", records);

        return transcript;
    }
}