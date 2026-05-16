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
public class Guarantor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String address;
    private String occupation;

    private Double netWorth;
    private Double existingGuarantees;

    @ManyToOne
    @JsonIgnore
    private LoanApplication loanApplication;
}
