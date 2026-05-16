package com.example.loan_system.loan_application_system.Dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LiabilityDTO {

    private String type; // employer/friends/etc
    private Double amount;
}
