package springapp.component.spring_kafka.user.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import springapp.component.spring_kafka.user.kafka.event.UserCreatedEvent;

@Service
public class UserEventConsumer {
    @KafkaListener(groupId = "some-service", topics = "user-service.user.created.v1")
    public void listener(UserCreatedEvent event) {
        System.out.println("Event " + event.eventId() + "was listened by some-service" );
    }
}
