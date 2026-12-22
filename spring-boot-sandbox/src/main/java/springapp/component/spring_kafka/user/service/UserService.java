package springapp.component.spring_kafka.user.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import springapp.component.spring_kafka.user.dto.CreateUserRequest;
import springapp.component.spring_kafka.user.dto.UserResponse;
import springapp.component.spring_kafka.user.entity.User;
import springapp.component.spring_kafka.user.kafka.UserCreatedEvent;
import springapp.component.spring_kafka.user.kafka.UserEventProducer;
import springapp.component.spring_kafka.user.repository.UserRepository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final ApplicationEventPublisher eventPublisher;

    @Autowired
    public UserService(UserRepository userRepository, ApplicationEventPublisher eventPublisher) {
        this.userRepository = userRepository;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public UserResponse create(CreateUserRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("User with email " + request.email() + " already exists");
        }

        User user = new User(request.name(), request.email());
        User saved = userRepository.save(user);
        ///////////////////////////////////////////////////////////////////////////////
        UserCreatedEvent event = new UserCreatedEvent(
                UUID.randomUUID(),
                saved.getId(),
                saved.getName(),
                saved.getEmail(),
                Instant.now()
        );
        eventPublisher.publishEvent(event);
        ///////////////////////////////////////////////////////////////////////////////
        return toResponse(saved);
    }

    private UserResponse toResponse(User user) {
        return new UserResponse(user.getId(), user.getName(), user.getEmail());
    }
}

