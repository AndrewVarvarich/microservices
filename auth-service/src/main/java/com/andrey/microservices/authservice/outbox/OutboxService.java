package com.andrey.microservices.authservice.outbox;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OutboxService {

    private final OutboxEventRepository outboxEventRepository;
    private final ObjectMapper objectMapper;

    public void saveUserCreatedEvent(UUID userId, String email) {

        try {
            Map<String, String> payload = Map.of(
                    "userId", userId.toString(),
                    "email", email
            );

            String serializedPayload = objectMapper.writeValueAsString(payload);

            OutboxEvent outboxEvent = OutboxEvent.builder()
                    .aggregateType("USER")
                    .aggregateId(userId)
                    .eventType("UserCreated")
                    .topic("user.created")
                    .payload(serializedPayload)
                    .createdAt(LocalDateTime.now())
                    .published(false)
                    .retryCount(0)
                    .build();

            outboxEventRepository.save(outboxEvent);

        } catch (JsonProcessingException exp) {
            throw new IllegalStateException("Failed to serialize UserCreated event", exp);
        }
    }
}
