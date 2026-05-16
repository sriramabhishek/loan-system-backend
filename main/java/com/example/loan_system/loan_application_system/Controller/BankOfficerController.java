package com.example.loan_system.loan_application_system.Controller;

import com.example.loan_system.loan_application_system.Service.BankOfficerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/officer")
@RequiredArgsConstructor
public class BankOfficerController {

    private final BankOfficerService officerService;


    @PutMapping("/reject/{loanId}")
    public ResponseEntity<?> rejectLoan(
            @PathVariable Long loanId,
            @RequestParam String reason) {

        return ResponseEntity.ok(officerService.rejectLoan(loanId, reason));
    }

    @PutMapping("/review/{loanId}")
    public ResponseEntity<?> reviewLoan(@PathVariable Long loanId,
                                        @RequestParam Long officerId) {
        return ResponseEntity.ok(
                officerService.reviewLoan(loanId, officerId)
        );
    }


}
