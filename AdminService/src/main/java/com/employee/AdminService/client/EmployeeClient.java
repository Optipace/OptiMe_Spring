package com.employee.AdminService.client;

import com.employee.AdminService.dto.request.AdminUpdateEmployeeRequest;
import com.employee.AdminService.dto.request.DesignationRequest;
import com.employee.AdminService.dto.request.EmployeeProfilePayload;
import com.employee.AdminService.dto.request.FeedbackUpdateRequest;
import com.employee.AdminService.dto.request.UpdateDesignationRequest;
import com.employee.AdminService.dto.response.*;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@FeignClient(name = "EMPLOYEE-PROFILE-SERVICE", url = "http://localhost:7072")
@FeignClient(name = "EMPLOYEE-PROFILE-SERVICE")
public interface EmployeeClient {
    @PostMapping("/api/employee/internal/createProfile")
    void createProfile(@RequestBody EmployeeProfilePayload payload);

    @DeleteMapping("/api/employee/internal/deleteIdentity")
    void deleteIdentity(@RequestParam("employeeId") String employeeId);

    @GetMapping("/api/employee/internal/getFeedback")
    SingleResponse<List<FeedbackResponse>> getFeedback();

    @PutMapping("/api/employee/internal/updateFeedback")
    SingleResponse<?> updateFeedback(@RequestBody FeedbackUpdateRequest request);

    @GetMapping("/api/employee/internal/getMasterDetails")
    SingleResponse<MasterEmployeeResponse> getMasterDetails();

    @GetMapping("/api/employee/internal/getAllEmployee")
    SingleResponse<PageResponse<EmployeeResponse>> getAllEmployee(
            @RequestParam("page") int page,
            @RequestParam("size") int size,
            @RequestParam(value = "search", required = false) String search);

    @GetMapping("/api/employee/internal/isHrEmpId")
    boolean isHrEmployeeId(@RequestParam("employeeId")Long hrEmpId);

    @GetMapping("/api/employee/internal/getAllAdmin")
    SingleResponse<PageResponse<ListOfAdminResponse>> getAllAdmin(Pageable pageable);

    @PutMapping("/api/employee/internal/updateProfile")
    SingleResponse<?> updateProfile(@RequestBody AdminUpdateEmployeeRequest request);

    @GetMapping("/api/employee/internal/getDesignations")
    SingleResponse<List<EmployeeDesignationResponse>> getDesignations();

    @PostMapping("/api/employee/internal/addDesignation")
    SingleResponse<EmployeeDesignationResponse> addDesignation(@RequestBody DesignationRequest request);

    @PutMapping("/api/employee/internal/updateDesignation")
    SingleResponse<EmployeeDesignationResponse> updateDesignation(@RequestBody UpdateDesignationRequest request);

    @PutMapping("/api/employee/internal/deleteDesignation/{id}")
    SingleResponse<?> deleteDesignation(@PathVariable("id") Long id);

    @PutMapping("/api/employee/internal/activateDesignation/{id}")
    SingleResponse<EmployeeDesignationResponse> activateDesignation(@PathVariable("id") Long id);
}
