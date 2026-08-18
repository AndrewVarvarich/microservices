package com.andrey.microservices.userservice.kafka;

import com.andrey.microservices.events.UserCreated;
import com.andrey.microservices.userservice.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class UserCreatedConsumer {

    private final UserService userService;

    @KafkaListener(
            topics = "user.created",
            groupId = "user-service"
    )
    public void consume(UserCreated event) {

        userService.createFromEvent(event);
    }
}
