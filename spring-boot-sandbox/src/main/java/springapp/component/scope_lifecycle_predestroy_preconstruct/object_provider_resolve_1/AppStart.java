package springapp.component.scope_lifecycle_predestroy_preconstruct.object_provider_resolve_1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class AppStart {
    public static void main(String[] args) {
        try (ConfigurableApplicationContext context = SpringApplication.run(AppStart.class, args)) {
            ProviderOrderProcessor orderProcessor = context.getBean(ProviderOrderProcessor.class);

            orderProcessor.process();
            orderProcessor.process();
            orderProcessor.process();
        }
    }
}
