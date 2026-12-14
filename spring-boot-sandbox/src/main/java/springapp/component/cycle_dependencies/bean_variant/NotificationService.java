package springapp.component.cycle_dependencies.bean_variant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import springapp.component.cycle_dependencies.bean_variant.infrastructure.MessageFormatter;
import springapp.component.cycle_dependencies.bean_variant.infrastructure.NotificationChannel;

@Service
public class NotificationService {
    private final MessageFormatter messageFormatter;
    private final NotificationChannel defaultChannel;
    private final NotificationChannel urgentChannel;

    @Autowired
    public NotificationService(
            @Qualifier("smsChannel")
            NotificationChannel urgentChannel,
            MessageFormatter messageFormatter,
            NotificationChannel defaultChannel
    ) {
        this.messageFormatter = messageFormatter;
        this.defaultChannel = defaultChannel;
        this.urgentChannel = urgentChannel;
    }

    public void send(String recipient, String text, boolean urgent) {
        text = messageFormatter.format(recipient, text);

        if (urgent) {
            System.out.println(urgentChannel.send(recipient, text));
        } else {
            System.out.println(defaultChannel.send(recipient, text));
        }
    }
}
