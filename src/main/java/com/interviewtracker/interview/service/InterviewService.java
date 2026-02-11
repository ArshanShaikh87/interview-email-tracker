package com.interviewtracker.interview.service;

import com.interviewtracker.interview.model.Interview;
import com.interviewtracker.interview.repository.InterviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InterviewService {

    private final InterviewRepository repository;

    public void save(Interview interview) {
        repository.save(interview);
    }
}
