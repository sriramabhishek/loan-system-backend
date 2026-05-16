package com.example.loan_system.loan_application_system.Entity;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class PersonalDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String panNumber;
    private String fatherOrHusbandName;

    private String gender;
    private String maritalStatus;
    private String category; // SC/ST/OBC

    private Integer age;
    private String dob;

    private String mobile;
    private String email;

    private String currentAddress;
    private String permanentAddress;

    @ManyToOne
    @JsonIgnore
    private LoanApplication loanApplication;

}
