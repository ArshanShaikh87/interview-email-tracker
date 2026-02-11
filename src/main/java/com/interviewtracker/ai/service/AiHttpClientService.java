package com.interviewtracker.ai.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class AiHttpClientService {

    @Value("${ai.enabled}")
    private boolean aiEnabled;

    public String callAi(String prompt) {

        if (!aiEnabled) {
            return null;
        }

        // 🔒 Simulation mode (SAFE, ZERO COST)
        return """
        {

            "isInterview": true,
            "company": "Simulated AI Corp",
            "date": "2026-02-20",
            "time": "10:00",
            "mode": "Online"
         }
        """;
    }
}
