package com.interviewtracker.interview.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "interviews")
public class Interview {

    @Id
    private String id;

    // Email basic info
    private String subject;
    private String body;
    private String sender;

    // Extracted interview details (AI / rules)
    private String company;
    private String date;
    private String time;
    private String mode; // online / offline

    // System status
    private String status;
}
