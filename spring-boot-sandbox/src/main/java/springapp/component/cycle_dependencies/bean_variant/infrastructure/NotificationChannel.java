package springapp.component.cycle_dependencies.bean_variant.infrastructure;


public interface NotificationChannel {
    String send(String recipient, String formattedMessage);
}
