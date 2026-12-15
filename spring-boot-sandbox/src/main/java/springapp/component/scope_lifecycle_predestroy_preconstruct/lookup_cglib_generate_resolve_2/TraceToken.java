package springapp.component.scope_lifecycle_predestroy_preconstruct.lookup_cglib_generate_resolve_2;


import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Scope(scopeName = ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class TraceToken implements AutoCloseable {
    private final UUID id = UUID.randomUUID();

    @PostConstruct
    private void init() {
        System.out.println("Token has been init: " + id);
    }

    @PreDestroy
    private void destroy() {
        System.out.println("Token has been destroyed: " + id + "\n");
    }

    @Override
    public void close() {
        destroy();
    }
}
