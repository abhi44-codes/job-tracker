package com.abhi.jobtracker.controller;

import java.util.List;
import org.springframework.web.bind.annotation.RestController;

import com.abhi.jobtracker.entity.InterviewRound;
import com.abhi.jobtracker.service.InterviewRoundService;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/api/applications/{applicationId}/rounds")
public class InterviewRoundController {
    
    private final InterviewRoundService interviewRoundService;

    public InterviewRoundController(InterviewRoundService interviewRoundService){
        this.interviewRoundService = interviewRoundService;
    }

     @PostMapping
    public InterviewRound addRound(@PathVariable Long applicationId,
                                   @Valid @RequestBody InterviewRound round) {
        return interviewRoundService.addRound(applicationId, round);
    }

    @GetMapping
    public List<InterviewRound> getRounds(@PathVariable Long applicationId) {
        return interviewRoundService.getRounds(applicationId);
    }
}
