package com.employee.AuthService.service.impl;

import com.employee.AuthService.client.EmployeeClient;
import com.employee.AuthService.dto.request.AuthIdentityRequest;
import com.employee.AuthService.dto.request.UpdateIdentityRequest;
import com.employee.AuthService.dto.request.UpdatePersonalEmailRequest;
import com.employee.AuthService.dto.response.*;
import com.employee.AuthService.enums.CustomStatus;
import com.employee.AuthService.enums.RoleEnum;
import com.employee.AuthService.exception.CustomException;
import com.employee.AuthService.model.User;
import com.employee.AuthService.repository.UserRepository;
import com.employee.AuthService.service.InternalService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
@Slf4j
public class InternalServiceImpl implements InternalService {

    private final UserRepository userRepository;

    private final EmployeeClient employeeClient;

    @Override
    public SingleResponse<NewUserResponse> createIdentity(AuthIdentityRequest request) {

        log.info("The creater Id is {}", request.getCreatedBy());

//        User user = userRepository.findByEmployeeId(request.getCreatedBy())
//                .orElseThrow(() -> new CustomException("Admin ID not found", HttpStatus.NOT_FOUND));
        User user = userRepository.findById(request.getCreatedBy())
                .orElseThrow(() -> new CustomException(null, CustomStatus.ADMIN_NOT_FOUND, 404));

        if (!user.getRole().equals(RoleEnum.ADMIN)) {
            throw new CustomException(null, CustomStatus.UNAUTHORISED_ACCESS, 401);
        }
        if (userRepository.findByEmployeeId(request.getEmployeeId()).isPresent()) {
            throw new CustomException(null, CustomStatus.EMPLOYEE_ID_ALREADY_EXISTS, 409);
        }

        if (userRepository.findByEmailId(request.getEmailId()).isPresent()) {
            throw new CustomException(null, CustomStatus.EMAIL_ID_EXISTS, 409);
        }

        if (request.getRole() != RoleEnum.ADMIN) {
            if (userRepository.findByContact(request.getContact()).isPresent()) {
                throw new CustomException(null, CustomStatus.CONTACT_EXISTS, 409);
            }
        }


        User newUser = new User();
        newUser.setUserName(request.getEmployeeName());
        newUser.setEmployeeId(request.getEmployeeId());
        newUser.setEmailId(request.getEmailId());
        newUser.setContact(request.getContact());
//        newUser.setRegisterStatus(RegisterEnum.N);
        newUser.setRole(request.getRole());
        newUser.setCreatedOn(LocalDateTime.now());
        newUser.setCreatedBy(request.getCreatedBy());
        newUser.setUserStatus(request.getAccountStatus());
        newUser = userRepository.save(newUser);

        NewUserResponse newUserResponse = new NewUserResponse(newUser.getId());

        return new SingleResponse<>(
                newUserResponse,
                CustomStatus.SUCCESS
        );
    }

    @Override
    public SingleResponse<?> updateIdentity(UpdateIdentityRequest request) {
        User user = (request.getId() != null
                ? userRepository.findById(request.getId())
                : userRepository.findByEmployeeId(request.getEmployeeId()))
                .orElseThrow(() ->
                        new CustomException(
                                null,
                                request.getId() != null ? CustomStatus.USER_NOT_FOUND : CustomStatus.EMPLOYEE_ID_NOT_FOUND,
                                404
                        ));
        if (request.getEmployeeId() != null && !request.getEmployeeId().isBlank()) {
            String newEmployeeId = request.getEmployeeId().trim();
            if (!newEmployeeId.equals(user.getEmployeeId())) {
                if (userRepository.findByEmployeeId(newEmployeeId).isPresent()) {
                    throw new CustomException(
                            "Employee ID already exists.",
                            CustomStatus.EMPLOYEE_ID_ALREADY_EXISTS,
                            409
                    );
                }
                user.setEmployeeId(newEmployeeId);
            }
        }
        if (request.getUserName() != null) {
            user.setUserName(request.getUserName());
        }
        if (request.getEmailId() != null) {
            user.setEmailId(request.getEmailId());
        }
        if (request.getContact() != null) {
            user.setContact(request.getContact());
        }
        if (request.getRole() != null) {
            user.setRole(request.getRole());
        }
        if (request.getUserStatus() != null) {
            user.setUserStatus(request.getUserStatus());
        }
        userRepository.save(user);
        return new SingleResponse<>(
                null,
                CustomStatus.SUCCESS
        );
    }

    @Override
    public UserStatusGatewayResponse getUserStatus(Long id) {
        User userResponse= userRepository.findById(id).orElse(null);

        if(userResponse == null){
            return new UserStatusGatewayResponse(
                    null,
                    null
            );
        }
        return new UserStatusGatewayResponse(
                userResponse.getUserStatus(),
                userResponse.getIsDiscontinued()
        );
    }

    @Override
    public SingleResponse<?> updatePersonalEmail(UpdatePersonalEmailRequest request) {
        User userDetail = userRepository.findById(request.getId()).orElseThrow(
                ()->new CustomException(null,CustomStatus.USER_NOT_FOUND,404)
        );
        userDetail.setPersonalEmail(request.getPersonalEmail());
        userRepository.save(userDetail);
        return new SingleResponse<>(null,CustomStatus.SUCCESS);
    }

    @Override
    @Transactional
    public ApiResponse<?> deleteIdentity(String employeeId) {
        userRepository.findByEmployeeId(employeeId).ifPresent(user -> {
            userRepository.delete(user);
            log.info("Rollback executed: User {} deleted.", employeeId);
        });

        // We return 200 OK even if the user wasn't found, because the end goal
        // (making sure the user doesn't exist) is achieved either way!
        return new ApiResponse<>(
                true,
                "User identity rollback processed",
                null,
                LocalDateTime.now(),
                200
        );
    }
}
