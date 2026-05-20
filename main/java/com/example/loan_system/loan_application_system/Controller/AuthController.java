package com.example.loan_system.loan_application_system.Controller;

import com.example.loan_system.loan_application_system.Dto.UserRequest;
import com.example.loan_system.loan_application_system.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }
    @PostMapping("/register-officer")
    public ResponseEntity<?> registerOfficer(@RequestBody UserRequest request) {
        return ResponseEntity.ok(userService.createOfficer(request));
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(
            @RequestBody UserRequest request
    ) {
        return ResponseEntity.ok(
                userService.createUser(request)
        );
    }

    @PostMapping("/register-admin")
    public ResponseEntity<?> registerAdmin(
            @RequestBody UserRequest request
    ) {
        return ResponseEntity.ok(
                userService.createUser(request)
        );
    }
}
