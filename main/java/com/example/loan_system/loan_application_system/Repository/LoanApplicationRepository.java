package com.example.loan_system.loan_application_system.Repository;

import com.example.loan_system.loan_application_system.Entity.LoanApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoanApplicationRepository extends JpaRepository<LoanApplication,Long> {


    List<LoanApplication> findByApplicantId(Long userId);
    List<LoanApplication> findAll();
}
