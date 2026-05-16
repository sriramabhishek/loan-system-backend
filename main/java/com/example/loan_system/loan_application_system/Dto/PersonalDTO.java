package com.example.loan_system.loan_application_system.Dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PersonalDTO {

    @NotBlank(message = "Full name is required")
    private String fullName;

    @Pattern(regexp = "[A-Z]{5}[0-9]{4}[A-Z]{1}",
            message = "Invalid PAN format")
    private String panNumber;


    private String fatherOrHusbandName;

    private String gender;
    private String maritalStatus;
    private String category;

    @NotBlank(message = "Age is required")
    private Integer age;

    @NotBlank(message = "dob is required")
    private String dob;

    @Pattern(regexp = "^[6-9]\\d{9}$",
            message = "Invalid mobile number")
    private String mobile;

    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Address is required")
    private String currentAddress;
    private String permanentAddress;

}
