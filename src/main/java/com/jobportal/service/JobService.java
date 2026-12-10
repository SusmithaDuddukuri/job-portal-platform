package com.jobportal.service;

import com.jobportal.entity.EmployerProfile;
import com.jobportal.entity.Job;
import com.jobportal.repository.EmployerProfileRepository;
import com.jobportal.repository.JobRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class JobService {

    private final JobRepository jobRepository;
    private final EmployerProfileRepository employerProfileRepository;

    public JobService(JobRepository jobRepository, EmployerProfileRepository employerProfileRepository) {
        this.jobRepository = jobRepository;
        this.employerProfileRepository = employerProfileRepository;
    }

    public List<Job> getAllActiveJobs() {
        return jobRepository.findByStatusOrderByCreatedAtDesc("ACTIVE");
    }

    public List<Job> searchJobs(String keyword, String location, String jobType, String experienceLevel) {
        return jobRepository.searchJobs(
                emptyToNull(keyword),
                emptyToNull(location),
                emptyToNull(jobType),
                emptyToNull(experienceLevel)
        );
    }

    public Job getJobById(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));
    }

    @Transactional
    public Job getJobByIdAndIncrementViews(Long id) {
        Job job = getJobById(id);
        job.setViews(job.getViews() + 1);
        return jobRepository.save(job);
    }

    public List<Job> getJobsByEmployer(Long employerId) {
        return jobRepository.findByEmployerIdOrderByCreatedAtDesc(employerId);
    }

    @Transactional
    public Job createJob(Job job, Long employerUserId) {
        EmployerProfile employer = employerProfileRepository.findByUserId(employerUserId)
                .orElseThrow(() -> new RuntimeException("Employer profile not found"));
        job.setEmployer(employer);
        job.setStatus("ACTIVE");
        return jobRepository.save(job);
    }

    @Transactional
    public Job updateJob(Long jobId, Job updated, Long employerUserId) {
        Job job = getJobById(jobId);
        if (!job.getEmployer().getUser().getId().equals(employerUserId)) {
            throw new RuntimeException("Unauthorized");
        }
        job.setTitle(updated.getTitle());
        job.setDescription(updated.getDescription());
        job.setRequirements(updated.getRequirements());
        job.setResponsibilities(updated.getResponsibilities());
        job.setLocation(updated.getLocation());
        job.setJobType(updated.getJobType());
        job.setExperienceLevel(updated.getExperienceLevel());
        job.setSalaryMin(updated.getSalaryMin());
        job.setSalaryMax(updated.getSalaryMax());
        job.setCurrency(updated.getCurrency());
        job.setPositions(updated.getPositions());
        job.setStatus(updated.getStatus());
        return jobRepository.save(job);
    }

    @Transactional
    public void deleteJob(Long jobId, Long employerUserId) {
        Job job = getJobById(jobId);
        if (!job.getEmployer().getUser().getId().equals(employerUserId)) {
            throw new RuntimeException("Unauthorized");
        }
        jobRepository.delete(job);
    }

    @Transactional
    public void closeJob(Long jobId, Long employerUserId) {
        Job job = getJobById(jobId);
        if (!job.getEmployer().getUser().getId().equals(employerUserId)) {
            throw new RuntimeException("Unauthorized");
        }
        job.setStatus("CLOSED");
        jobRepository.save(job);
    }

    private String emptyToNull(String s) {
        return (s == null || s.trim().isEmpty()) ? null : s.trim();
    }
}
