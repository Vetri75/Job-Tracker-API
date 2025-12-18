package com.vetri.jobtracker.controller;

import com.vetri.jobtracker.dto.JobRequestDTO;
import com.vetri.jobtracker.dto.JobResponseDTO;
import com.vetri.jobtracker.dto.JobUpdateRequestDTO;
import com.vetri.jobtracker.entity.JobApplication;
import com.vetri.jobtracker.entity.JobStatus;
import com.vetri.jobtracker.service.JobApplicationService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/jobs")
public class JobApplicationController {

    private final JobApplicationService jobService;

    public JobApplicationController(JobApplicationService jobService){
        this.jobService = jobService;
    }

    @PostMapping("/create")
    public ResponseEntity<JobResponseDTO> createJob(@Valid @RequestBody JobRequestDTO request){
        JobResponseDTO response = jobService.createJob(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/get-all")
    public ResponseEntity<Page<JobResponseDTO>> getAllJobs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy
    ){
        return ResponseEntity.ok(jobService.getAllJobs(page, size, sortBy));
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobResponseDTO> getJobById(@PathVariable Long id){
        JobResponseDTO response = jobService.getJobById(id);
        return ResponseEntity.ok(response);
    }


    @GetMapping("/filter/status")
    public ResponseEntity<Page<JobResponseDTO>> getJobsByStatus(
            @RequestParam JobStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy
            ){

        return ResponseEntity.ok(jobService.getJobsByStatus(status, page, size, sortBy));

    }


    @GetMapping("/filter/company")
    public ResponseEntity<Page<JobResponseDTO>> getJobsByCompany(
            @RequestParam String companyName,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy
    ){
        return ResponseEntity.ok(jobService.getJobsByCompany(companyName, page, size, sortBy));
    }


    @PatchMapping("/{id}")
    public ResponseEntity<JobResponseDTO> updateJob(
            @PathVariable Long id,
            @RequestBody JobUpdateRequestDTO request
            ){

        return ResponseEntity.ok(jobService.updateJob(id, request));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJob(
            @PathVariable Long id
    ){
        jobService.deleteJob(id);

        return ResponseEntity.noContent().build();
    }

}
