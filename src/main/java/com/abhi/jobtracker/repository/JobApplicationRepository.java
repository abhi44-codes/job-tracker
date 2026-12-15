package com.abhi.jobtracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhi.jobtracker.entity.JobApplication;
import com.abhi.jobtracker.enums.JobStatus;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
public interface JobApplicationRepository extends JpaRepository<JobApplication,Long>{
    Page<JobApplication> findByStatus(JobStatus status, Pageable pageable);
}
