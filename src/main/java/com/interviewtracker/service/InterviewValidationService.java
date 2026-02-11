package com.interviewtracker.service;

import org.springframework.stereotype.Service;

import com.interviewtracker.interview.model.Interview;

import java.time.LocalDate;
import java.time.LocalTime;

@Service
public class InterviewValidationService {

    public boolean isValid(Interview interview) {

        if (interview == null) {
            return false;
        }

        // Company must not be empty
        if (interview.getCompany() == null || interview.getCompany().isBlank()) {
            return false;
        }

        // Date must be valid ISO format (yyyy-MM-dd)
        if (!isValidDate(interview.getDate())) {
            return false;
        }

        // Time must be valid HH:mm
        if (!isValidTime(interview.getTime())) {
            return false;
        }

        // Mode must be allowed
        if (!isValidMode(interview.getMode())) {
            return false;
        }

        return true;
    }

    private boolean isValidDate(String date) {
        try {
            LocalDate.parse(date);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private boolean isValidTime(String time) {
        try {
            LocalTime.parse(time);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private boolean isValidMode(String mode) {
        if (mode == null) return false;

        return mode.equalsIgnoreCase("Online")
                || mode.equalsIgnoreCase("Offline")
                || mode.equalsIgnoreCase("Phone");
    }
}
