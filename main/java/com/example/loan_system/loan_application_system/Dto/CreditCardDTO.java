package com.example.loan_system.loan_application_system.Dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreditCardDTO {

    private String issuingBank;
    private String cardNumber;
    private String expiryDate;

    private Double creditLimit;
    private Double outstandingAmount;
}
