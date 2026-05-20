package com.example.loan_system.loan_application_system.Dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class EmiScheduleResponse {
    private int emiNumber;
    private LocalDate dueDate;
    private double emiAmount;
    private double principalAmount;
    private double interestAmount;
    private String status;
}
