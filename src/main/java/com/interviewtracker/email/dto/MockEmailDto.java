package com.interviewtracker.email.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MockEmailDto {

    private String subject;
    private String body;
    private String sender;
}
