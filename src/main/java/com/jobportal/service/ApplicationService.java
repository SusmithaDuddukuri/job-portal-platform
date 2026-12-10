package com.jobportal.service;

import com.jobportal.entity.*;
import com.jobportal.repository.ApplicationRepository;
import com.jobportal.repository.JobRepository;
import com.jobportal.repository.JobSeekerProfileRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final JobRepository jobRepository;
    private final JobSeekerProfileRepository jobSeekerProfileRepository;

    public ApplicationService(ApplicationRepository applicationRepository,
                              JobRepository jobRepository,
                              JobSeekerProfileRepository jobSeekerProfileRepository) {
        this.applicationRepository = applicationRepository;
        this.jobRepository = jobRepository;
        this.jobSeekerProfileRepository = jobSeekerProfileRepository;
    }

    @Transactional
    public Application applyForJob(Long jobId, Long userId, String coverLetter, String resumeUrl) {
        if (applicationRepository.existsByJobIdAndUserId(jobId, userId)) {
            throw new RuntimeException("You have already applied for this job");
        }

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));
        if (!"ACTIVE".equals(job.getStatus())) {
            throw new RuntimeException("This job is no longer accepting applications");
        }

        JobSeekerProfile seeker = jobSeekerProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Job seeker profile not found"));

        Application application = new Application();
        application.setJob(job);
        application.setJobSeeker(seeker);
        application.setUser(seeker.getUser());
        application.setCoverLetter(coverLetter);
        application.setResumeUrl(resumeUrl != null ? resumeUrl : seeker.getResumeUrl());
        application.setStatus("PENDING");

        application = applicationRepository.save(application);

        job.setApplicationsCount(job.getApplicationsCount() + 1);
        jobRepository.save(job);

        return application;
    }

    public List<Application> getApplicationsByUser(Long userId) {
        return applicationRepository.findByUserIdOrderByAppliedAtDesc(userId);
    }

    public List<Application> getApplicationsByJob(Long jobId) {
        return applicationRepository.findByJobIdOrderByAppliedAtDesc(jobId);
    }

    @Transactional
    public Application updateStatus(Long applicationId, String status, Long employerUserId) {
        Application app = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        if (!app.getJob().getEmployer().getUser().getId().equals(employerUserId)) {
            throw new RuntimeException("Unauthorized");
        }

        app.setStatus(status);
        return applicationRepository.save(app);
    }

    public boolean hasApplied(Long jobId, Long userId) {
        return applicationRepository.existsByJobIdAndUserId(jobId, userId);
    }
}
