package com.example.loan_system.loan_application_system.Dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BankAccountDTO {

    private String bankName;
    private String accountType;
    private String accountNumber;

    private String sinceWhen;
    private Double averageBalance;
}
