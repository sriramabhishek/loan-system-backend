package com.example.loan_system.loan_application_system.Service;

import com.example.loan_system.loan_application_system.Dto.UserRequest;
import com.example.loan_system.loan_application_system.Entity.Admin;
import com.example.loan_system.loan_application_system.Entity.BankOfficer;
import com.example.loan_system.loan_application_system.Entity.User;
import com.example.loan_system.loan_application_system.Enum.Role;
import com.example.loan_system.loan_application_system.Enum.VerificationStatus;
import com.example.loan_system.loan_application_system.Repository.AdminRepository;
import com.example.loan_system.loan_application_system.Repository.BankOfficerRepository;
import com.example.loan_system.loan_application_system.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepo;
    private final AdminRepository adminRepo;
    private final BankOfficerRepository bankOfficerRepo;

    public String createUser(UserRequest request) {

        if (request.getRole() == null) {
            throw new RuntimeException("Role is required");
        }

        // 🔥 ADMIN
        if (request.getRole() == Role.ADMIN) {

            Admin admin = new Admin();
            admin.setName(request.getName());
            admin.setEmail(request.getEmail());
            admin.setRole(Role.ADMIN);
            admin.setDepartment(request.getDepartment());

            adminRepo.save(admin);

            return "Admin created successfully";
        }

        // 🔥 BANK OFFICER (YOUR CODE HERE ✅)
        if (request.getRole() == Role.BANK_OFFICER) {

            if (request.getBankName() == null ||
                    request.getBranchName() == null ||
                    request.getBranchAddress() == null) {

                throw new RuntimeException("Bank name, branch name and address are required for officer");
            }

            BankOfficer officer = new BankOfficer();
            officer.setName(request.getName());
            officer.setEmail(request.getEmail());
            officer.setRole(Role.BANK_OFFICER);

            officer.setBankName(request.getBankName());
            officer.setBranchName(request.getBranchName());
            officer.setBranchAddress(request.getBranchAddress());

            bankOfficerRepo.save(officer);

            return "Bank Officer created successfully";
        }

        // 🔥 NORMAL USER
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setRole(Role.USER);

        userRepo.save(user);

        return "User created successfully";
    }

    public String createOfficer(UserRequest request) {

        BankOfficer officer = new BankOfficer();

        officer.setName(request.getName());
        officer.setEmail(request.getEmail());
        officer.setRole(Role.BANK_OFFICER);

        officer.setBankName(request.getBankName());
        officer.setBranchName(request.getBranchName());
        officer.setBranchAddress(request.getBranchAddress());

        officer.setStatus(VerificationStatus.PENDING); // 🔥 important

        userRepo.save(officer);

        return "Officer registered successfully. Awaiting admin approval.";
    }
}
