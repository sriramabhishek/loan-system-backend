package com.example.loan_system.loan_application_system.Entity;

import com.example.loan_system.loan_application_system.Enum.LoanStatus;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoanApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double loanAmount;
    private String loanPurpose;
    private String scheme;

    @Enumerated(EnumType.STRING)
    private LoanStatus status;

    @ManyToOne
    @JoinColumn(name = "applicant_id", referencedColumnName = "id")
    private User applicant;

    @JsonManagedReference
    @OneToOne(mappedBy = "loanApplication", cascade = CascadeType.ALL)
    private PersonalDetails personalDetails;

    @OneToOne(mappedBy = "loanApplication", cascade = CascadeType.ALL)
    private EmploymentDetails employmentDetails;

    @OneToOne(mappedBy = "loanApplication", cascade = CascadeType.ALL)
    private IncomeDetails incomeDetails;

    @OneToMany(mappedBy = "loanApplication", cascade = CascadeType.ALL)
    private List<BankAccount> bankAccounts;

    @OneToMany(mappedBy = "loanApplication", cascade = CascadeType.ALL)
    private List<ExistingLoans> existingLoans;

    @OneToMany(mappedBy = "loanApplication", cascade = CascadeType.ALL)
    private List<Liability> liabilities;

    @OneToMany(mappedBy = "loanApplication", cascade = CascadeType.ALL)
    private List<CreditCard> creditCards;

    @OneToMany(mappedBy = "loanApplication", cascade = CascadeType.ALL)
    private List<Asset> assets;

    @OneToMany(mappedBy = "loanApplication", cascade = CascadeType.ALL)
    private List<Collateral> collaterals;

    @OneToMany(mappedBy = "loanApplication", cascade = CascadeType.ALL)
    private List<Guarantor> guarantors;


    @OneToMany(mappedBy = "loan")
    private List<LoanPayment> payments;

    private String rejectionReason;

    private LocalDateTime processedAt;

    public boolean isFinalStatus() {
        return this.status == LoanStatus.APPROVED || this.status == LoanStatus.REJECTED;
    }

    @Column(name = "risk_score")
    private Integer riskScore;

    private Double emiAmount;

    private Double interestRate;   // ✅ ADD THIS
    private Integer tenureMonths;

    private Double disbursedAmount;

    private LocalDateTime disbursedDate;

    @ManyToOne
    @JoinColumn(name = "reviewed_by_officer_id")
    private BankOfficer reviewedByOfficer;

    private LocalDateTime reviewedAt;

    @ManyToOne
    @JoinColumn(name = "approved_by_admin_id")
    private Admin approvedByAdmin;

    private LocalDateTime approvedAt;
    private Double remainingTotalAmount;
    private Double totalPaidAmount;


}
