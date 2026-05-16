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
public class ExistingLoans {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bankName;
    private String loanType;
    private Double loanAmount;
    private Double outstanding;

    private String repaymentPlan;
    private Double defaultAmount;

    @ManyToOne
    @JsonIgnore
    private LoanApplication loanApplication;
}
