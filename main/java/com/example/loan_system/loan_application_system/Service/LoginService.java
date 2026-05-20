package com.example.loan_system.loan_application_system.Service;

import com.example.loan_system.loan_application_system.Dto.LoginRequest;
import com.example.loan_system.loan_application_system.Dto.LoginResponse;
import com.example.loan_system.loan_application_system.Entity.BankOfficer;
import com.example.loan_system.loan_application_system.Entity.User;
import com.example.loan_system.loan_application_system.Enum.Role;
import com.example.loan_system.loan_application_system.Enum.VerificationStatus;
import com.example.loan_system.loan_application_system.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

    @Autowired
    private UserRepository userRepo;

    public LoginResponse login(LoginRequest request) {

        User user = userRepo.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("Invalid email"));

        if (user.getPassword() == null ||
                !user.getPassword().equals(request.getPassword())) {

            throw new RuntimeException("Invalid password");
        }
        if (user.getRole() == Role.BANK_OFFICER) {

            BankOfficer officer = (BankOfficer) user;

            if (officer.getStatus() != VerificationStatus.APPROVED) {

                throw new RuntimeException(
                        "Officer not verified by admin"
                );
            }
        }
        return LoginResponse.builder()
                .userId(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole().name())
                .message("Login successful")
                .build();
    }
}
