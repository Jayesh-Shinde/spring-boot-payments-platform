package com.springboot.dto.events;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@NoArgsConstructor(force = true)
public class UserEvent {
    private final UUID userId;
    private final Instant eventAt;

    public UserEvent(UUID userId) {
        this.userId = userId;
        this.eventAt = Instant.now();
    }
}
