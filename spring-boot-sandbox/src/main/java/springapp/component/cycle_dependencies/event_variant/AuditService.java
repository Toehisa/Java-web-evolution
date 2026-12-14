package springapp.component.cycle_dependencies.event_variant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import springapp.component.cycle_dependencies.event_variant.infrastructure.AuditStorage;

@Service
public class AuditService {
    private static final String ADMIN_EMAIL = "admin@company.com";
    private static final int ALERT_THRESHOLD = 3;

    private final AuditStorage auditStorage;
    private final NotificationService notificationService;


    @Autowired
    public AuditService(AuditStorage auditStorage, NotificationService notificationService) {
        this.auditStorage = auditStorage;
        this.notificationService = notificationService;
    }

    /*
    Второй способ защиты от рекурсии, но он хуже тк требует модификатор public от ADMIN_EMAIL
    @EventListener(condition = "#event.recipient() != '" + ADMIN_EMAIL + "'")
    */
    @EventListener
    public void onNotificationSent(NotificationSentEvent event) {
        System.out.println("Event listener отработал");
        String entry = "Sent to [" + event.recipient() + "]: " + event.text();
        auditStorage.save(entry);
        //Первый способ защиты от рекурсии
        if (ADMIN_EMAIL.equals(event.recipient())) {
            System.out.println("Защита от рекурсии отработала");
            return;
        }

        if (auditStorage.size() > ALERT_THRESHOLD) {
            notificationService.send(
                    ADMIN_EMAIL,
                    "High notification volume detected: " + auditStorage.size() + " events",
                    true
            );
        }
    }
}
