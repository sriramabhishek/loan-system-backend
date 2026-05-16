package com.example.loan_system.loan_application_system.Score;

import com.example.loan_system.loan_application_system.Enum.LoanStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LoanScoreResult {

    private int score;              // e.g. 85
    private LoanStatus status;      // APPROVED / UNDER_REVIEW / REJECTED
    private String reason;          // explanation
}
