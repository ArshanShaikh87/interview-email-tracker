package com.interviewtracker.email.service;

import com.interviewtracker.email.dto.EmailRequest;
import com.interviewtracker.email.processor.EmailProcessor;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailIngestService {

    private final EmailProcessor emailProcessor;

    @Async
    public void ingest(EmailRequest request) {
        emailProcessor.process(request);
    }
}
