package com.jobportal.repository;

import com.jobportal.entity.JobSeekerProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JobSeekerProfileRepository extends JpaRepository<JobSeekerProfile, Long> {
    Optional<JobSeekerProfile> findByUserId(Long userId);

    @Query("SELECT j FROM JobSeekerProfile j WHERE " +
           "(:keyword IS NULL OR LOWER(j.skills) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(j.headline) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(j.summary) LIKE LOWER(CONCAT('%', :keyword, '%'))) AND " +
           "(:location IS NULL OR LOWER(j.location) LIKE LOWER(CONCAT('%', :location, '%'))) AND " +
           "j.isOpenToWork = true")
    List<JobSeekerProfile> searchCandidates(@Param("keyword") String keyword, @Param("location") String location);
}
