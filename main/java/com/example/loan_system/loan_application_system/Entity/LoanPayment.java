package com.example.loan_system.loan_application_system.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanPayment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amountPaid;
    private Double emiAmount;
    private Double remainingDue;

    private LocalDateTime paymentDate;

    @ManyToOne
    @JoinColumn(name = "loan_id")
    @JsonIgnore
    private LoanApplication loan;
}
