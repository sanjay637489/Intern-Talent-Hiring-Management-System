package com.examly.springapp.service;

import com.examly.springapp.model.InterviewFeedback;
import com.examly.springapp.repository.InterviewFeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InterviewFeedbackServiceImpl implements InterviewFeedbackService {
    @Autowired
    private InterviewFeedbackRepository interviewFeedbackRepository;

    @Override
    public InterviewFeedback saveInterviewFeedback(InterviewFeedback interviewFeedback) {
        return interviewFeedbackRepository.save(interviewFeedback);
    }

    @Override
    public List<InterviewFeedback> getAllInterviewFeedbacks() {
        return interviewFeedbackRepository.findAll();
    }

    @Override
    public InterviewFeedback getInterviewFeedbackById(Long id) {
        return interviewFeedbackRepository.findById(id).orElse(null);
    }

    @Override
    public InterviewFeedback updateInterviewFeedback(Long id, InterviewFeedback interviewFeedback) {
        InterviewFeedback existing = interviewFeedbackRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setContent(interviewFeedback.getContent());
            existing.setIsInternal(interviewFeedback.getIsInternal());
            existing.setInterviewRound(interviewFeedback.getInterviewRound());
            return interviewFeedbackRepository.save(existing);
        }
        return null;
    }

    @Override
    public void deleteInterviewFeedback(Long id) {
        interviewFeedbackRepository.deleteById(id);
    }

    @Override
    public List<InterviewFeedback> getFeedbacksByJobApplication(Long applicationId) {
        return interviewFeedbackRepository.findByJobApplicationApplicationId(applicationId);
    }
}