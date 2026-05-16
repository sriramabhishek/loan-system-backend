package com.example.loan_system.loan_application_system.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BankAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bankName;
    private String accountType;
    private String accountNumber;

    private String sinceWhen;
    private Double averageBalance;

    @ManyToOne
    private LoanApplication loanApplication;
}
