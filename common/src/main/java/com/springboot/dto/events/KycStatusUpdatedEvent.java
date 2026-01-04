package com.springboot.dto.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor(force = true)
@EqualsAndHashCode(callSuper = true)
public class KycStatusUpdatedEvent extends UserEvent {
    private final String oldStatus;
    private final String newStatus;
    private final String reason;

    public KycStatusUpdatedEvent(UUID userId, String oldStatus, String reason, String newStatus) {
        super(userId);
        this.oldStatus = oldStatus;
        this.reason = reason;
        this.newStatus = newStatus;
    }
}
