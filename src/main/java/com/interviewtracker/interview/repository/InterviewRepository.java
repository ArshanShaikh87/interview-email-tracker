package com.interviewtracker.interview.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.interviewtracker.interview.model.Interview;

public interface InterviewRepository extends MongoRepository<Interview, String> {
}
