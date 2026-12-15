package springapp.component.scope_lifecycle_predestroy_preconstruct.shadow_problem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class AppStart {
    public static void main(String[] args) {
        try (ConfigurableApplicationContext context = SpringApplication.run(AppStart.class, args)) {
            BrokenOrderProcessor orderProcessor = context.getBean(BrokenOrderProcessor.class);
            TraceToken traceToken = context.getBean(TraceToken.class);

            orderProcessor.process();
            orderProcessor.process();
            orderProcessor.process();

            traceToken.destroy();
        }
    }
}
