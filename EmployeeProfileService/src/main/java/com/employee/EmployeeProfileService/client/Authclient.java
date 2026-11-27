package com.employee.EmployeeProfileService.client;

import com.employee.EmployeeProfileService.dto.request.UpdatePersonalEmailRequest;
import com.employee.EmployeeProfileService.dto.response.SingleResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "AUTH-SERVICE")
public interface Authclient {
    @PutMapping("/api/auth/internal/updatePersonalEmail")
    public ResponseEntity<SingleResponse<?>> updatePersonalEmail(@RequestBody UpdatePersonalEmailRequest request);
}
