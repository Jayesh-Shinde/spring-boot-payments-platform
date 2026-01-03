package com.springboot.service;

import com.springboot.dto.requests.UpdateUserKycServiceRequest;
import com.springboot.dto.response.UserResponse;

import java.util.UUID;

public interface UserKycService {
    UserResponse updateKycStatus(UUID id, UpdateUserKycServiceRequest request);
}
