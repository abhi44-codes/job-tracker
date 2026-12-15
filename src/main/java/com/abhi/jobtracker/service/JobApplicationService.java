package com.abhi.jobtracker.service;

import java.time.LocalDate;
// import java.util.List;

import org.springframework.stereotype.Service;

import com.abhi.jobtracker.entity.JobApplication;
import com.abhi.jobtracker.enums.JobStatus;
import com.abhi.jobtracker.exception.ResourceNotFoundException;
import com.abhi.jobtracker.repository.JobApplicationRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class JobApplicationService {

    private final JobApplicationRepository jobApplicationRepository;

    // Constructor injection
    public JobApplicationService(JobApplicationRepository jobApplicationRepository) {
        this.jobApplicationRepository = jobApplicationRepository;
    }

    // Add a job application
    public JobApplication addJobApplication(JobApplication jobApplication) {
        if (jobApplication.getStatus() == null) {
            jobApplication.setStatus(JobStatus.APPLIED);
        }
        if (jobApplication.getAppliedDate() == null) {
            jobApplication.setAppliedDate(LocalDate.now());
        }
        return jobApplicationRepository.save(jobApplication);
    }

    // Get all job applications
    public Page<JobApplication> getApplications(JobStatus status, Pageable pageable) {
        if (status != null) {
            return jobApplicationRepository.findByStatus(status, pageable);
        }
        return jobApplicationRepository.findAll(pageable);
    }

    // Get application by ID
    public JobApplication getApplicationById(Long id) {
        return jobApplicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found with id: " + id));
    }

    // Delete application
    public void deleteApplication(Long id) {
        jobApplicationRepository.deleteById(id);
    }

    // Update an existing job application
    public JobApplication updateApplication(Long id, JobApplication updated) {
        JobApplication existing = getApplicationById(id);

        existing.setCompany(updated.getCompany());
        existing.setRole(updated.getRole());
        existing.setLink(updated.getLink());
        existing.setNotes(updated.getNotes());

        if (updated.getStatus() != null) {
            existing.setStatus(updated.getStatus());
        }
        if (updated.getAppliedDate() != null) {
            existing.setAppliedDate(updated.getAppliedDate());
        }

        return jobApplicationRepository.save(existing);
    }
}
