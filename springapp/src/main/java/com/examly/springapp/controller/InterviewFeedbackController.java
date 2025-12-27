package com.examly.springapp.controller;

import com.examly.springapp.model.InterviewFeedback;
import com.examly.springapp.service.InterviewFeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/interview-feedbacks")
public class InterviewFeedbackController {
    @Autowired
    private InterviewFeedbackService interviewFeedbackService;

    @PostMapping
    public ResponseEntity<InterviewFeedback> createInterviewFeedback(@RequestBody InterviewFeedback interviewFeedback) {
        InterviewFeedback savedInterviewFeedback = interviewFeedbackService.saveInterviewFeedback(interviewFeedback);
        return new ResponseEntity<>(savedInterviewFeedback, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<InterviewFeedback>> getAllInterviewFeedbacks() {
        List<InterviewFeedback> interviewFeedbacks = interviewFeedbackService.getAllInterviewFeedbacks();
        return ResponseEntity.ok(interviewFeedbacks);
    }

    @GetMapping("/{id}")
    public ResponseEntity<InterviewFeedback> getInterviewFeedbackById(@PathVariable Long id) {
        InterviewFeedback interviewFeedback = interviewFeedbackService.getInterviewFeedbackById(id);
        return interviewFeedback != null ? ResponseEntity.ok(interviewFeedback) : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<InterviewFeedback> updateInterviewFeedback(@PathVariable Long id, @RequestBody InterviewFeedback interviewFeedback) {
        InterviewFeedback updatedInterviewFeedback = interviewFeedbackService.updateInterviewFeedback(id, interviewFeedback);
        return updatedInterviewFeedback != null ? ResponseEntity.ok(updatedInterviewFeedback) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInterviewFeedback(@PathVariable Long id) {
        interviewFeedbackService.deleteInterviewFeedback(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/application/{applicationId}")
    public ResponseEntity<List<InterviewFeedback>> getFeedbacksByJobApplication(@PathVariable Long applicationId) {
        List<InterviewFeedback> feedbacks = interviewFeedbackService.getFeedbacksByJobApplication(applicationId);
        return ResponseEntity.ok(feedbacks);
    }
}