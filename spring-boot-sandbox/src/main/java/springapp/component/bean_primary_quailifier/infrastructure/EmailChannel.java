package springapp.component.bean_primary_quailifier.infrastructure;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class EmailChannel implements NotificationChannel{
    @Override
    public String send(String recipient, String formattedMessage) {
        return "[EMAIL -> " + recipient + "]: " + formattedMessage;
    }
}
