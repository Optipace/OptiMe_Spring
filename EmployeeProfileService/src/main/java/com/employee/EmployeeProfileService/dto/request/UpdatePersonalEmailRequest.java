package com.employee.EmployeeProfileService.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class UpdatePersonalEmailRequest {
    private Long id;
    private String personalEmail;
}
