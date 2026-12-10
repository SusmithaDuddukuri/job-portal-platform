package com.jobportal.repository;

import com.jobportal.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {

    @Query("SELECT j FROM Job j LEFT JOIN FETCH j.employer WHERE j.status = :status ORDER BY j.createdAt DESC")
    List<Job> findByStatusOrderByCreatedAtDesc(@Param("status") String status);

    @Query("SELECT j FROM Job j LEFT JOIN FETCH j.employer WHERE j.employer.id = :employerId ORDER BY j.createdAt DESC")
    List<Job> findByEmployerIdOrderByCreatedAtDesc(@Param("employerId") Long employerId);

    @Query("SELECT j FROM Job j LEFT JOIN FETCH j.employer WHERE j.status = 'ACTIVE' AND " +
           "(:keyword IS NULL OR LOWER(j.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(j.description) LIKE LOWER(CONCAT('%', :keyword, '%'))) AND " +
           "(:location IS NULL OR LOWER(j.location) LIKE LOWER(CONCAT('%', :location, '%'))) AND " +
           "(:jobType IS NULL OR j.jobType = :jobType) AND " +
           "(:experienceLevel IS NULL OR j.experienceLevel = :experienceLevel) " +
           "ORDER BY j.createdAt DESC")
    List<Job> searchJobs(@Param("keyword") String keyword,
                         @Param("location") String location,
                         @Param("jobType") String jobType,
                         @Param("experienceLevel") String experienceLevel);

    long countByEmployerId(Long employerId);
    long countByEmployerIdAndStatus(Long employerId, String status);
}