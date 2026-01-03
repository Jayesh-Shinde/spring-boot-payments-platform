package com.springboot.service;

import com.springboot.dto.requests.UpdateUserStatusRequest;
import com.springboot.dto.response.UserResponse;

import java.util.UUID;

public interface UserStatusService {
    UserResponse updateUserStatus(UUID id, UpdateUserStatusRequest request);
}
