package com.interviewtracker.email.processor;

import com.interviewtracker.ai.service.EmailRuleService;
import com.interviewtracker.email.dto.MockEmailDto;
import com.interviewtracker.email.dto.EmailRequest;
import com.interviewtracker.interview.model.Interview;
import com.interviewtracker.interview.service.InterviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EmailProcessor {

    private final EmailRuleService emailRuleService;
    private final InterviewService interviewService;

    public void process(EmailRequest request) {

        // ⭐ MockEmailDto object create with 3 params
        MockEmailDto email = new MockEmailDto(
                request.getSubject(),
                request.getBody(),
                request.getSender()
        );

        // 1. Rule-based interview detection
        boolean isInterviewMail = emailRuleService.isInterviewRelated(email);

        // 2. Agar interview related nahi hai → stop
        if (!isInterviewMail) {
            return;
        }

        // 3. Interview entity build
        Interview interview = Interview.builder()
                .subject(request.getSubject())
                .body(request.getBody())
                .sender(request.getSender())
                .status("RECEIVED")
                .build();

        // 4. DB save
        interviewService.save(interview);
    }
}
