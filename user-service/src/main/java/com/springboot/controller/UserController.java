package com.springboot.controller;

import com.springboot.dto.requests.UpdateUserKycServiceRequest;
import com.springboot.dto.requests.UpdateUserStatusRequest;
import com.springboot.dto.requests.UserRequest;
import com.springboot.dto.response.UserEligibilityResponse;
import com.springboot.dto.response.UserResponse;
import com.springboot.service.UserEligibilityService;
import com.springboot.service.UserKycService;
import com.springboot.service.UserService;
import com.springboot.service.UserStatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final UserEligibilityService userEligibilityService;
    private final UserStatusService userStatusService;
    private final UserKycService userKycService;


    @PatchMapping("/{userId}/status")
    @ResponseStatus(HttpStatus.OK)
    public UserResponse updateUserStatus(@PathVariable UUID userId,
                                         @RequestBody UpdateUserStatusRequest request) {
        return userStatusService.updateUserStatus(userId, request);
    }

    @PatchMapping("/{userId}/kyc")
    @ResponseStatus(HttpStatus.OK)
    public UserResponse updateUserKycStatus(@PathVariable UUID userId,
                                            @RequestBody UpdateUserKycServiceRequest request) {
        return userKycService.updateKycStatus(userId, request);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse createUser(@RequestBody UserRequest requestBody) {
        var user = userService.createUser(requestBody);
        return new UserResponse(user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getStatus().toString(),
                user.getPhone(),
                user.getKycStatus().toString()
        );
    }

    @GetMapping(path = "/{userId}")
    @ResponseStatus(HttpStatus.OK)
    public UserResponse getUser(@PathVariable UUID userId) {
        var user = userService.getUserById(userId);
        return new UserResponse(user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getStatus().toString(),
                user.getPhone(),
                user.getKycStatus().toString()
        );
    }

    @GetMapping(path = "/{userId}/eligibility")
    @ResponseStatus(HttpStatus.OK)
    public UserEligibilityResponse getUserEligibility(@PathVariable UUID userId) {
        var user = userService.getUserById(userId);
        return userEligibilityService.getUserEligibility(user);
    }
}
