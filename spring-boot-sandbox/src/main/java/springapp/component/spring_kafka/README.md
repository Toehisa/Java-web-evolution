# Spring Boot + Apache Kafka

База проекта — копия пакета `spring_mvc`, поверх которой подключена Apache Kafka.

## Базовая схема работы

- **Топик** — канал в Kafka (создаётся брокером при первом сообщении или явно через `@Bean NewTopic`).
- **`KafkaTemplate.send(topic, key, value)`** — отправка пары «ключ + значение» в топик.
- **`@KafkaListener(topics = ..., groupId = ...)`** — автоматическое чтение сообщений консьюмером из подписанного топика.
- **`groupId` (Consumer Group)** — идентификатор группы консьюмеров. Kafka хранит позицию чтения (`offset`) на группу, распределяет сообщения между копиями с одинаковым `groupId` и отдаёт все сообщения каждому сервису с разным `groupId`.

## Структура и роли файлов

| Файл | Назначение |
| --- | --- |
| `application.properties` | Адрес брокера (`localhost:9092`), сериализаторы/десериализаторы ключа и тела (`StringSerializer`/`JsonSerializer`, `StringDeserializer`/`JsonDeserializer`) и настройки консьюмера. |
| `KafkaTopicConfig.java` | Константа с именем топика (`user-service.user.created.v1`) и его создание при старте приложения. |
| `UserCreatedEvent.java` | `record` с данными события (`eventId`, `userId`, `name`, `email`, `occurredAt`). |
| `UserEventProducer.java` | Обёртка над `KafkaTemplate.send(...)`; ловит внутреннее событие Spring после коммита (`@TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)`) и отправляет его в Kafka. |
| `UserService.java` | Сохраняет пользователя в БД и публикует внутреннее событие через `eventPublisher.publishEvent(event)`. |
| `UserEventConsumer.java` | Класс с методом `@KafkaListener`, подписанным на топик с указанным `groupId`; принимает и обрабатывает сообщения из Kafka. |

## Зачем нужны надстройки

- **`ApplicationEventPublisher` + `@TransactionalEventListener(AFTER_COMMIT)`** — не дают отправить сообщение в Kafka при откате транзакции БД.
- **`JsonSerializer`, `UserEventProducer`, Outbox** — надстройки поверх базовой схемы для передачи объектов, чистоты кода и надёжной доставки.
