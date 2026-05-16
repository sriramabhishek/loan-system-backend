package com.example.loan_system.loan_application_system.Repository;

import com.example.loan_system.loan_application_system.Entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {

}
