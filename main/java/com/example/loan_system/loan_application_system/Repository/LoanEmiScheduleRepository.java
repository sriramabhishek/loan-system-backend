package com.example.loan_system.loan_application_system.Repository;

import com.example.loan_system.loan_application_system.Entity.LoanEmiSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoanEmiScheduleRepository extends JpaRepository<LoanEmiSchedule, Long> {

    List<LoanEmiSchedule> findByLoanId(Long loanId);

}
