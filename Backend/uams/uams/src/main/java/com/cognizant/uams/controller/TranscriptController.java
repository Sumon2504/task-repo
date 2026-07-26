package com.cognizant.uams.controller;

import com.cognizant.uams.entity.AcademicRecord;
import com.cognizant.uams.service.TranscriptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/transcripts")
public class TranscriptController {

    @Autowired
    private TranscriptService transcriptService;

    // GET Request: Retrieve the raw list of historical academic records for a student
    // URL: http://localhost:8082/api/transcripts/{studentId}/raw
    @GetMapping("/{studentId}/raw")
    public ResponseEntity<List<AcademicRecord>> getAcademicRecord(@PathVariable("studentId") Integer studentId) {
        List<AcademicRecord> records = transcriptService.getAcademicRecord(studentId);
        return new ResponseEntity<>(records, HttpStatus.OK);
    }

    // GET Request: Generate a beautifully formatted transcript summary
    // URL: http://localhost:8082/api/transcripts/{studentId}/summary
    @GetMapping("/{studentId}/summary")
    public ResponseEntity<Map<String, Object>> generateTranscript(@PathVariable("studentId") Integer studentId) {
        Map<String, Object> transcriptSummary = transcriptService.generateTranscript(studentId);
        return new ResponseEntity<>(transcriptSummary, HttpStatus.OK);
    }
}