package com.example.loan_system.loan_application_system.Service;

import com.example.loan_system.loan_application_system.Dto.*;
import com.example.loan_system.loan_application_system.Entity.*;
import com.example.loan_system.loan_application_system.Enum.EmiStatus;
import com.example.loan_system.loan_application_system.Enum.LoanEligibilityStatus;
import com.example.loan_system.loan_application_system.Enum.LoanStatus;
import com.example.loan_system.loan_application_system.Enum.Role;
import com.example.loan_system.loan_application_system.Repository.*;
import com.example.loan_system.loan_application_system.Response.LoanResponse;
import com.example.loan_system.loan_application_system.Score.LoanScoreResult;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;


@Service
@RequiredArgsConstructor
public class LoanApplicationService {

    private final LoanApplicationRepository loanRepo;
    private final UserRepository userRepo;
    private final LoanEligibilityService eligibilityService;
    private final LoanScoringService scoringService;
    private final LoanEmiService emiService;
    private final LoanProductRepository productRepo;
    private final LoanPaymentRepository paymentRepo;
    private final AdminRepository adminRepo;
    @Autowired
    private LoanEmiScheduleRepository emiRepo;

    public LoanResponse applyLoan(LoanApplicationRequest dto) {

        // 🔹 1. Get or Create User
        String email = dto.getPersonal().getEmail();

        User user = userRepo.findByEmail(email)
                .orElseGet(() -> createUser(dto));

        // 🔹 2. Validate Request
        validateApplication(dto);

        // 🔹 3. Eligibility Check (FIRST FILTER)
        LoanEligibilityStatus eligibility = eligibilityService.checkEligibility(dto);

        if (eligibility == LoanEligibilityStatus.NOT_ELIGIBLE) {
            throw new RuntimeException("Loan not eligible based on criteria");
        }

        // 🔹 4. Scoring
        LoanScoreResult scoreResult = scoringService.calculateScore(dto);

        // 🔹 5. Create Loan Entity
        LoanApplication loan = createLoanApplication(dto, user);

        loan.setRiskScore(scoreResult.getScore());
        loan.setRejectionReason(scoreResult.getReason());

        // 🔹 6. EMI Calculation
        LoanProduct product = productRepo.findByNameIgnoreCase(dto.getScheme())
                .orElseThrow(() -> new RuntimeException("Invalid loan scheme"));

        double interestRate = product.getInterestRate();
        int tenureMonths = product.getMaxTenure();

        loan.setInterestRate(interestRate);
        loan.setTenureMonths(tenureMonths);

        double emi = emiService.calculateEmi(
                dto.getLoanAmount(),
                interestRate,
                tenureMonths
        );

        loan.setEmiAmount(emi);

        // 🔹 7. Affordability Check
        double income = dto.getIncome().getNetIncome();

        if (emi > income * 0.5) {
            loan.setStatus(LoanStatus.REJECTED);
            loan.setRejectionReason("EMI exceeds 50% of income");
        } else {

            // 🔥 FINAL STATUS DECISION (CLEAN LOGIC)
            if (scoreResult.getStatus() == LoanStatus.REJECTED) {
                loan.setStatus(LoanStatus.REJECTED);
            } else {
                loan.setStatus(LoanStatus.PENDING);
            }
        }

        // 🔹 8. Initialize Remaining Amount (IMPORTANT)
        loan.setDisbursedAmount(0.0);

        loanRepo.save(loan);

        double totalPayable = loan.getEmiAmount() * loan.getTenureMonths();
        double totalInterest = totalPayable - loan.getLoanAmount();

        // 🔹 9. Response
        return LoanResponse.builder()
                .loanId(loan.getId())
                .status(loan.getStatus())
                .score(loan.getRiskScore())
                .emi(loan.getEmiAmount())
                .decision(getDecisionMessage(loan))
                .loanAmount(loan.getLoanAmount())
                .applicantName(user.getName())
                .email(user.getEmail())
                .timestamp(LocalDateTime.now())
                .interestRate(loan.getInterestRate())
                .tenureMonths(loan.getTenureMonths())
                .tenureYears(loan.getTenureMonths() / 12)
                .totalPayable(totalPayable)
                .totalInterest(totalInterest)
                .build();
    }
    private User createUser(LoanApplicationRequest dto) {

        PersonalDTO p = dto.getPersonal();

        User user = User.builder()
                .name(p.getFullName())
                .email(p.getEmail())
                .mobile(p.getMobile())
                .role(Role.USER)
                .build();

        return userRepo.save(user);
    }

    private void validateApplication(LoanApplicationRequest dto) {

        if (dto.getLoanAmount() <= 0) {
            throw new RuntimeException("Invalid loan amount");
        }

        if (dto.getPersonal() == null) {
            throw new RuntimeException("Personal details required");
        }

        if (dto.getIncome().getNetIncome() < 15000) {
            throw new RuntimeException("Income too low");
        }

        if (dto.getExistingLoans() != null && dto.getExistingLoans().size() > 5) {
            throw new RuntimeException("Too many existing loans");
        }
    }

    private LoanApplication createLoanApplication(LoanApplicationRequest dto, User user) {

        LoanApplication loan = LoanApplication.builder()
                .loanAmount(dto.getLoanAmount())
                .loanPurpose(dto.getLoanPurpose())
                .scheme(dto.getScheme())
                .applicant(user)
                .build();

        // Attach children
        attachPersonalDetails(dto, loan);
        attachEmploymentDetails(dto, loan);
        attachIncomeDetails(dto, loan);
        attachBankAccounts(dto, loan);
        attachExistingLoans(dto, loan);
        attachLiabilities(dto, loan);
        attachCreditCards(dto, loan);
        attachAssets(dto, loan);
        attachCollaterals(dto, loan);
        attachGuarantors(dto, loan);

        return loan;
    }
    private void attachPersonalDetails(LoanApplicationRequest dto, LoanApplication loan) {

        PersonalDetails p = PersonalDetails.builder()
                .fullName(dto.getPersonal().getFullName())
                .panNumber(dto.getPersonal().getPanNumber())
                .mobile(dto.getPersonal().getMobile())
                .currentAddress(dto.getPersonal().getCurrentAddress())
                .loanApplication(loan)
                .build();

        loan.setPersonalDetails(p);
    }

    private void attachEmploymentDetails(LoanApplicationRequest dto, LoanApplication loan) {

        EmploymentDetails e = EmploymentDetails.builder()
                .employerName(dto.getEmployment().getEmployerName())
                .designation(dto.getEmployment().getDesignation())
                .experienceYears(dto.getEmployment().getExperienceYears())
                .loanApplication(loan)
                .build();

        loan.setEmploymentDetails(e);
    }

    private void attachIncomeDetails(LoanApplicationRequest dto, LoanApplication loan) {

        IncomeDetails i = IncomeDetails.builder()
                .grossIncome(dto.getIncome().getGrossIncome())
                .netIncome(dto.getIncome().getNetIncome())
                .loanApplication(loan)
                .build();

        loan.setIncomeDetails(i);
    }

    private void attachBankAccounts(LoanApplicationRequest dto, LoanApplication loan) {

        if (dto.getBankAccounts() == null) return;

        List<BankAccount> list = dto.getBankAccounts().stream()
                .map(b -> BankAccount.builder()
                        .bankName(b.getBankName())
                        .accountNumber(b.getAccountNumber())
                        .loanApplication(loan)
                        .build())
                .toList();

        loan.setBankAccounts(list);
    }

    private void attachExistingLoans(LoanApplicationRequest dto, LoanApplication loan) {

        if (dto.getExistingLoans() == null) return;

        List<ExistingLoans> list = dto.getExistingLoans().stream()
                .map(l -> ExistingLoans.builder()
                        .bankName(l.getBankName())
                        .loanAmount(l.getLoanAmount())
                        .outstanding(l.getOutstanding())
                        .loanApplication(loan)
                        .build())
                .toList();

        loan.setExistingLoans(list);
    }

    private void attachLiabilities(LoanApplicationRequest dto, LoanApplication loan) {

        if (dto.getLiabilities() == null) return;

        List<Liability> list = dto.getLiabilities().stream()
                .map(l -> Liability.builder()
                        .type(l.getType())
                        .amount(l.getAmount())
                        .loanApplication(loan)
                        .build())
                .toList();

        loan.setLiabilities(list);
    }

    private void attachCreditCards(LoanApplicationRequest dto, LoanApplication loan) {

        if (dto.getCreditCards() == null) return;

        List<CreditCard> list = dto.getCreditCards().stream()
                .map(c -> CreditCard.builder()
                        .issuingBank(c.getIssuingBank())
                        .creditLimit(c.getCreditLimit())
                        .loanApplication(loan)
                        .build())
                .toList();

        loan.setCreditCards(list);
    }

    private void attachAssets(LoanApplicationRequest dto, LoanApplication loan) {

        if (dto.getAssets() == null) return;

        List<Asset> list = dto.getAssets().stream()
                .map(a -> Asset.builder()
                        .type(a.getType())
                        .value(a.getValue())
                        .loanApplication(loan)
                        .build())
                .toList();

        loan.setAssets(list);
    }

    private void attachCollaterals(LoanApplicationRequest dto, LoanApplication loan) {

        if (dto.getCollaterals() == null) return;

        List<Collateral> list = dto.getCollaterals().stream()
                .map(c -> Collateral.builder()
                        .propertyAddress(c.getPropertyAddress())
                        .propertyValue(c.getPropertyValue())
                        .loanApplication(loan)
                        .build())
                .toList();

        loan.setCollaterals(list);
    }

    private void attachGuarantors(LoanApplicationRequest dto, LoanApplication loan) {

        if (dto.getGuarantors() == null) return;

        List<Guarantor> list = dto.getGuarantors().stream()
                .map(g -> Guarantor.builder()
                        .name(g.getName())
                        .netWorth(g.getNetWorth())
                        .loanApplication(loan)
                        .build())
                .toList();

        loan.setGuarantors(list);
    }

    public List<LoanApplication> getLoansByUser(Long userId) {
        return loanRepo.findByApplicantId(userId);
    }

    public LoanResponse getLoanResponse(Long loanId) {

        LoanApplication loan = loanRepo.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));

        return LoanResponse.builder()
                .loanId(loan.getId())
                .status(loan.getStatus())
                .score(loan.getRiskScore())
                .loanAmount(loan.getLoanAmount())
                .applicantName(loan.getApplicant().getName())
                .email(loan.getApplicant().getEmail())
                .emi(loan.getEmiAmount())
                .scheme(loan.getScheme())
                .remainingAmount(loan.getRemainingTotalAmount())
                .rejectionReason(loan.getRejectionReason())
                .timestamp(loan.getProcessedAt())
                .decision(getDecisionMessage(loan))
                .build();
    }

    private String getDecisionMessage(LoanApplication loan) {

        if (loan.getStatus() == LoanStatus.REJECTED) {
            return "Loan rejected: " + loan.getRejectionReason();
        }

        if (loan.getStatus() == LoanStatus.PENDING) {
            return "Awaiting officer review | Interest: "
                    + loan.getInterestRate() + "% per annum, Tenure: "
                    + (loan.getTenureMonths() / 12) + " years";
        }

        if (loan.getStatus() == LoanStatus.APPROVED) {
            return "Loan approved | Interest: "
                    + loan.getInterestRate() + "%, Tenure: "
                    + (loan.getTenureMonths() / 12) + " years";
        }

        return "Awaiting Officer review";
    }

    public PaymentResponse makePayment(PaymentRequest request) {

        LoanApplication loan = loanRepo.findById(request.getLoanId())
                .orElseThrow(() -> new RuntimeException("Loan not found"));

        if (loan.getStatus() != LoanStatus.DISBURSED && loan.getStatus() != LoanStatus.ACTIVE) {
            throw new RuntimeException("Loan is not active for payment");
        }

        double emi = loan.getEmiAmount();
        double paid = request.getAmount();

        LoanEmiSchedule emiSchedule = emiRepo
                .findByLoanId(loan.getId())
                .stream()
                .filter(e -> e.getEmiMonth().equals(request.getEmiMonth()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("EMI month not found"));

        // 🔹 Previous EMI due tracking
        double previousDue = paymentRepo.findByLoanId(loan.getId()).stream()
                .mapToDouble(LoanPayment::getRemainingDue)
                .reduce((first, second) -> second)
                .orElse(0.0);

        double totalDue = emi + previousDue;

        double remainingDue;
        double excess = 0;

        if (paid >= totalDue) {
            remainingDue = 0;
            excess = paid - totalDue;
        } else {
            remainingDue = totalDue - paid;
        }

        // 🔥 TOTAL PAYABLE LOGIC (MAIN FIX)
        double remainingTotal = loan.getRemainingTotalAmount() - paid;

        if (remainingTotal < 0) {
            throw new RuntimeException("Payment exceeds total payable amount");
        }

        loan.setRemainingTotalAmount(remainingTotal);

        // 🔥 TRACK TOTAL PAID
        double totalPaid = loan.getTotalPaidAmount() + paid;
        loan.setTotalPaidAmount(totalPaid);

        double emiRemaining = emiSchedule.getRemainingAmount() - paid;

        if (emiRemaining < 0) {
            throw new RuntimeException("Payment exceeds EMI amount");
        }

        emiSchedule.setPaidAmount(
                emiSchedule.getPaidAmount() + paid
        );

        emiSchedule.setRemainingAmount(emiRemaining);

        emiSchedule.setPaymentDate(LocalDate.now());

        if (emiRemaining == 0) {
            emiSchedule.setStatus(EmiStatus.PAID);
        } else {
            emiSchedule.setStatus(EmiStatus.PARTIAL);
        }

        emiRepo.save(emiSchedule);

        // 🔹 Save payment record
        LoanPayment payment = LoanPayment.builder()
                .amountPaid(paid)
                .emiAmount(emi)
                .remainingDue(remainingDue)
                .paymentDate(LocalDateTime.now())
                .loan(loan)
                .build();

        paymentRepo.save(payment);

        // 🔥 CORRECT CLOSING LOGIC
        if (remainingTotal <= 0.01) {
            loan.setStatus(LoanStatus.CLOSED);
        } else {
            loan.setStatus(LoanStatus.ACTIVE);
        }

        loanRepo.save(loan);

        // 🔹 Message handling
        String message;
        if (remainingDue == 0 && excess > 0) {
            message = "EMI fully paid. Excess amount adjusted towards total loan";
        } else if (remainingDue == 0) {
            message = "EMI fully paid";
        } else {
            message = "Partial payment received. Remaining due carried forward.";
        }

        return PaymentResponse.builder()
                .loanId(loan.getId())
                .status(loan.getStatus())
                .paidAmount(paid)
                .emiAmount(emi)
                .previousDue(previousDue)
                .totalDue(totalDue)
                .remainingDue(remainingDue)
                .excessAmount(excess)
                .message(message)
                .paymentDate(LocalDateTime.now())
                .build();
    }

    public String disburseLoan(DisbursementRequest request) {

        LoanApplication loan = loanRepo.findById(request.getLoanId())
                .orElseThrow(() -> new RuntimeException("Loan not found"));

        if (loan.getEmiAmount() == null) {
            throw new RuntimeException("EMI must be calculated before disbursement");
        }

        if (loan.getStatus() != LoanStatus.APPROVED) {
            throw new RuntimeException("Loan must be APPROVED for disbursement");
        }

        if (request.getAmount() > loan.getLoanAmount()) {
            throw new RuntimeException("Disbursement exceeds loan amount");
        }

        // 🔹 Disburse amount
        loan.setDisbursedAmount(request.getAmount());
        loan.setDisbursedDate(LocalDateTime.now());

        // 🔥 INITIALIZE TOTAL PAYABLE (ONLY ONCE HERE)
        double totalPayable = loan.getEmiAmount() * loan.getTenureMonths();

        loan.setRemainingTotalAmount(totalPayable);
        loan.setTotalPaidAmount(0.0);

        // 🔥 Set status
        loan.setStatus(LoanStatus.DISBURSED);

        LocalDate startDate = LocalDate.now();

        for (int i = 1; i <= loan.getTenureMonths(); i++) {

            LoanEmiSchedule emi = new LoanEmiSchedule();

            emi.setEmiMonth(i);

            emi.setDueDate(startDate.plusMonths(i));

            emi.setEmiAmount(loan.getEmiAmount());

            emi.setPaidAmount(0.0);

            emi.setRemainingAmount(loan.getEmiAmount());

            emi.setStatus(EmiStatus.PENDING);

            emi.setLoan(loan);

            emiRepo.save(emi);
        }

        loanRepo.save(loan);

        return "Loan disbursed successfully";
    }

    public List<LoanResponse> getAllLoans() {
        return loanRepo.findAll().stream()
                .map(loan -> LoanResponse.builder()
                        .loanId(loan.getId())
                        .loanAmount(loan.getLoanAmount())
                        .scheme(loan.getScheme())
                        .status(loan.getStatus())
                        .applicantName(loan.getApplicant().getName())
                        .email(loan.getApplicant().getEmail())
                        .emi(loan.getEmiAmount())
                        .build())
                .toList();
    }

    public String approveLoan(Long loanId, Long adminId) {

        LoanApplication loan = loanRepo.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));

        if (loan.getStatus() != LoanStatus.UNDER_REVIEW) {
            throw new RuntimeException("Loan must be reviewed first");
        }

        // 🔥 Fetch Admin (correct type)
        Admin admin = adminRepo.findById(adminId)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        // 🔎 Build officer audit info
        String reviewedInfo = "";
        BankOfficer officer = loan.getReviewedByOfficer();

        if (officer != null) {
            reviewedInfo = " | Reviewed by " + officer.getName()
                    + " (" + officer.getRole()
                    + ", " + officer.getBankName() + ")";
        }

        // 🔴 Reject: Low score
        if (loan.getRiskScore() < 50) {
            loan.setStatus(LoanStatus.REJECTED);
            loan.setRejectionReason("Low credit score" + reviewedInfo);
            loan.setProcessedAt(LocalDateTime.now());

            loanRepo.save(loan);
            return "Loan rejected due to low score" + reviewedInfo;
        }

        // 🔴 Reject: EMI issue
        if (loan.getEmiAmount() > loan.getIncomeDetails().getNetIncome() * 0.5) {
            loan.setStatus(LoanStatus.REJECTED);
            loan.setRejectionReason("EMI exceeds 50% of income" + reviewedInfo);
            loan.setProcessedAt(LocalDateTime.now());

            loanRepo.save(loan);
            return "Loan rejected due to affordability issue" + reviewedInfo;
        }

        // 🟢 APPROVE
        loan.setStatus(LoanStatus.APPROVED);
        loan.setApprovedByAdmin(admin);            // ✅ correct type
        loan.setApprovedAt(LocalDateTime.now());
        loan.setProcessedAt(LocalDateTime.now());

        loanRepo.save(loan);

        return "Loan approved by " + admin.getName()
                + " (" + admin.getRole() + ")"
                + reviewedInfo;
    }

    public String rejectLoan(Long loanId, String reason) {

        LoanApplication loan = loanRepo.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));

        loan.setStatus(LoanStatus.REJECTED);
        loan.setRejectionReason(reason);

        loanRepo.save(loan);

        return "Loan rejected successfully";
    }

    public List<LoanPayment> getPayments(Long loanId) {

        return paymentRepo.findByLoanId(loanId);
    }

    public List<EmiScheduleResponse> getEmiSchedule(Long loanId) {

        List<LoanEmiSchedule> emis = emiRepo.findByLoanId(loanId);

        return emis.stream()
                .map(emi -> EmiScheduleResponse.builder()
                        .emiNumber(emi.getEmiMonth())
                        .dueDate(emi.getDueDate())
                        .emiAmount(emi.getEmiAmount())
                        .status(emi.getStatus().name())
                        .build())
                .toList();
    }
}
