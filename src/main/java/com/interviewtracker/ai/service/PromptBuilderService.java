package com.interviewtracker.ai.service;

import org.springframework.stereotype.Service;

import com.interviewtracker.ai.dto.AiRequestDto;

@Service
public class PromptBuilderService {

    public String buildInterviewExtractionPrompt(AiRequestDto request) {

        return """
You are an information extraction engine.
You must return ONLY valid JSON.
Do not include explanations, markdown, or extra text.

Extract interview details from the email below.

Rules:
- If the email is NOT about an interview, set isInterview=false.
- Do NOT guess dates or times.
- If date or time is missing, return null.
- Allowed modes: Online, Offline, Phone.

JSON format:
{
  "isInterview": boolean,
  "company": string or null,
  "date": "yyyy-MM-dd" or null,
  "time": "HH:mm" or null,
  "mode": "Online | Offline | Phone" or null
}

Email:
Subject: %s
Body: %s
""".formatted(request.getSubject(), request.getBody());
    }
}
