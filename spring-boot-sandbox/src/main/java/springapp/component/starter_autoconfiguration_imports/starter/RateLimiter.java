package springapp.component.starter_autoconfiguration_imports.starter;

/**
 * Контракт ограничителя запросов.
 * <p>
 * Используется приложением для проверки лимита по ключу клиента
 * (например, IP-адресу, userId или API-ключу).
 */
@FunctionalInterface
public interface RateLimiter {

    /**
     * Пытается занять один слот в лимите для указанного клиента.
     *
     * @param clientKey уникальный идентификатор клиента (IP, userId и т.д.)
     * @return {@code true}, если запрос разрешён; {@code false}, если лимит исчерпан
     */
    boolean tryAcquire(String clientKey);
}
