package springapp.component.cycle_dependencies.bean_variant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotificationAuditOrchestrator {
    private final NotificationService notificationService;
    private final AuditService auditService;

    @Autowired
    public NotificationAuditOrchestrator(NotificationService notificationService, AuditService auditService) {
        this.notificationService = notificationService;
        this.auditService = auditService;
    }

    public void sendNotifyAndAudit(String recipient, String text, boolean urgent) {
        notificationService.send(recipient, text, urgent);
        auditService.recordEvent(recipient, text);
    }
}
