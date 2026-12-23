package springapp.component.spring_kafka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.kafka.core.KafkaTemplate;
import springapp.component.spring_kafka.user.dto.CreateUserRequest;
import springapp.component.spring_kafka.user.kafka.event.UserCreatedEvent;
import springapp.component.spring_kafka.user.service.UserService;
import springapp.component.spring_mvc.user.entity.User;

@SpringBootApplication
public class AppStart {
    public static void main(String[] args) {
        ConfigurableApplicationContext applicationContext = SpringApplication.run(AppStart.class);
        UserService userService = applicationContext.getBean(UserService.class);
        userService.create(new CreateUserRequest("Anton", "gma3il@gmail.com"));
    }
}
