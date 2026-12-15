
package com.abhi.jobtracker.controller;

// import java.util.List;

import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.web.bind.annotation.*;

import com.abhi.jobtracker.entity.JobApplication;
import com.abhi.jobtracker.enums.JobStatus;
import com.abhi.jobtracker.service.JobApplicationService;
import jakarta.validation.Valid;

// import org.springframework.data.web.PagedModel;
// import org.springframework.data.web.PageableDefault;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@RestController
@RequestMapping("/api/applications")
public class JobApplicationController {

    private final JobApplicationService jobApplicationService;

    // Constructor injection
    public JobApplicationController(JobApplicationService jobApplicationService) {
        this.jobApplicationService = jobApplicationService;
    }

    // Add a job application
    @PostMapping
    public JobApplication addApplication(@Valid@RequestBody JobApplication jobApplication) {
        return jobApplicationService.addJobApplication(jobApplication);
    }

    // Get all applications
    @GetMapping
public PagedModel<JobApplication> getApplications(
        @RequestParam(required = false) JobStatus status,
        @PageableDefault(size = 10, sort = "appliedDate", direction = Sort.Direction.DESC) Pageable pageable) {
    return new PagedModel<>(jobApplicationService.getApplications(status, pageable));
}

    // Get application by ID
    @GetMapping("/{id}")
    public JobApplication getApplicationById(@PathVariable Long id) {
        return jobApplicationService.getApplicationById(id);
    }

    // Delete application
    @DeleteMapping("/{id}")
    public void deleteApplication(@PathVariable Long id) {
        jobApplicationService.deleteApplication(id);
    }

    //Update PUT
    @PutMapping("/{id}")
    public JobApplication updateApplication(@PathVariable Long id,@Valid @RequestBody JobApplication jobApplication) {
        return jobApplicationService.updateApplication(id,jobApplication);
    }
}
