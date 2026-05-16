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
public class IncomeDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double grossIncome;
    private Double netIncome;

    private Double incomeTax;
    private Double professionalTax;
    private Double providentFund;
    private Double insurance;

    private Double otherIncome;

    @JsonIgnore
    @OneToOne
    @JoinColumn(name = "loan_application_id", unique = true)
    private LoanApplication loanApplication;
}
