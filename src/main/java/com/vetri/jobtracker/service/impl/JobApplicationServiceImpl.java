package com.vetri.jobtracker.service.impl;

import com.vetri.jobtracker.dto.JobRequestDTO;
import com.vetri.jobtracker.dto.JobResponseDTO;
import com.vetri.jobtracker.dto.JobUpdateRequestDTO;
import com.vetri.jobtracker.entity.JobApplication;
import com.vetri.jobtracker.entity.JobStatus;
import com.vetri.jobtracker.entity.User;
import com.vetri.jobtracker.exception.ResourceNotFoundException;
import com.vetri.jobtracker.repository.JobApplicationRepository;
import com.vetri.jobtracker.repository.UserRepository;
import com.vetri.jobtracker.service.JobApplicationService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobApplicationServiceImpl implements JobApplicationService {

    private final JobApplicationRepository jobRepository;

    private final UserRepository userRepository;

    public JobApplicationServiceImpl(UserRepository userRepository,JobApplicationRepository jobRepository){
        this.jobRepository = jobRepository;
        this.userRepository = userRepository;
    }

    @Override
    public JobResponseDTO createJob(JobRequestDTO request) {
        User currentUser = getCurrentUser();
        JobApplication job = JobApplication.builder()
                .companyName(request.getCompanyName())
                .role(request.getRole())
                .status(request.getStatus())
                .notes(request.getNotes())
                .user(currentUser)
                .build();

        JobApplication savedJob = jobRepository.save(job);
        return mapToResponse(savedJob);
    }

    @Override
    public Page<JobResponseDTO> getAllJobs(int page, int size, String sortBy) {

        User currentUser = getCurrentUser();

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortBy).descending()
        );

        return jobRepository.findByUser(currentUser, pageable)
                .map(this::mapToResponse);
    }

    @Override
    public JobResponseDTO getJobById(Long id) {

        User currentUser = getCurrentUser();

        JobApplication job = jobRepository.findByIdAndUser(id, currentUser)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Job not found for this user"
                ));
        return mapToResponse(job);
    }

    @Override
    public Page<JobResponseDTO> getJobsByStatus(
            JobStatus status,
            int page,
            int size,
            String sortBy) {

        User currentUser = getCurrentUser();

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortBy).descending()
        );

        return jobRepository
                .findByUserAndStatus(currentUser, status, pageable)
                .map(this::mapToResponse);
    }

    @Override
    public Page<JobResponseDTO> getJobsByCompany(
            String companyName,
            int page,
            int size,
            String sortBy) {

        User currentUser = getCurrentUser();

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortBy).descending()
        );

        return jobRepository
                .findByUserAndCompanyNameContainingIgnoreCase(
                        currentUser,
                        companyName,
                        pageable
                )
                .map(this::mapToResponse);
    }

    @Override
    public JobResponseDTO updateJob(Long id, JobUpdateRequestDTO request) {

        User currentUser = getCurrentUser();

        JobApplication job = jobRepository.findByIdAndUser(id, currentUser)
                .orElseThrow(() ->new ResourceNotFoundException(
                        "Job not found for this user"));


        if(request.getCompanyName() != null){
            job.setCompanyName(request.getCompanyName());
        }

        if(request.getRole() != null){
            job.setRole(request.getRole());
        }

        if(request.getStatus() != null){
            job.setStatus(request.getStatus());
        }

        if(request.getNotes() != null){
            job.setNotes(request.getNotes());
        }

        JobApplication updatedJob = jobRepository.save(job);
        return mapToResponse(updatedJob);


    }

    @Override
    public void deleteJob(Long id) {

        User currentUser = getCurrentUser();

        boolean exists = jobRepository.existsByIdAndUser(id, currentUser);
        if(!exists){
            throw new RuntimeException("Job not found for this user");
        }
        jobRepository.deleteById(id);
    }


    private JobResponseDTO mapToResponse(JobApplication job){
        if(job == null) return null;

        return JobResponseDTO.builder()
                .id(job.getId())
                .companyName(job.getCompanyName())
                .role(job.getRole())
                .status(job.getStatus())
                .notes(job.getNotes())
                .build();
    }


    private User getCurrentUser(){
        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Authenticated user not found"
                        ));
    }

}
