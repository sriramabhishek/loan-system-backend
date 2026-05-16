package com.example.loan_system.loan_application_system.Controller;

import com.example.loan_system.loan_application_system.Service.AdminService;
import com.example.loan_system.loan_application_system.Service.LoanApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final LoanApplicationService loanService;
    private final AdminService adminService;

    // View all loans
    @GetMapping("/loans")
    public ResponseEntity<?> getAllLoans() {
        return ResponseEntity.ok(loanService.getAllLoans());
    }

    // Approve loan
    @PostMapping("/approve/{loanId}")
    public ResponseEntity<?> approveLoan(@PathVariable Long loanId, @RequestParam Long adminId) {
        return ResponseEntity.ok(loanService.approveLoan(loanId,adminId));
    }

    // Reject loan
    @PostMapping("/reject/{loanId}")
    public ResponseEntity<?> rejectLoan(
            @PathVariable Long loanId,
            @RequestParam String reason) {
        return ResponseEntity.ok(loanService.rejectLoan(loanId, reason));
    }

    // View payments
    @GetMapping("/payments/{loanId}")
    public ResponseEntity<?> getPayments(@PathVariable Long loanId) {
        return ResponseEntity.ok(loanService.getPayments(loanId));
    }

    @PutMapping("/verify-officer/{id}")
    public ResponseEntity<?> verifyOfficer(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.verifyOfficer(id));
    }


}
