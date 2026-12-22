package springapp.component.scope_lifecycle_predestroy_preconstruct.proxy_cglib_resolve_3;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProxyOrderProcessor {

    private final TraceToken traceToken;

    @Autowired
    protected ProxyOrderProcessor(TraceToken traceToken) {
        this.traceToken = traceToken;
    }

    public void process() {
        //При каждом вызове метода создается новый объект и после выполнения уходит в мусор
        System.out.println("Вызов метода 1:");
        System.out.println("token id: " + traceToken.getId());
        System.out.println("Вызов метода 2:");
        System.out.println("token id: " + traceToken.getId());
        System.out.println("Генерируется новый объект при любом вызове метода");
        System.out.println();
    }
}
