package springapp.component.cycle_dependencies.event_variant.infrastructure;


public interface NotificationChannel {
    String send(String recipient, String formattedMessage);
}
