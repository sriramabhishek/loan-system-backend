package com.example.loan_system.loan_application_system.Service;

import com.example.loan_system.loan_application_system.Entity.BankOfficer;
import com.example.loan_system.loan_application_system.Entity.LoanApplication;
import com.example.loan_system.loan_application_system.Entity.User;
import com.example.loan_system.loan_application_system.Enum.LoanStatus;
import com.example.loan_system.loan_application_system.Enum.VerificationStatus;
import com.example.loan_system.loan_application_system.Repository.BankOfficerRepository;
import com.example.loan_system.loan_application_system.Repository.LoanApplicationRepository;
import com.example.loan_system.loan_application_system.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class BankOfficerService {

    private final LoanApplicationRepository loanRepo;
    private final UserRepository userRepo;
    private final BankOfficerRepository bankOfficerRepo;

    //Approve Loan
    // Move loan to UNDER_REVIEW
    public String reviewLoan(Long loanId, Long officerId) {

        LoanApplication loan = loanRepo.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));

        BankOfficer officer = bankOfficerRepo.findById(officerId)
                .orElseThrow(() -> new RuntimeException("Officer not found"));

        if (officer.getStatus() != VerificationStatus.APPROVED) {
            throw new RuntimeException("Officer not verified by admin");
        }

        if (loan.getStatus() != LoanStatus.PENDING) {
            throw new RuntimeException("Only PENDING loans can be reviewed");
        }

        loan.setStatus(LoanStatus.UNDER_REVIEW);
        loan.setReviewedByOfficer(officer);   // ✅ correct type
        loan.setReviewedAt(LocalDateTime.now());

        loanRepo.save(loan);

        return "Loan moved to UNDER_REVIEW by " + officer.getName();
    }
    // Officer can reject directly
    public String rejectLoan(Long loanId, String reason) {

        LoanApplication loan = loanRepo.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));

        if (loan.getStatus() == LoanStatus.APPROVED) {
            throw new RuntimeException("Approved loan cannot be rejected");
        }

        if (loan.getStatus() == LoanStatus.REJECTED) {
            throw new RuntimeException("Loan already rejected");
        }

        loan.setStatus(LoanStatus.REJECTED);
        loan.setRejectionReason(reason);
        loan.setProcessedAt(LocalDateTime.now());

        loanRepo.save(loan);

        return "Loan rejected by officer";
    }
}



