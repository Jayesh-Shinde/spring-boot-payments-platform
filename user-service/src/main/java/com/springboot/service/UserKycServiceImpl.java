package com.springboot.service;

import com.springboot.component.UserEventPublisher;
import com.springboot.dto.events.KycStatusUpdatedEvent;
import com.springboot.dto.requests.UpdateUserKycServiceRequest;
import com.springboot.dto.response.UserResponse;
import com.springboot.entity.KycStatus;
import com.springboot.entity.User;
import com.springboot.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserKycServiceImpl implements UserKycService {

    private final UserRepository userRepository;
    private final UserEventPublisher userEventPublisher;

    @Override
    @Transactional
    public UserResponse updateKycStatus(UUID id, UpdateUserKycServiceRequest request) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        if (
                Arrays.stream(KycStatus.values()).noneMatch(item -> item.name().equals(request.getKycService()))
        ) {
            throw new RuntimeException("Invalid Kyc Service Status");
        }

        KycStatus from = user.getKycStatus();
        KycStatus to = KycStatus.valueOf(request.getKycService());

        if (!checkKycStatusTransition(from, to)) {
            throw new RuntimeException("Invalid Kyc transition");
        }
        user.updateKycStatus(KycStatus.valueOf(request.getKycService()));
        userEventPublisher.publish(new KycStatusUpdatedEvent(id, from.name(), to.name(), request.getComments()));
        return new UserResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getStatus().toString(),
                user.getPhone(),
                user.getKycStatus().toString()
        );
    }

    private boolean checkKycStatusTransition(KycStatus from, KycStatus to) {

        return switch (from) {
            case PENDING -> to == KycStatus.REJECTED || to == KycStatus.VERIFIED;
            case NOT_STARTED -> to == KycStatus.PENDING;
            case REJECTED, VERIFIED -> false;
        };
    }
}
