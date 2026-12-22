package springapp.component.spring_mvc.user.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import springapp.component.spring_mvc.user.dto.CreateUserRequest;
import springapp.component.spring_mvc.user.dto.UserResponse;
import springapp.component.spring_mvc.user.entity.User;
import springapp.component.spring_mvc.user.repository.UserRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {

    private static final String ADMIN_TOKEN = "secret-admin-token";

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public UserResponse create(CreateUserRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("User with email " + request.email() + " already exists");
        }

        User user = new User(request.name(), request.email());
        User saved = userRepository.save(user);
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public Optional<UserResponse> getById(UUID id) {
        return userRepository.findById(id)
                .map(this::toResponse);
    }

    @Transactional(readOnly = true)
    public List<UserResponse> getAll(String name) {
        List<User> users = (name == null || name.isBlank())
                ? userRepository.findAll()
                : userRepository.findByName(name);

        return users.stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public boolean delete(UUID id, String token) {
        if (!ADMIN_TOKEN.equals(token)) {
            throw new SecurityException("Invalid admin token");
        }

        if (!userRepository.existsById(id)) {
            return false;
        }

        userRepository.deleteById(id);
        return true;
    }

    private UserResponse toResponse(User user) {
        return new UserResponse(user.getId(), user.getName(), user.getEmail());
    }
}
