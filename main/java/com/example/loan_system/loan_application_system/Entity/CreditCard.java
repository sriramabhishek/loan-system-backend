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
public class CreditCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String issuingBank;
    private String cardNumber;
    private String expiryDate;

    private Double creditLimit;
    private Double outstandingAmount;

    @ManyToOne
    @JsonIgnore
    private LoanApplication loanApplication;
}
