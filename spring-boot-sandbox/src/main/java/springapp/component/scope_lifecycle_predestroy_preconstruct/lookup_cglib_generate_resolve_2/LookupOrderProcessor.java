package springapp.component.scope_lifecycle_predestroy_preconstruct.lookup_cglib_generate_resolve_2;

import org.springframework.beans.factory.annotation.Lookup;
import org.springframework.stereotype.Component;

@Component
public abstract class LookupOrderProcessor {
    @Lookup
    protected abstract TraceToken createToken(); //Объект генерируется через наследование и переопределение по возвращаемому значению

    public void process() {
        try(TraceToken token = createToken()) {
            System.out.println("token hash: " + System.identityHashCode(token));
        }
    }
}
