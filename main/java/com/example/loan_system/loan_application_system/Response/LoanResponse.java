package com.example.loan_system.loan_application_system.Response;

import com.example.loan_system.loan_application_system.Enum.LoanStatus;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Builder
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LoanResponse {

    private Long loanId;
    private LoanStatus status;
    private Integer score;

    private String decision;     // 🔥 explanation
    private Double loanAmount;

    private String applicantName;
    private String email;

    private LocalDateTime timestamp;
    private Double emi;
    private String scheme;
    private Double remainingAmount;
    private String rejectionReason;
    private Double interestRate;     // annual %
    private Integer tenureMonths;    // months
    private Integer tenureYears;// derived
    private Double totalPayable;
    private Double totalInterest;
}

