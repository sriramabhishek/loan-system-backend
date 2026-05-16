package com.example.loan_system.loan_application_system.Dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmploymentDTO {
    @NotBlank(message = "Employer name required")
    private String employerName;
    private String professionType; // salaried/self-employed
    private String designation;

    @NotNull(message = "Experience required")
    @Min(value = 0, message = "Experience cannot be negative")
    private Integer experienceYears;
    private Integer serviceYears;

    private String retirementDate;
}
