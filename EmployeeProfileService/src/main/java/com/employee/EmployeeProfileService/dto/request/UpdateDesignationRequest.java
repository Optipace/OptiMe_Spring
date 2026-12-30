package com.employee.EmployeeProfileService.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UpdateDesignationRequest {
    @NotNull(message = "Designation ID is required")
    private Long id;

    @NotBlank(message = "Designation name cannot be blank")
    @Size(max = 100, message = "Designation name must not exceed 100 characters")
    private String designation;
}
