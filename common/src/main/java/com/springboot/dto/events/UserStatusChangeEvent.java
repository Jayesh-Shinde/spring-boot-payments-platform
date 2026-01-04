package com.springboot.dto.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor(force = true)
@EqualsAndHashCode(callSuper = true)
public class UserStatusChangeEvent extends UserEvent {
    private final String oldStatus;
    private final String newStatus;
    private final String reason;

    public UserStatusChangeEvent(UUID userId, String oldStatus, String newStatus, String reason) {
        super(userId);
        this.oldStatus = oldStatus;
        this.newStatus = newStatus;
        this.reason = reason;
    }
}
