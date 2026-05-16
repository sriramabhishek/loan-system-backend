package com.example.loan_system.loan_application_system.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmploymentDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String employerName;
    private String professionType;
    private String designation;

    private Integer experienceYears;
    private Integer serviceYears;

    private String retirementDate;

    @JsonIgnore
    @ManyToOne
    private LoanApplication loanApplication;
}
