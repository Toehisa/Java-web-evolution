package springapp.component.scope_lifecycle_predestroy_preconstruct.proxy_cglib_resolve_3;


import jakarta.annotation.PostConstruct;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Scope(
        scopeName = ConfigurableBeanFactory.SCOPE_PROTOTYPE,
        proxyMode = ScopedProxyMode.TARGET_CLASS
)
public class TraceToken {
    private final UUID id = UUID.randomUUID();

    @PostConstruct
    private void init() {
        System.out.println("Token has been init: " + id);
    }

    public UUID getId() {
        return id;
    }
}
