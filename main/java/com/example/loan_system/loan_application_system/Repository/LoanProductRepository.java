package com.example.loan_system.loan_application_system.Repository;

import com.example.loan_system.loan_application_system.Entity.LoanProduct;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LoanProductRepository extends JpaRepository<LoanProduct, Long> {


    Optional<LoanProduct> findByNameIgnoreCase(String name);
}
