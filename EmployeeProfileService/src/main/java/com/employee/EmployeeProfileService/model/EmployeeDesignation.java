package com.employee.EmployeeProfileService.model;

import com.employee.EmployeeProfileService.enums.DesignationStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "employee_designation")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDesignation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Employee designation cannot be blank")
    @Column(nullable = false, unique = true, length = 100)
    private String designation;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20, columnDefinition = "varchar(20) default 'ACTIVE'")
    private DesignationStatus status = DesignationStatus.ACTIVE;
}
