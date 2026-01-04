package com.springboot.dto.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor(force = true)
@EqualsAndHashCode(callSuper = true)
public class UserCreatedEvent extends UserEvent {

    private final String email;

    public UserCreatedEvent(UUID userId, String email) {
        super(userId);
        this.email = email;
    }
}
