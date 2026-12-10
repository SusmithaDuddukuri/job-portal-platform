package com.jobportal.service;

import com.jobportal.entity.JobSeekerProfile;
import com.jobportal.repository.JobSeekerProfileRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class JobSeekerService {

    private final JobSeekerProfileRepository jobSeekerProfileRepository;

    public JobSeekerService(JobSeekerProfileRepository jobSeekerProfileRepository) {
        this.jobSeekerProfileRepository = jobSeekerProfileRepository;
    }

    public JobSeekerProfile getByUserId(Long userId) {
        return jobSeekerProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Profile not found"));
    }

    @Transactional
    public JobSeekerProfile updateProfile(Long userId, JobSeekerProfile updated) {
        JobSeekerProfile profile = getByUserId(userId);
        profile.setHeadline(updated.getHeadline());
        profile.setSummary(updated.getSummary());
        profile.setSkills(updated.getSkills());
        profile.setExperience(updated.getExperience());
        profile.setEducation(updated.getEducation());
        profile.setCertifications(updated.getCertifications());
        profile.setLocation(updated.getLocation());
        profile.setExpectedSalary(updated.getExpectedSalary());
        profile.setIsOpenToWork(updated.getIsOpenToWork());
        if (updated.getResumeUrl() != null) {
            profile.setResumeUrl(updated.getResumeUrl());
        }
        return jobSeekerProfileRepository.save(profile);
    }

    public List<JobSeekerProfile> searchCandidates(String keyword, String location) {
        return jobSeekerProfileRepository.searchCandidates(
                emptyToNull(keyword), emptyToNull(location));
    }

    private String emptyToNull(String s) {
        return (s == null || s.trim().isEmpty()) ? null : s.trim();
    }
}
