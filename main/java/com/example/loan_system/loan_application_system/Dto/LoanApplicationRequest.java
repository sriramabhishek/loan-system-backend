package com.example.loan_system.loan_application_system.Dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class LoanApplicationRequest {

    // Loan Info
    @NotNull(message = "Loan amount is required")
    @Min(value = 1000, message = "Loan amount must be at least 1000")
    private Double loanAmount;

    @NotBlank(message = "Loan purpose is required")
    private String loanPurpose;

    @NotBlank(message = "Scheme is required")
    private String scheme;

    // Applicant Details
    @NotNull(message = "Personal details are required")
    private PersonalDTO personal;

    @NotNull(message = "Employment details are required")
    private EmploymentDTO employment;


    @NotNull(message = "Income details are required")
    private IncomeDTO income;

    // Financial Sections
    private List<BankAccountDTO> bankAccounts;
    private List<ExistingLoanDTO> existingLoans;
    private List<LiabilityDTO> liabilities;
    private List<CreditCardDTO> creditCards;

    // Assets & Security
    private List<AssetDTO> assets;
    private List<CollateralDTO> collaterals;

    // Guarantors
    private List<GuarantorDTO> guarantors;



}
