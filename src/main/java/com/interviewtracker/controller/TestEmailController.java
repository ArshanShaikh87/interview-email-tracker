package com.interviewtracker.controller;

import com.interviewtracker.ai.service.AiClassifierService;
import com.interviewtracker.ai.service.EmailRuleService;
import com.interviewtracker.email.dto.MockEmailDto;
import com.interviewtracker.interview.model.Interview;
import com.interviewtracker.interview.service.InterviewService;
import com.interviewtracker.service.InterviewValidationService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/test")
public class TestEmailController {

    private final EmailRuleService ruleService;
    private final AiClassifierService aiService;
    private final InterviewService interviewService;
    private final InterviewValidationService validationService;

    public TestEmailController(
            EmailRuleService ruleService,
            AiClassifierService aiService,
            InterviewService interviewService,
            InterviewValidationService validationService
    ) {
        this.ruleService = ruleService;
        this.aiService = aiService;
        this.interviewService = interviewService;
        this.validationService = validationService;
    }

    @PostMapping("/email")
    public String testEmail(@RequestBody MockEmailDto email) {

        // 1️⃣ RULE CHECK (CHEAP)
        if (!ruleService.isInterviewRelated(email)) {
            return "Not an interview details";
        }

        // 2️⃣ AI CLASSIFICATION
        Interview interview = aiService.classify(email);

        if (interview == null) {
            return "Not an interview email";
        }

        // 3️⃣ VALIDATION
        if (!validationService.isValid(interview)) {
            return "Interview data invalid - not saved";
        }

        // 4️⃣ SAVE
        interviewService.save(interview);
        return "Interview detected & saved";
    }
}
