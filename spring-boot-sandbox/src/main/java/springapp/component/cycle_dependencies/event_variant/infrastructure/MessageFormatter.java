package springapp.component.cycle_dependencies.event_variant.infrastructure;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope(ConfigurableBeanFactory.SCOPE_SINGLETON)
public class MessageFormatter {
    public String format(String recipient, String text) {
        return "[TO: " + recipient + "] " + text;
    }
}
