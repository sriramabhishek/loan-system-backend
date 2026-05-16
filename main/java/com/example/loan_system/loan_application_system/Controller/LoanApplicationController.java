package com.example.loan_system.loan_application_system.Controller;

import com.example.loan_system.loan_application_system.Dto.DisbursementRequest;
import com.example.loan_system.loan_application_system.Dto.LoanApplicationRequest;
import com.example.loan_system.loan_application_system.Dto.PaymentRequest;
import com.example.loan_system.loan_application_system.Response.LoanResponse;
import com.example.loan_system.loan_application_system.Service.LoanApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
public class LoanApplicationController {

    private final LoanApplicationService loanService;

    // ✅ Apply Loan
    @PostMapping("/apply")
    public ResponseEntity<?> applyLoan(@RequestBody LoanApplicationRequest request) {
        return ResponseEntity.ok(loanService.applyLoan(request));
    }
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getUserLoans(@PathVariable Long userId) {
        return ResponseEntity.ok(loanService.getLoansByUser(userId));
    }

    @GetMapping("/{loanId}")
    public LoanResponse getLoan(@PathVariable Long loanId) {
        return loanService.getLoanResponse(loanId);
    }

    @PostMapping("/pay") public ResponseEntity<?> makePayment(@RequestBody PaymentRequest request) {
        return ResponseEntity.ok(loanService.makePayment(request));
    }

    @PostMapping("/disburse")
    public ResponseEntity<?> disburseLoan(@RequestBody DisbursementRequest request) {
        return ResponseEntity.ok(loanService.disburseLoan(request));
    }
}
