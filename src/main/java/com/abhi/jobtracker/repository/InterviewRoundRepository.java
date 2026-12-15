package com.abhi.jobtracker.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhi.jobtracker.entity.InterviewRound;

public interface InterviewRoundRepository extends JpaRepository<InterviewRound,Long> {
    List<InterviewRound> findByJobApplicationId(Long applicationId);
}
