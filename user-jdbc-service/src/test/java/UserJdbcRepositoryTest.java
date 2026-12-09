import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import rawjdbc.infrastructure.DataAccessException;
import rawjdbc.persistence.User;
import rawjdbc.repository.UserJdbcRepository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@Testcontainers
class UserJdbcRepositoryTest {

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine");

    private UserJdbcRepository repository;

    @BeforeEach
    void setUp() throws SQLException {
        repository = new UserJdbcRepository(
                postgres.getJdbcUrl(),
                postgres.getUsername(),
                postgres.getPassword()
        );

        try (Connection conn = DriverManager.getConnection(
                postgres.getJdbcUrl(),
                postgres.getUsername(),
                postgres.getPassword());
             Statement stmt = conn.createStatement()) {

            stmt.execute("""
                    CREATE TABLE IF NOT EXISTS users (
                        id UUID PRIMARY KEY,
                        email VARCHAR(255) NOT NULL,
                        name VARCHAR(255) NOT NULL
                    )
                    """);
            stmt.execute("TRUNCATE TABLE users");
        }
    }

    // --- save ---

    @Test
    void save_shouldPersistUserWithProvidedId() {
        UUID id = UUID.randomUUID();
        User user = new User(id, "alex@example.com", "Alex");

        User saved = repository.save(user);

        assertEquals(user, saved);
        Optional<User> fromDb = repository.findById(id);
        assertTrue(fromDb.isPresent());
        assertEquals(user, fromDb.get());
    }

    @Test
    void save_shouldGenerateIdWhenNull() {
        User userWithoutId = new User(null, "new@example.com", "Ivan");

        User saved = repository.save(userWithoutId);

        assertNotNull(saved.id());
        assertEquals("new@example.com", saved.email());
        assertEquals("Ivan", saved.name());
        assertTrue(repository.findById(saved.id()).isPresent());
    }

    @Test
    void save_shouldThrowDataAccessExceptionOnDuplicatePrimaryKey() {
        UUID id = UUID.randomUUID();
        repository.save(new User(id, "first@example.com", "First"));

        assertThrows(DataAccessException.class, () ->
                repository.save(new User(id, "second@example.com", "Second"))
        );
    }

    // --- findById ---

    @Test
    void findById_shouldReturnUserWhenExists() {
        UUID id = UUID.randomUUID();
        User expected = repository.save(new User(id, "find@example.com", "Maria"));

        Optional<User> actual = repository.findById(id);

        assertTrue(actual.isPresent());
        assertEquals(expected, actual.get());
    }

    @Test
    void findById_shouldReturnEmptyWhenNotFound() {
        Optional<User> actual = repository.findById(UUID.randomUUID());

        assertTrue(actual.isEmpty());
    }

    @Test
    void findById_shouldThrowOnNullId() {
        assertThrows(NullPointerException.class, () -> repository.findById(null));
    }

    // --- findAll ---

    @Test
    void findAll_shouldReturnAllSavedUsers() {
        User u1 = repository.save(new User(UUID.randomUUID(), "one@example.com", "One"));
        User u2 = repository.save(new User(UUID.randomUUID(), "two@example.com", "Two"));

        List<User> users = repository.findAll();

        assertEquals(2, users.size());
        assertTrue(users.containsAll(List.of(u1, u2)));
    }

    @Test
    void findAll_shouldReturnEmptyListWhenTableIsEmpty() {
        List<User> users = repository.findAll();

        assertTrue(users.isEmpty());
    }

    // --- update ---

    @Test
    void update_shouldModifyExistingUser() {
        UUID id = UUID.randomUUID();
        repository.save(new User(id, "old@example.com", "Old Name"));

        User updated = new User(id, "updated@example.com", "New Name");
        User result = repository.update(updated);

        assertEquals(updated, result);
        Optional<User> fromDb = repository.findById(id);
        assertTrue(fromDb.isPresent());
        assertEquals("updated@example.com", fromDb.get().email());
        assertEquals("New Name", fromDb.get().name());
    }

    @Test
    void update_shouldThrowWhenUserDoesNotExist() {
        User nonExistent = new User(UUID.randomUUID(), "ghost@example.com", "Ghost");

        assertThrows(DataAccessException.class, () -> repository.update(nonExistent));
    }

    @Test
    void update_shouldThrowOnNullId() {
        User withoutId = new User(null, "noid@example.com", "NoId");

        assertThrows(NullPointerException.class, () -> repository.update(withoutId));
    }

    // --- deleteById ---

    @Test
    void deleteById_shouldRemoveExistingUserAndReturnTrue() {
        UUID id = UUID.randomUUID();
        repository.save(new User(id, "del@example.com", "ToDelete"));

        boolean deleted = repository.deleteById(id);

        assertTrue(deleted);
        assertTrue(repository.findById(id).isEmpty());
    }

    @Test
    void deleteById_shouldReturnFalseWhenUserDoesNotExist() {
        boolean deleted = repository.deleteById(UUID.randomUUID());

        assertFalse(deleted);
    }
}