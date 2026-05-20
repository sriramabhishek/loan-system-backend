package com.example.loan_system.loan_application_system.Entity;

import com.example.loan_system.loan_application_system.Enum.VerificationStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class BankOfficer extends User{

    private String bankName;
    private String branchName;
    private String branchAddress;

    @Enumerated(EnumType.STRING)
    private VerificationStatus status;
}
