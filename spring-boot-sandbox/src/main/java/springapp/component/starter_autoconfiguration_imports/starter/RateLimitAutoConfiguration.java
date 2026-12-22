package springapp.component.starter_autoconfiguration_imports.starter;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;


@AutoConfiguration
@EnableConfigurationProperties(RateLimitProperties.class)
@ConditionalOnProperty(
        prefix = "app.rate-limit",
        name = "enabled",
        havingValue = "true",
        matchIfMissing = true
)
public class RateLimitAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean(RateLimiter.class)
    public RateLimiter rateLimiter(RateLimitProperties properties) {
        System.out.println("Работает дефолтный RateLimiter!");
        System.out.println("properties.enabled: " + properties.enabled());
        return key -> true;
    }
}


// =========================================================================
// 1. НАЛИЧИЕ / ОТСУТСТВИЕ БИБЛИОТЕК В CLASSPATH (проверка до загрузки класса)
// =========================================================================

// Проверяет, есть ли указанный класс в проекте (например, подключена ли либа Redis/Web).
// Используется для опциональных зависимостей: если либы нет — конфиг тихо пропускается без ClassNotFoundException.
// @ConditionalOnClass(name = "org.springframework.data.redis.core.StringRedisTemplate")
// @ConditionalOnClass(RateLimiter.class)

// Обратное условие: сработает, ТОЛЬКО если указанного класса НЕТ в classpath.
// Обычно нужно для fallback-реализации (например, In-Memory, если Redis не подключили).
// @ConditionalOnMissingClass("org.springframework.data.redis.core.StringRedisTemplate")


// =========================================================================
// 2. ТИП ПРИЛОЖЕНИЯ (веб или не веб)
// =========================================================================

// Сработает, только если это веб-приложение.
// Type.SERVLET (Spring MVC / Tomcat) | Type.REACTIVE (WebFlux) | Type.ANY
// Нужно для фильтров, контроллеров и интерцепторов, чтобы не ломать обычные консольные/фоновые сервисы.
// @ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)

// Обратное условие: сработает только в НЕ-веб приложении (CLI, батч-воркер и т.п.).
// @ConditionalOnNotWebApplication


// =========================================================================
// 3. НАСТРОЙКИ В application.yml / application.properties
// =========================================================================

// Проверяет значение свойства.
// matchIfMissing = true -> если строки вообще нет в конфиге, условие всё равно TRUE (работает "из коробки").
// @ConditionalOnProperty(prefix = "app.rate-limit", name = "enabled", havingValue = "true", matchIfMissing = true)

// Пример переключения режима (например, включить эту конфигурацию только при mode=redis):
// @ConditionalOnProperty(prefix = "app.rate-limit", name = "mode", havingValue = "redis")


// =========================================================================
// 4. НАЛИЧИЕ ФАЙЛА / РЕСУРСА
// =========================================================================

// Проверяет, существует ли указанный файл/ресурс (например, в resources/).
// @ConditionalOnResource(resources = "classpath:rate-limit.json")


// =========================================================================
// 5. ПРОИЗВОЛЬНОЕ УСЛОВИЕ (SpEL)
// =========================================================================

// Позволяет написать сложное выражение, если стандартных аннотаций не хватает.
// @ConditionalOnExpression("${app.rate-limit.enabled:true} and ${app.rate-limit.max-requests:5} > 0")


// =========================================================================
// 6. ВЕРСИЯ JAVA
// =========================================================================

// Сработает только на указанной версии Java или выше.
// @ConditionalOnJava(range = ConditionalOnJava.Range.EQUAL_OR_NEWER, value = JavaVersion.TWENTY_ONE)