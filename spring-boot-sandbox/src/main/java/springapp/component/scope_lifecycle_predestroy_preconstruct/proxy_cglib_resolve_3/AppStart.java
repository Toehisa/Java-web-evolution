package springapp.component.scope_lifecycle_predestroy_preconstruct.proxy_cglib_resolve_3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class AppStart {
    public static void main(String[] args) {
        try(ConfigurableApplicationContext context = SpringApplication.run(AppStart.class, args)){
            ProxyOrderProcessor orderProcessor = context.getBean(ProxyOrderProcessor.class);
            orderProcessor.process();
            orderProcessor.process();
            orderProcessor.process();
        }
    }
}
