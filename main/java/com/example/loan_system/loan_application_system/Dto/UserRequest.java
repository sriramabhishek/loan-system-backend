package com.example.loan_system.loan_application_system.Dto;

import com.example.loan_system.loan_application_system.Enum.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRequest {

    private String name;
    private String email;
    private String password;
    private Role role;        // 🔥 ENUM

    // optional (only for officer/admin)
    private String bankName;
    private String branchName;      // 🔥 NEW
    private String branchAddress;
    private String department;
}
