package com.abhi.jobtracker.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.abhi.jobtracker.entity.InterviewRound;
import com.abhi.jobtracker.entity.JobApplication;
import com.abhi.jobtracker.enums.RoundResult;
import com.abhi.jobtracker.repository.InterviewRoundRepository;

@Service
public class InterviewRoundService {
    private final InterviewRoundRepository interviewRoundRepository;
    private final JobApplicationService jobApplicationService;

    public InterviewRoundService(InterviewRoundRepository interviewRoundRepository,JobApplicationService jobApplicationService){
        this.interviewRoundRepository = interviewRoundRepository;
        this.jobApplicationService = jobApplicationService;
    }
    public InterviewRound addRound(Long applicationId,InterviewRound round){
        JobApplication application = jobApplicationService.getApplicationById(applicationId);
        round.setJobApplication(application);
        if(round.getResult() == null){
            round.setResult(RoundResult.PENDING);
        }
        return interviewRoundRepository.save(round);
    }

     public List<InterviewRound> getRounds(Long applicationId) {
        jobApplicationService.getApplicationById(applicationId); // application na mile to 404
        return interviewRoundRepository.findByJobApplicationId(applicationId);
    }
}
