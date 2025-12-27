package com.examly.springapp.controller;

import com.examly.springapp.model.JobPosition;
import com.examly.springapp.service.JobPositionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/job-positions")
public class JobPositionController {
    @Autowired
    private JobPositionService jobPositionService;

    @PostMapping
    public ResponseEntity<JobPosition> createJobPosition(@RequestBody JobPosition jobPosition) {
        JobPosition savedJobPosition = jobPositionService.saveJobPosition(jobPosition);
        return new ResponseEntity<>(savedJobPosition, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<JobPosition>> getAllJobPositions() {
        List<JobPosition> jobPositions = jobPositionService.getAllJobPositions();
        return ResponseEntity.ok(jobPositions);
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobPosition> getJobPositionById(@PathVariable Long id) {
        JobPosition jobPosition = jobPositionService.getJobPositionById(id);
        return jobPosition != null ? ResponseEntity.ok(jobPosition) : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobPosition> updateJobPosition(@PathVariable Long id, @RequestBody JobPosition jobPosition) {
        JobPosition updatedJobPosition = jobPositionService.updateJobPosition(id, jobPosition);
        return updatedJobPosition != null ? ResponseEntity.ok(updatedJobPosition) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJobPosition(@PathVariable Long id) {
        jobPositionService.deleteJobPosition(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<JobPosition>> searchJobPositions(@PathVariable String keyword) {
        List<JobPosition> jobPositions = jobPositionService.searchJobPositions(keyword);
        return ResponseEntity.ok(jobPositions);
    }
}