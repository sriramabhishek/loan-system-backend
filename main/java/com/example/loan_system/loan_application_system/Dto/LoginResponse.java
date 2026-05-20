package com.example.loan_system.loan_application_system.Dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResponse {

    private Long userId;

    private String name;

    private String email;

    private String role;

    private String message;
}
