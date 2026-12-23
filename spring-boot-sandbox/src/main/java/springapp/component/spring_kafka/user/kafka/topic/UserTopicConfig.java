package springapp.component.spring_kafka.user.kafka.topic;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.stereotype.Component;

@Component
public class UserTopicConfig {
    public static final String USER_CREATED_TOPIC = "user-service.user.created.v1";

    @Bean
    public NewTopic userCreatedTopic() {
        return TopicBuilder
                .name(USER_CREATED_TOPIC)
                .partitions(3)
                .replicas(1)
                .build();
    }
}
