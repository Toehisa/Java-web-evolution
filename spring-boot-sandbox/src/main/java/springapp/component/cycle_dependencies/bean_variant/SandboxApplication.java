package springapp.component.cycle_dependencies.bean_variant;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

//@SpringBootApplication
public class SandboxApplication {
    public static void main(String[] args) {
        try (ConfigurableApplicationContext context = SpringApplication.run(SandboxApplication.class, args)) {
            NotificationAuditOrchestrator notificationAuditOrchestrator = context.getBean(NotificationAuditOrchestrator.class);
            notificationAuditOrchestrator.sendNotifyAndAudit("Gandon", "Salam", true);
        }
    }
}
