package com.vetri.jobtracker.service;

import java.util.*;

import com.vetri.jobtracker.dto.JobRequestDTO;
import com.vetri.jobtracker.dto.JobResponseDTO;
import com.vetri.jobtracker.dto.JobUpdateRequestDTO;
import com.vetri.jobtracker.entity.JobApplication;
import com.vetri.jobtracker.entity.JobStatus;
import org.springframework.data.domain.Page;

public interface JobApplicationService {

    JobResponseDTO createJob(JobRequestDTO job);

    Page<JobResponseDTO> getAllJobs(int page, int size, String sortBy);

    JobResponseDTO getJobById(Long id);

    Page<JobResponseDTO> getJobsByStatus(
            JobStatus status,
            int page,
            int size,
            String sortBy
    );

    Page<JobResponseDTO> getJobsByCompany(
            String companyName,
            int page,
            int size,
            String sortBy
    );

    JobResponseDTO updateJob(Long id, JobUpdateRequestDTO requestDTO);

    void deleteJob(Long id);
}
