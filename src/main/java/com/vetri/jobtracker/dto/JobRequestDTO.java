package com.vetri.jobtracker.dto;


import com.vetri.jobtracker.entity.JobStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobRequestDTO {

    @NotBlank(message = "Company name is required")
    private String companyName;

    @NotBlank(message = "Role is required")
    private String role;

    @NotNull(message = "Status is required")
    private JobStatus status;

    @Size(max = 500, message = "Notes cannot exceed 500 characters")
    private String notes;

}
