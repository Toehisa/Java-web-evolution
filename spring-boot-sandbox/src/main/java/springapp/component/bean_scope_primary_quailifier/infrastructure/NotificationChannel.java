package springapp.component.bean_scope_primary_quailifier.infrastructure;


public interface NotificationChannel {
    String send(String recipient, String formattedMessage);
}
