package com.andrey.microservices.authservice.outbox;

import com.andrey.microservices.events.UserCreated;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class OutboxPublisher {

    private final OutboxEventRepository outboxEventRepository;
    private final KafkaTemplate<String, UserCreated> kafkaTemplate;
    private final ObjectMapper objectMapper;

    @Scheduled(fixedDelay = 5000)
    public void publishEvents() {

        List<OutboxEvent> events =
                outboxEventRepository
                        .findTop100ByPublishedFalseOrderByCreatedAtAsc();

        for (OutboxEvent event : events) {
            publishEvent(event);
        }
    }

    private void publishEvent(OutboxEvent outboxEvent) {

        try {
            JsonNode json =
                    objectMapper.readTree(outboxEvent.getPayload()); // Пока что так чтобы проще было дебажить

            UserCreated userCreated = UserCreated.newBuilder()
                    .setUserId(json.get("userId").asText())
                    .setEmail(json.get("email").asText())
                    .build();

            kafkaTemplate
                    .send(
                            outboxEvent.getTopic(),
                            outboxEvent.getAggregateId().toString(),
                            userCreated
                    )
                    .get();

            outboxEvent.setPublished(true);
            outboxEvent.setPublishedAt(LocalDateTime.now());
            outboxEvent.setLastAttemptAt(LocalDateTime.now());

            outboxEventRepository.save(outboxEvent);

            log.info(
                    "Published outbox event: id={}, type={}, topic={}",
                    outboxEvent.getId(),
                    outboxEvent.getEventType(),
                    outboxEvent.getTopic()
            );

        } catch (Exception exception) {

        outboxEvent.setRetryCount(
                outboxEvent.getRetryCount() + 1
        );

        outboxEvent.setLastAttemptAt(LocalDateTime.now());
        outboxEvent.setLastError(exception.getMessage());

        outboxEventRepository.save(outboxEvent);

        log.error(
                "Failed to publish outbox event: id={}",
                outboxEvent.getId(),
                exception
        );

        }
    }
}
