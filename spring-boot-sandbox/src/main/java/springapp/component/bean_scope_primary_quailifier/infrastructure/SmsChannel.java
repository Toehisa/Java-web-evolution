package springapp.component.bean_scope_primary_quailifier.infrastructure;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Qualifier("smsChannel")
@Component
public class SmsChannel implements NotificationChannel{
    @Override
    public String send(String recipient, String formattedMessage) {
        return "[SMS -> " + recipient + "]: " + formattedMessage;
    }
}
