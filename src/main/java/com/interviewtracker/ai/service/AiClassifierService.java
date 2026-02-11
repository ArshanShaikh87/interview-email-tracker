package com.interviewtracker.ai.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.interviewtracker.ai.dto.AiResponseDto;
import com.interviewtracker.email.dto.MockEmailDto;
import com.interviewtracker.interview.model.Interview;

import org.springframework.stereotype.Service;

@Service
public class AiClassifierService {

    private final AiHttpClientService aiHttpClientService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public AiClassifierService(AiHttpClientService aiHttpClientService) {
        this.aiHttpClientService = aiHttpClientService;
    }

    public Interview classify(MockEmailDto email) {

        try {
            String prompt = "Classify interview email";

            String aiRawResponse = aiHttpClientService.callAi(prompt);

            // 🔍 DEBUG
            System.out.println("AI RAW RESPONSE: " + aiRawResponse);

            AiResponseDto aiResponse =
                    objectMapper.readValue(aiRawResponse, AiResponseDto.class);

            System.out.println("AI isInterview = " + aiResponse.isInterview());

            if (!aiResponse.isInterview()) {
                return null;
            }

            Interview interview = new Interview();
            interview.setCompany(aiResponse.getCompany());
            interview.setDate(aiResponse.getDate());
            interview.setTime(aiResponse.getTime());
            interview.setMode(aiResponse.getMode());

            return interview;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
