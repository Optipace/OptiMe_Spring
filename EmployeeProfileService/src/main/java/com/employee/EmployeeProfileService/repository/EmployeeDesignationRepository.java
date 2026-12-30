package com.employee.EmployeeProfileService.repository;

import com.employee.EmployeeProfileService.model.EmployeeDesignation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeDesignationRepository extends JpaRepository<EmployeeDesignation, Long> {
    Optional<EmployeeDesignation> findByDesignationIgnoreCase(String designation);
}
