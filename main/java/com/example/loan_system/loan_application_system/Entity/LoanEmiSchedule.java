package com.example.loan_system.loan_application_system.Entity;


import com.example.loan_system.loan_application_system.Enum.EmiStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LoanEmiSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer emiMonth;

    private LocalDate dueDate;

    private Double emiAmount;

    private Double paidAmount;

    private Double remainingAmount;

    @Enumerated(EnumType.STRING)
    private EmiStatus status;

    private LocalDate paymentDate;

    @ManyToOne
    private LoanApplication loan;
}
