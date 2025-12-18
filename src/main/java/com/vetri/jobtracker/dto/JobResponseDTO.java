package com.vetri.jobtracker.dto;


import com.vetri.jobtracker.entity.JobStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobResponseDTO {

    private Long id;
    private String companyName;
    private String role;
    private JobStatus status;
    private String notes;

}
