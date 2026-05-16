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
public class Liability {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type; // employer/friends/etc
    private Double amount;

    @ManyToOne
    @JsonIgnore
    private LoanApplication loanApplication;
}
