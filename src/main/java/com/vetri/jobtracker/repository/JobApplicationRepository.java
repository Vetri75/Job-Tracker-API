package com.vetri.jobtracker.repository;

import com.vetri.jobtracker.dto.JobResponseDTO;
import com.vetri.jobtracker.entity.JobStatus;
import com.vetri.jobtracker.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.*;
import com.vetri.jobtracker.entity.JobApplication;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {


    Page<JobApplication> findByUserAndStatus(
            User user,
            JobStatus status,
            Pageable pageable
    );

    Page<JobApplication> findByUserAndCompanyNameContainingIgnoreCase(
            User user,
            String companyName,
            Pageable pageable
    );

    Page<JobApplication> findByUser(User user, Pageable pageable);

    Optional<JobApplication> findByIdAndUser(Long id, User user);

    boolean existsByIdAndUser(Long id, User user);
}
