package com.andrey.microservices.authservice.kafka;

import com.andrey.microservices.events.UserCreated;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserCreatedProducer {

    private final KafkaTemplate<String, UserCreated> kafkaTemplate;

    public void send(UserCreated event) {

        kafkaTemplate.send(
                "user.created",
                event.getUserId().toString(),
                event
        );
    }
}
