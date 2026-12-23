package springapp.component.spring_kafka.user.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false, unique = true)
    private String email;

    protected User(){}

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public UUID getId() {
        return null;
    }

    public String getName() {
        return null;
    }

    public String getEmail() {
        return null;
    }
}
