package com.example.loan_system.loan_application_system.Repository;

import com.example.loan_system.loan_application_system.Entity.LoanPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoanPaymentRepository extends JpaRepository<LoanPayment, Long>
{
    List<LoanPayment> findByLoanId(Long loanId);

}
