package com.jobportal.service;

import com.jobportal.entity.EmployerProfile;
import com.jobportal.repository.EmployerProfileRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmployerService {

    private final EmployerProfileRepository employerProfileRepository;

    public EmployerService(EmployerProfileRepository employerProfileRepository) {
        this.employerProfileRepository = employerProfileRepository;
    }

    public EmployerProfile getByUserId(Long userId) {
        return employerProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Employer profile not found"));
    }

    @Transactional
    public EmployerProfile updateProfile(Long userId, EmployerProfile updated) {
        EmployerProfile profile = getByUserId(userId);
        profile.setCompanyName(updated.getCompanyName());
        profile.setCompanyDescription(updated.getCompanyDescription());
        profile.setCompanyWebsite(updated.getCompanyWebsite());
        profile.setIndustry(updated.getIndustry());
        profile.setCompanySize(updated.getCompanySize());
        profile.setLocation(updated.getLocation());
        return employerProfileRepository.save(profile);
    }
}
