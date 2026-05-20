package com.example.loan_system.loan_application_system.Entity;

import com.example.loan_system.loan_application_system.Enum.Role;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "users")
@Inheritance(strategy = InheritanceType.JOINED)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;

    @Column(nullable = false)
    private String password;

    private String mobile;
    @Enumerated(EnumType.STRING)
    private Role role;

}
