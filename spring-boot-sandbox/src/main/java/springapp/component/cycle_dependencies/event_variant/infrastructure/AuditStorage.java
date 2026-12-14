package springapp.component.cycle_dependencies.event_variant.infrastructure;

import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.Collections;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

@Component
public class AuditStorage {
    private final Queue<String> events = new ConcurrentLinkedQueue<>();

    public void save(String event) {
        Objects.requireNonNull(event);
        events.add(event);
    }

    public Collection<String> getEvents() {
        return Collections.unmodifiableCollection(events);
    }

    public int size() {
        //Костыль потому что ConcurrentLinkedQueue каждый раз по новой считает размер.
        //Правильно сделать счетчик
        return events.size();
    }
}
