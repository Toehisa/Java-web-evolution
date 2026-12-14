package springapp.component.cycle_dependencies.event_variant.infrastructure;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Qualifier("smsChannel")
@Component
public class SmsChannel implements NotificationChannel {
    @Override
    public String send(String recipient, String formattedMessage) {
        return "[SMS -> " + recipient + "]: " + formattedMessage;
    }
}
