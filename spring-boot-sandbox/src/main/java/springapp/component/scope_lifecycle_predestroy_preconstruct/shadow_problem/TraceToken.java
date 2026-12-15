package springapp.component.scope_lifecycle_predestroy_preconstruct.shadow_problem;


import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Scope(scopeName = ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class TraceToken {
    private final UUID id = UUID.randomUUID();

    @PostConstruct
    private void init() {
        System.out.println("TraceToken has been init");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("TraceToken has been destroy");
    }

    public UUID getId() {
        return id;
    }
}
