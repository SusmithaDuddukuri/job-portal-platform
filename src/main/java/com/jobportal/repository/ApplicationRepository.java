package com.jobportal.repository;

import com.jobportal.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {

    @Query("SELECT a FROM Application a LEFT JOIN FETCH a.job j LEFT JOIN FETCH j.employer WHERE a.user.id = :userId ORDER BY a.appliedAt DESC")
    List<Application> findByUserIdOrderByAppliedAtDesc(@Param("userId") Long userId);

    @Query("SELECT a FROM Application a LEFT JOIN FETCH a.job LEFT JOIN FETCH a.user LEFT JOIN FETCH a.jobSeeker WHERE a.job.id = :jobId ORDER BY a.appliedAt DESC")
    List<Application> findByJobIdOrderByAppliedAtDesc(@Param("jobId") Long jobId);

    List<Application> findByJobSeekerIdOrderByAppliedAtDesc(Long jobSeekerId);

    Optional<Application> findByJobIdAndUserId(Long jobId, Long userId);

    boolean existsByJobIdAndUserId(Long jobId, Long userId);

    long countByJobId(Long jobId);

    long countByJobEmployerId(Long employerId);
}