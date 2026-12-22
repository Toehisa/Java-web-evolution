package springapp.component.scope_lifecycle_predestroy_preconstruct.shadow_problem;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BrokenOrderProcessor {
    private final TraceToken traceToken;

    @Autowired
    public BrokenOrderProcessor(TraceToken traceToken) {
        this.traceToken = traceToken;
    }

    public void process() {
        System.out.println("token id: " + System.identityHashCode(traceToken));
    }
}
