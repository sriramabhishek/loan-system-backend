package com.example.loan_system.loan_application_system.Dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AssetDTO {

    private String type; // cash/property/investment
    private Double value;
    private String description;
}
