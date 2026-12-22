package springapp.component.spring_mvc.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import springapp.component.spring_mvc.user.entity.User;

import java.util.List;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    List<User> findByName(String name);
    boolean existsByEmail(String email);
}
