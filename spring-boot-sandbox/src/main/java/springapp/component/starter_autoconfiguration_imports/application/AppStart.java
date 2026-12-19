package springapp.component.starter_autoconfiguration_imports.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import springapp.component.starter_autoconfiguration_imports.starter.RateLimiter;

@SpringBootApplication
public class AppStart {
    public static void main(String[] args) {
        ConfigurableApplicationContext applicationContext = SpringApplication.run(AppStart.class);
        RateLimiter rateLimiter = applicationContext.getBean(RateLimiter.class);
        System.out.println(rateLimiter.getClass().getName());
    }
}
