package com.example.loan_system.loan_application_system.Dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentRequest {

    private Long loanId;
    private Double amount;
    private Integer emiMonth;
}
