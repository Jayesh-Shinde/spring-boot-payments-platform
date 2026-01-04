package com.springboot.service;

import com.springboot.component.UserEventPublisher;
import com.springboot.dto.events.UserStatusChangeEvent;
import com.springboot.dto.requests.UpdateUserStatusRequest;
import com.springboot.dto.response.UserResponse;
import com.springboot.entity.User;
import com.springboot.entity.UserStatus;
import com.springboot.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserStatusServiceImpl implements UserStatusService {
    private final UserRepository userRepository;
    private final UserEventPublisher userEventPublisher;

    @Override
    @Transactional
    public UserResponse updateUserStatus(UUID id, UpdateUserStatusRequest request) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        if (
                Arrays.stream(UserStatus.values()).
                        noneMatch(item -> item.name().equals(request.getUserStatus()))
        ) {
            throw new RuntimeException("Invalid User Status");
        }
        UserStatus from = user.getStatus();
        UserStatus to = UserStatus.valueOf(request.getUserStatus());

        if (!checkUserStatusTransition(from, to)) {
            throw new RuntimeException("Invalid Status transition");
        }
        user.updateUserStatus(to);
        userEventPublisher.publish(new UserStatusChangeEvent(id, from.name(), to.name(), request.getComments()));
        return new UserResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getStatus().toString(),
                user.getPhone(),
                user.getKycStatus().toString()
        );

    }

    private boolean checkUserStatusTransition(UserStatus from, UserStatus to) {
        return switch (from) {
            case ACTIVE -> to == UserStatus.CLOSED || to == UserStatus.SUSPENDED;
            case SUSPENDED -> to == UserStatus.ACTIVE || to == UserStatus.CLOSED;
            case CLOSED -> false;
        };
    }


}
