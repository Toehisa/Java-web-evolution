package springapp.component.bean_scope_primary_quailifier.infrastructure;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope(ConfigurableBeanFactory.SCOPE_SINGLETON)
//@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class MessageFormatter {
    public String format(String recipient, String text) {
        return "[TO: " + recipient + "] " + text;
    }
}
