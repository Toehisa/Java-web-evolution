package springapp.component.cycle_dependencies.event_variant;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SandboxApplication {
    public static void main(String[] args) {
        try (ConfigurableApplicationContext context = SpringApplication.run(SandboxApplication.class, args)) {
            NotificationService notificationService = context.getBean(NotificationService.class);
            notificationService.send("Gandon@company.com", "Shalomio", true);
            notificationService.send("Gandon@company.com", "Shalomio", true);
            notificationService.send("Gandon@company.com", "Shalomio", true);
            notificationService.send("Gandon@company.com", "Shalomio", true);
        }
    }
}
