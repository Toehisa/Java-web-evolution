package springapp.component.scope_lifecycle_predestroy_preconstruct.object_provider_resolve_1;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProviderOrderProcessor {
    private final ObjectProvider<TraceToken> traceTokenProvider;

    @Autowired
    public ProviderOrderProcessor(ObjectProvider<TraceToken> traceToken) {
        this.traceTokenProvider = traceToken;
    }

    public void process() {
        try (TraceToken token = traceTokenProvider.getObject()) {
            System.out.println("token hash: " + System.identityHashCode(token));
        }
    }
}
