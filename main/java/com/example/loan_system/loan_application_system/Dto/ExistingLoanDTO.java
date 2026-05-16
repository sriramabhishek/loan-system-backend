package com.example.loan_system.loan_application_system.Dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ExistingLoanDTO {

    private String bankName;
    private String loanType;

    private Double loanAmount;
    private Double outstanding;

    private String repaymentPlan;
    private Double defaultAmount;
}
