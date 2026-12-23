package springapp.component.spring_kafka.user.kafka.event;

import java.time.Instant;
import java.util.UUID;

public record UserCreatedEvent(
        UUID eventId,//уникальный ID самого события понадобится на консьюмере для отсеивания дублей
        UUID userId,
        String name,
        String email,
        Instant occurredAt//точное время, когда событие произошло
){}
