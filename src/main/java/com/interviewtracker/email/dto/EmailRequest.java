package com.interviewtracker.email.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class EmailRequest {

    @NotBlank(message = "Subject required")
    private String subject;

    @NotBlank(message = "Body required")
    private String body;

    @NotBlank(message = "Sender required")
    private String sender;
}
