package com.example.loan_system.loan_application_system.Dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GuarantorDTO {

    private String name;
    private String address;
    private String occupation;

    private Double netWorth;
    private Double existingGuarantees;
}
