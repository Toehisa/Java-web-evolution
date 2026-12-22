package springapp.component.spring_kafka.user.dto;

public record CreateUserRequest(
        String name,
        String email
) {}
