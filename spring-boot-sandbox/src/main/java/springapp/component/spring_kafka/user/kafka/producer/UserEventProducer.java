package springapp.component.spring_kafka.user.kafka.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import springapp.component.spring_kafka.user.kafka.event.UserCreatedEvent;
import springapp.component.spring_kafka.user.kafka.topic.UserTopicConfig;

@Component
public class UserEventProducer {
    private final KafkaTemplate<String, UserCreatedEvent> kafkaTemplate;

    @Autowired
    public UserEventProducer(KafkaTemplate<String, UserCreatedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    //Ивент листенер смотрит на то что передается в параметрах и по параметру понимает что именно этот метод надо вызывать
    //когда вызывается eventPublisher.publishEvent(event);
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, fallbackExecution = true)
    public void sendEvent(UserCreatedEvent event) {
        kafkaTemplate.send(
                UserTopicConfig.USER_CREATED_TOPIC, //topic - в какой топик
                String.valueOf(event.userId()),     //key - выбор партиции
                event                               //value - уйдёт как JSON
        );
    }
}
