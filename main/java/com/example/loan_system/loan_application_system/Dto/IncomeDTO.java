package com.example.loan_system.loan_application_system.Dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IncomeDTO {

    @NotNull(message = "Gross income required")
    @Min(value = 1000, message = "Income too low")
    private Double grossIncome;

    @NotNull(message = "Net income required")
    private Double netIncome;

    private Double incomeTax;
    private Double professionalTax;
    private Double providentFund;
    private Double insurance;

    private Double otherIncome;
}
