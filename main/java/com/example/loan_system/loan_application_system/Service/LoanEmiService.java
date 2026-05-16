package com.example.loan_system.loan_application_system.Service;


import org.springframework.stereotype.Service;

@Service
public class LoanEmiService {

    public double calculateEmi(double loanAmount, double annualRate, int tenureMonths) {

        double monthlyRate = annualRate / 12 / 100;

        double emi = (loanAmount * monthlyRate * Math.pow(1 + monthlyRate, tenureMonths)) /
                (Math.pow(1 + monthlyRate, tenureMonths) - 1);

        return Math.round(emi); // round for clean value
    }
}
