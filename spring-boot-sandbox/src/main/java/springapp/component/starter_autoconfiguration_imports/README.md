RateLimiter:
как пример библиотеки которую мы упаковываем в стартер

RateLimiterAutoconfiguration:
файл автоконфигурации с методом создания бина RateLimiter

src/main/resources/META-INF/spring/
org.springframework.boot.autoconfigure.AutoConfiguration.imports:
Стандартный путь для импортируемых автоконфигураций

в org.springframework.boot.autoconfigure.AutoConfiguration.imports прописываем файл автоконфигурации:
springapp.component.starter_autoconfiguration_imports.starter.RateLimitAutoConfiguration