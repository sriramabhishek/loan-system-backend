package com.example.loan_system.loan_application_system.Controller;


import com.example.loan_system.loan_application_system.Dto.ApiResponse;
import com.example.loan_system.loan_application_system.Dto.EmiScheduleResponse;
import com.example.loan_system.loan_application_system.Dto.PaymentRequest;
import com.example.loan_system.loan_application_system.Repository.LoanEmiScheduleRepository;
import com.example.loan_system.loan_application_system.Service.LoanApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private LoanEmiScheduleRepository emiRepo;

    @Autowired
    private LoanApplicationService loanApplicationService;



    @PostMapping("/pay")
    public ResponseEntity<?> makePayment(
            @RequestBody PaymentRequest request
    ) {
        return ResponseEntity.ok(
                loanApplicationService.makePayment(request)
        );
    }

    @GetMapping("{loanId}/emis")
    public ResponseEntity<?> getEmiSchedule(@PathVariable Long loanId) {

        List<EmiScheduleResponse> response =
                loanApplicationService.getEmiSchedule(loanId);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "EMI schedule fetched successfully",
                        response,
                        LocalDateTime.now()
                )
        );
    }


}
