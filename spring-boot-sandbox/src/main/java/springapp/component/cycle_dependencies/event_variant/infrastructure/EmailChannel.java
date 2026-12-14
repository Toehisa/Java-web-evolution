package springapp.component.cycle_dependencies.event_variant.infrastructure;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class EmailChannel implements NotificationChannel {
    @Override
    public String send(String recipient, String formattedMessage) {
        return "[EMAIL -> " + recipient + "]: " + formattedMessage;
    }
}
