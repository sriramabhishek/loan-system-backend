package com.example.loan_system.loan_application_system.Dto;

import com.example.loan_system.loan_application_system.Enum.LoanStatus;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class PaymentResponse {

    private Long loanId;
    private LoanStatus status;

    private Double paidAmount;
    private Double emiAmount;

    private Double previousDue;
    private Double totalDue;
    private Double remainingDue;

    private String message;
    private LocalDateTime paymentDate;
    private Double excessAmount;
    private Integer emiMonth;
}
