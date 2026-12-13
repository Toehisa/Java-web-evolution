package springapp.component.cycle_dependencies.bean_variant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import springapp.component.cycle_dependencies.bean_variant.infrastructure.AuditStorage;

import java.util.ArrayList;
import java.util.List;

@Service
public class AuditService {
    private static final int ALERT_THRESHOLD = 3;

    private final NotificationService notificationService;
    private final AuditStorage auditStorage;

    @Autowired
    public AuditService(NotificationService notificationService, AuditStorage auditStorage) {
        this.notificationService = notificationService;
        this.auditStorage = auditStorage;
    }

    public void recordEvent(String recipient, String text) {
        String entry = "Sent to [" + recipient + "]: " + text;
        auditStorage.save(entry);
        System.out.println("[AUDIT] " + entry);

        //!SRP костыль
        if (auditStorage.size() > ALERT_THRESHOLD) {
            notificationService.send(
                    "admin@company.com",
                    "High notification volume detected: " + auditStorage.size() + " events",
                    true
            );
        }
    }
}
