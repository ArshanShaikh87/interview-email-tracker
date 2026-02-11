package com.interviewtracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class InterviewEmailTrackerApplication {

    public static void main(String[] args) {
        SpringApplication.run(InterviewEmailTrackerApplication.class, args);
    }
}
