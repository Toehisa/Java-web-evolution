package springapp.component.scope_lifecycle_predestroy_preconstruct.lookup_cglib_generate_resolve_2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class AppStart {
    public static void main(String[] args) {
        try(ConfigurableApplicationContext context = SpringApplication.run(AppStart.class, args)){
            LookupOrderProcessor orderProcessor = context.getBean(LookupOrderProcessor.class);
            orderProcessor.process();
            orderProcessor.process();
            orderProcessor.process();
        }
    }
}
