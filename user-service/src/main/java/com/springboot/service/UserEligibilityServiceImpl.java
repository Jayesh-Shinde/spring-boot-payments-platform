package com.springboot.service;

import com.springboot.dto.response.UserEligibilityResponse;
import com.springboot.entity.User;
import com.springboot.entity.UserStatus;
import org.springframework.stereotype.Service;

@Service
public class UserEligibilityServiceImpl implements UserEligibilityService {
    @Override
    public UserEligibilityResponse getUserEligibility(User user) {
        if (user.getStatus() != UserStatus.ACTIVE) {
            return UserEligibilityResponse.notEligibileResponse(user.getStatus().toString());
        }

        return UserEligibilityResponse.eligibileResponse();
    }
}
