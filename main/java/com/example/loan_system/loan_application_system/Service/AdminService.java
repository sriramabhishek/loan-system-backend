package com.example.loan_system.loan_application_system.Service;

import com.example.loan_system.loan_application_system.Entity.BankOfficer;
import com.example.loan_system.loan_application_system.Enum.VerificationStatus;
import com.example.loan_system.loan_application_system.Repository.BankOfficerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    private final BankOfficerRepository officerRepo;


    @Autowired
    private UserService userService;

    public AdminService(BankOfficerRepository officerRepo) {
        this.officerRepo = officerRepo;
    }

    public String verifyOfficer(Long id) {

        BankOfficer officer = officerRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Officer not found"));

        if (officer.getStatus() == VerificationStatus.APPROVED) {
            throw new RuntimeException("Officer already verified");
        }

        if (officer.getStatus() == VerificationStatus.REJECTED) {
            throw new RuntimeException("Rejected officer cannot be verified");
        }

        officer.setStatus(VerificationStatus.APPROVED);

        officerRepo.save(officer);

        return "Officer verified successfully";
    }
}
