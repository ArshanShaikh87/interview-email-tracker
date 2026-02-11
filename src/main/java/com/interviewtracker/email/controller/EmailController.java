package com.interviewtracker.email.controller;

import com.interviewtracker.email.dto.EmailRequest;
import com.interviewtracker.email.service.EmailIngestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
@RequiredArgsConstructor
public class EmailController {

    private final EmailIngestService ingestService;

    @PostMapping("/ingest")
    public ResponseEntity<String> ingestEmail(
            @Valid @RequestBody EmailRequest request
    ) {
        ingestService.ingest(request);
        return ResponseEntity.ok("Email received for processing");
    }
}
