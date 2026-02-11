package com.interviewtracker.ai.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AiResponseDto {

    @JsonProperty("isInterview")
    private boolean isInterview;

    private String company;
    private String date;
    private String time;
    private String mode;

    public boolean isInterview() {
        return isInterview;
    }

    public void setInterview(boolean interview) {
        this.isInterview = interview;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }
}
