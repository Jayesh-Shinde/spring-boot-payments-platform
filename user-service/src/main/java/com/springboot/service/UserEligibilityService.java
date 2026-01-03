package com.springboot.service;

import com.springboot.dto.response.UserEligibilityResponse;
import com.springboot.entity.User;

public interface UserEligibilityService {
    UserEligibilityResponse getUserEligibility(User user);
}
