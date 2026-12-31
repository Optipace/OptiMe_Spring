package com.employee.EmployeeProfileService.controller;

import com.employee.EmployeeProfileService.dto.request.*;
import com.employee.EmployeeProfileService.dto.response.*;
import com.employee.EmployeeProfileService.model.Employee;
import com.employee.EmployeeProfileService.service.EmployeeInternalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee/internal")
@RequiredArgsConstructor
public class EmployeeInternalController {

    private final EmployeeInternalService empInternalService;

    @PostMapping("/createProfile")
    public SingleResponse<?> createProfile(@Valid @RequestBody EmployeeProfileRequest request){
        return empInternalService.createProfile(request);
    }

    @GetMapping("/getProfile")
    public SingleResponse<EmployeeGetProfileResponse> getProfile(@RequestParam String employeeId){
        return empInternalService.getProfile(employeeId);
    }

    @PostMapping("/completeProfile")
    public ResponseEntity<SingleResponse<Employee>> completeProfile(@RequestBody CompleteProfileRequest request){
        SingleResponse<Employee> response = empInternalService.completeProfile(request);
        return ResponseEntity.status(200).body(response);
    }

    @GetMapping("/getEmployeeByUserId")
    SingleResponse<Long> getEmployeeByUserId(@RequestParam Long userId){
        return empInternalService.getEmployeeByUserId(userId);
    }

    @GetMapping("/getMasterDetails")
    public SingleResponse<?> getMasterDetails(){
        return empInternalService.getMasterDetails();
    }

    @GetMapping("/checkEmployeeByEmployeeId")
    public boolean checkEmployeeByEmployeeId(@RequestParam("employeeId") Long employeeId){
        return empInternalService.checkEmployeeByEmployeeId(employeeId);
    }

    @PutMapping("/updateEmployeeAccountStatus/{empId}")
    public ResponseEntity<SingleResponse<?>> updateEmployeeAccountStatus(@PathVariable Long empId) {
        SingleResponse<?> response = empInternalService.updateEmployeeAccountStatus(empId);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/updateEmployeeIsDisContinued/{empId}")
    public ResponseEntity<SingleResponse<?>> updateEmployeeIsDisContinued(@PathVariable Long empId) {
        SingleResponse<?> response = empInternalService.updateEmployeeIsDisContinued(empId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/getEmployeeById")
    public SingleResponse<EmployeeInternalResponse> getEmployeeById(@RequestParam("employeeId")Long employeeId){
        return empInternalService.getEmployeeById(employeeId);
    }

    @DeleteMapping("/deleteIdentity")
    public SingleResponse<?> deleteIdentity(@RequestParam("employeeId") String employeeId){
        return empInternalService.deleteIdentity(employeeId);
    }

    @GetMapping("/getFeedback")
    public SingleResponse<List<FeedbackResponse>> getFeedback(){
        return empInternalService.getFeedback();
    }

    @PutMapping("/updateFeedback")
    public SingleResponse<?> updateFeedback(@RequestBody FeedbackUpdateRequest request){
        return empInternalService.updateFeedback(request);
    }

    @GetMapping("/checkWorkTypeById")
    public boolean getWorkTypeId(@RequestParam("workTypeId")Long workTypeId){
        return empInternalService.getWorkTypeId(workTypeId);
    }

    @GetMapping("/getAllEmployee")
    public SingleResponse<PageResponse<EmployeeResponse>> getAllEmployee(
            Pageable pageable,
            @RequestParam(value = "search", required = false) String search) {
        SingleResponse<PageResponse<EmployeeResponse>> response = empInternalService.getAllEmployee(pageable, search);
        return response;
    }

    @GetMapping("/getAllEmployeeIdAndName")
    public SingleResponse<List<EmployeeIdNameOfficeIdResponse>> getAllEmployeeIdAndName(){
        SingleResponse<List<EmployeeIdNameOfficeIdResponse>> response = empInternalService.getAllEmployeeIdAndName();
        return response;
    }

    @GetMapping("/getAllEmployeeId")
    public SingleResponse<ListOfEmployeeIdResponse> getAllEmployeeId(){
        return empInternalService.getAllEmployeeId();
    }

    @GetMapping("/isHrEmpId")
    public boolean isHrEmployeeId(@RequestParam("employeeId") Long hrEmpId){
        return empInternalService.isHrEmployeeId(hrEmpId);
    }

    @GetMapping("/getAllAdmin")
    public SingleResponse<PageResponse<ListOfAdminInternalResponse>> getAllAdminDetails(Pageable pageable){
        return empInternalService.getAllAdminDetails(pageable);
    }

    @GetMapping("/getEmployeeName")
    public SingleResponse<?> getEmployeeName(@RequestParam Long employeeId){
       return empInternalService.getEmployeeName(employeeId);
    }
    @GetMapping("/getEmployeeOfficeId")
    public SingleResponse<Long> getEmployeeOfficeId(@RequestParam Long employeeId){
        return empInternalService.getEmployeeOfficeId(employeeId);
    }

    @PutMapping("/updateProfile")
    public ResponseEntity<SingleResponse<?>> updateProfile(@RequestBody AdminUpdateEmployeeRequest request){
        SingleResponse<?> response = empInternalService.updateProfile(request);
        return ResponseEntity.status(200).body(response);
    }

    @GetMapping("/getDesignations")
    public SingleResponse<List<EmployeeDesignationResponse>> getDesignations() {
        return empInternalService.getDesignations();
    }

    @PostMapping("/addDesignation")
    public SingleResponse<EmployeeDesignationResponse> addDesignation(@Valid @RequestBody DesignationRequest request) {
        return empInternalService.addDesignation(request);
    }

    @PutMapping("/updateDesignation")
    public SingleResponse<EmployeeDesignationResponse> updateDesignation(@Valid @RequestBody UpdateDesignationRequest request) {
        return empInternalService.updateDesignation(request);
    }

    @PutMapping("/deleteDesignation/{id}")
    public SingleResponse<?> deleteDesignation(@PathVariable("id") Long id) {
        return empInternalService.deleteDesignation(id);
    }

    @PutMapping("/activateDesignation/{id}")
    public SingleResponse<EmployeeDesignationResponse> activateDesignation(@PathVariable("id") Long id) {
        return empInternalService.activateDesignation(id);
    }
}
