package com.example.loan_system.loan_application_system.Service;

import com.example.loan_system.loan_application_system.Dto.LoanApplicationRequest;
import com.example.loan_system.loan_application_system.Enum.LoanEligibilityStatus;
import org.springframework.stereotype.Service;

@Service
public class LoanEligibilityService {


    public LoanEligibilityStatus checkEligibility(LoanApplicationRequest dto) {

        double income = dto.getIncome().getNetIncome();
        double loanAmount = dto.getLoanAmount();

        // Rule 1: Income vs Loan Amount
        if (loanAmount > income * 10) {
            return LoanEligibilityStatus.NOT_ELIGIBLE;
        }

        // Rule 2: Minimum income
        if (income < 15000) {
            return LoanEligibilityStatus.NOT_ELIGIBLE;
        }

        // Rule 3: Existing loans count
        if (dto.getExistingLoans() != null && dto.getExistingLoans().size() > 5) {
            return LoanEligibilityStatus.NOT_ELIGIBLE;
        }

        // Rule 4: Collateral required for high loan
        if (loanAmount > 500000 && (dto.getCollaterals() == null || dto.getCollaterals().isEmpty())) {
            return LoanEligibilityStatus.REVIEW_REQUIRED;
        }

        return LoanEligibilityStatus.ELIGIBLE;
    }
}
