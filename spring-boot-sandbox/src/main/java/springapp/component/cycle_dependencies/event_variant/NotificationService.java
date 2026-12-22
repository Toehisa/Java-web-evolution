package springapp.component.cycle_dependencies.event_variant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import springapp.component.cycle_dependencies.event_variant.infrastructure.MessageFormatter;
import springapp.component.cycle_dependencies.event_variant.infrastructure.NotificationChannel;

@Service
public class NotificationService {
    private final MessageFormatter messageFormatter;
    private final NotificationChannel defaultChannel;
    private final NotificationChannel urgentChannel;
    private final ApplicationEventPublisher eventPublisher;

    @Autowired
    public NotificationService(
            @Qualifier("smsChannel")
            NotificationChannel urgentChannel,
            MessageFormatter messageFormatter,
            NotificationChannel defaultChannel,
            ApplicationEventPublisher eventPublisher
    ) {
        this.messageFormatter = messageFormatter;
        this.defaultChannel = defaultChannel;
        this.urgentChannel = urgentChannel;
        this.eventPublisher = eventPublisher;
    }

    public void send(String recipient, String text, boolean urgent) {
        text = messageFormatter.format(recipient, text);

        if (urgent) {
            System.out.println(urgentChannel.send(recipient, text));
        } else {
            System.out.println(defaultChannel.send(recipient, text));
        }

        eventPublisher.publishEvent(new NotificationSentEvent(recipient, text));
    }
}
