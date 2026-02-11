package com.interviewtracker.ai.service;

import org.springframework.stereotype.Service;

import com.interviewtracker.email.dto.MockEmailDto;

@Service
public class EmailRuleService {

    public boolean isInterviewRelated(MockEmailDto email) {

        if (email == null) return false;

        String subject = email.getSubject() == null ? "" : email.getSubject().toLowerCase();
        String body = email.getBody() == null ? "" : email.getBody().toLowerCase();
        String sender = email.getSender() == null ? "" : email.getSender().toLowerCase();

        String text = subject + " " + body;

        return text.contains("interview")
                || sender.contains("hr")
                || sender.contains("recruit");
    }
}
