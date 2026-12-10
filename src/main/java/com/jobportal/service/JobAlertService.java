package com.jobportal.service;

import com.jobportal.entity.JobAlert;
import com.jobportal.entity.User;
import com.jobportal.repository.JobAlertRepository;
import com.jobportal.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class JobAlertService {

    private final JobAlertRepository jobAlertRepository;
    private final UserRepository userRepository;

    public JobAlertService(JobAlertRepository jobAlertRepository, UserRepository userRepository) {
        this.jobAlertRepository = jobAlertRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public JobAlert createAlert(Long userId, JobAlert alert) {
        User user = userRepository.findById(userId).orElseThrow();
        alert.setUser(user);
        alert.setIsActive(true);
        return jobAlertRepository.save(alert);
    }

    public List<JobAlert> getAlertsByUser(Long userId) {
        return jobAlertRepository.findByUserId(userId);
    }

    @Transactional
    public void deleteAlert(Long alertId, Long userId) {
        JobAlert alert = jobAlertRepository.findById(alertId).orElseThrow();
        if (!alert.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized");
        }
        jobAlertRepository.delete(alert);
    }

    @Transactional
    public void toggleAlert(Long alertId, Long userId) {
        JobAlert alert = jobAlertRepository.findById(alertId).orElseThrow();
        if (!alert.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized");
        }
        alert.setIsActive(!alert.getIsActive());
        jobAlertRepository.save(alert);
    }
}
