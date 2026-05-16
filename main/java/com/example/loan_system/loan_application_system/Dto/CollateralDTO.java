package com.example.loan_system.loan_application_system.Dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CollateralDTO {

    private String propertyAddress;
    private String ownerName;
    private Double propertyValue;
}
