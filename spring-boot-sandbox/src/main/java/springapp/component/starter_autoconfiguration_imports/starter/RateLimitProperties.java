package springapp.component.starter_autoconfiguration_imports.starter;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.rate-limit")
public record RateLimitProperties(boolean enabled, int maxRequests){
    public RateLimitProperties() {
        this(true, 5);
    }
}
