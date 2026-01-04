package com.springboot.component;

import com.springboot.dto.events.KycStatusUpdatedEvent;
import com.springboot.dto.events.UserCreatedEvent;
import com.springboot.dto.events.UserStatusChangeEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class UserAuditListener {

    @Async
    @EventListener
    public void handleUserCreateEvent(UserCreatedEvent event) {
        System.out.println("User create event received:" + event);
        // call kafka later
    }

    @Async
    @EventListener
    public void handleUserStatusChangeEvent(UserStatusChangeEvent event) {
        System.out.println("User status change event :" + event);
        // call kafka later
    }

    @Async
    @EventListener
    public void handleKycStatusChangeEvent(KycStatusUpdatedEvent event) {
        System.out.println("Kyc status change event:" + event);
        // call kafka later
    }
}
