package com.example.loan_system.loan_application_system.Service;

import com.example.loan_system.loan_application_system.Dto.LoanApplicationRequest;
import com.example.loan_system.loan_application_system.Enum.LoanStatus;
import com.example.loan_system.loan_application_system.Score.LoanScoreResult;
import org.springframework.stereotype.Service;

@Service
public class LoanScoringService {

    public LoanScoreResult calculateScore(LoanApplicationRequest dto) {

        int score = 50; // base score

        // 🔹 Income factor
        double income = dto.getIncome().getNetIncome();

        if (income > 100000) {
            score += 20;
        } else if (income > 50000) {
            score += 10;
        } else {
            score -= 10;
        }

        // 🔹 Existing loans factor
        if (dto.getExistingLoans() != null) {
            int loanCount = dto.getExistingLoans().size();
            score -= loanCount * 5;
        }

        // 🔹 Credit card usage
        if (dto.getCreditCards() != null) {
            for (var card : dto.getCreditCards()) {
                double usage = card.getOutstandingAmount() / card.getCreditLimit();
                if (usage > 0.7) {
                    score -= 10;
                }
            }
        }

        // 🔹 Assets bonus
        if (dto.getAssets() != null && !dto.getAssets().isEmpty()) {
            score += 10;
        }

        // 🔹 Normalize score
        if (score > 100) score = 100;
        if (score < 0) score = 0;

        // 🔹 Decision
        LoanStatus status;
        String reason = "";

        if (score >= 75) {
            status = LoanStatus.APPROVED;
        } else if (score >= 50) {
            status = LoanStatus.UNDER_REVIEW;
        } else {
            status = LoanStatus.REJECTED;
            reason = "Low credit score";
        }

        return new LoanScoreResult(score, status, reason);
    }
}
