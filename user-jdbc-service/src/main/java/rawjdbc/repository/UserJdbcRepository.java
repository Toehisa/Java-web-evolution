package rawjdbc.repository;

import rawjdbc.infrastructure.DataAccessException;
import rawjdbc.persistence.User;

import java.sql.*;
import java.util.*;

public class UserJdbcRepository {
    private static final String INSERT_SQL = "INSERT INTO users (id, email, name) VALUES (?, ?, ?)";
    private static final String FIND_BY_ID_SQL = "SELECT id, email, name FROM users WHERE id = ?";
    private static final String FIND_ALL_SQL = "SELECT id, email, name FROM users";
    private static final String UPDATE_ONE_SQL = "UPDATE users SET email = ?, name = ? WHERE id = ?";
    private static final String DELETE_ONE_SQL = "DELETE FROM users where id = ?";

    private final String url;
    private final String login;
    private final String password;

    public UserJdbcRepository(String url, String login, String password) {
        this.url = Objects.requireNonNull(url);
        this.login = Objects.requireNonNull(login);
        this.password = Objects.requireNonNull(password);
    }

    public User save(User user) {
        Objects.requireNonNull(user, "User must not be null");

        try (Connection connection = DriverManager.getConnection(url, login, password);
             PreparedStatement ps = connection.prepareStatement(INSERT_SQL)
        ){
            UUID id = user.id() == null ? UUID.randomUUID() : user.id();
            ps.setObject(1, id);
            ps.setString(2, user.email());
            ps.setString(3, user.name());

            ps.executeUpdate();
            return new User(id, user.email(), user.name());
        } catch (SQLException e) {
            throw new DataAccessException("Failed to save user with email: " + user.email(), e);
        }
    }


    public Optional<User> findById(UUID id) {
        Objects.requireNonNull(id, "User id must not be null");

        try (Connection connection = DriverManager.getConnection(url, login, password);
             PreparedStatement ps = connection.prepareStatement(FIND_BY_ID_SQL)) {

            ps.setObject(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return Optional.empty();
                }

                return Optional.of(new User(
                        rs.getObject("id", UUID.class),
                        rs.getString("email"),
                        rs.getString("name")
                ));
            }
        } catch (SQLException e) {
            throw new DataAccessException("Failed to find user by id: " + id, e);
        }
    }

    public List<User> findAll() {
        try(Connection connection = DriverManager.getConnection(url, login, password);
            PreparedStatement preparedStatement = connection.prepareStatement(FIND_ALL_SQL)
        ) {
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                List<User> users = new ArrayList<>();
                while (resultSet.next()) {
                    users.addLast(new User(
                            resultSet.getObject("id", UUID.class),
                            resultSet.getString("email"),
                            resultSet.getString("name")
                    ));
                }
                return users;
            }
        } catch (SQLException e) {
            throw new DataAccessException("Failed to find all users ", e);
        }
    }

    public User update(User user) {
        Objects.requireNonNull(user);
        Objects.requireNonNull(user.id());

        try(Connection connection = DriverManager.getConnection(url, login, password);
            PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_ONE_SQL)
        ) {
            preparedStatement.setString(1, user.email());
            preparedStatement.setString(2, user.name());
            preparedStatement.setObject(3, user.id());

            int result = preparedStatement.executeUpdate();
            if (result == 0) throw new DataAccessException("User doesn't exist in table users" + user.id());
            return user;
        } catch (SQLException e) {
            throw new DataAccessException("Failed to update user: ", e);
        }
    }

    public boolean deleteById(UUID id) {
        Objects.requireNonNull(id, "User id must not be null");

        try (Connection connection = DriverManager.getConnection(url, login, password);
             PreparedStatement preparedStatement = connection.prepareStatement(DELETE_ONE_SQL)) {

            preparedStatement.setObject(1, id);

            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DataAccessException("Failed to delete user by id: " + id, e);
        }
    }
}

/**
 *     String url = "jdbc:postgresql://localhost:5432/postgres";
 *     String login = "postgree";
 *     String password = "postgree";
 * */