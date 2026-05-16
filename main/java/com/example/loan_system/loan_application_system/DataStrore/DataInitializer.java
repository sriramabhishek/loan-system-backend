package com.example.loan_system.loan_application_system.DataStrore;

import com.example.loan_system.loan_application_system.Entity.LoanProduct;
import com.example.loan_system.loan_application_system.Repository.LoanProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final LoanProductRepository productRepo;

    @Override
    public void run(String... args) {

        saveOrUpdate("Business Loan", 12.0, 48);
        saveOrUpdate("Personal Loan", 10.0, 60);
        saveOrUpdate("Home Loan", 8.5, 240);
    }

    private void saveOrUpdate(String name, double rate, int tenure) {

        LoanProduct product = productRepo.findByNameIgnoreCase(name)
                .orElse(new LoanProduct());

        product.setName(name);
        product.setInterestRate(rate);
        product.setMaxTenure(tenure);

        productRepo.save(product);
    }
}
