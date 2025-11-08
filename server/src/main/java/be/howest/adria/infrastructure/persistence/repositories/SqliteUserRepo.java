package be.howest.adria.infrastructure.persistence.repositories;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.Optional;
import be.howest.adria.application.contracts.repositories.UserRepo;
import be.howest.adria.domain.dora.User;
import be.howest.adria.domain.exceptions.DoraException;
import be.howest.adria.infrastructure.persistence.shared.utils.JdbcConnection;

public class SqliteUserRepo implements UserRepo {
    private static final Logger LOGGER = Logger.getLogger(SqliteUserRepo.class.getName());
    private static SqliteUserRepo instance;
    private static final String QRY_BY_ID = """
            SELECT id, username, isAdmin
            FROM users
            WHERE id = ?;
            """;

    private static final String QRY_DELETE_BY_ID = """
            DELETE FROM users WHERE id = ?;
            """;

    private static final String QRY_INSERT_USER = """
            INSERT INTO users (id, username, isAdmin)
            VALUES (?, ?, ?);
            """;
    private static final String QRY_FIND_ALL = """
            SELECT id, username, isAdmin
            FROM users;
            """;

    private final JdbcConnection jdbcConnection;

    public static SqliteUserRepo initialize(JdbcConnection jdbcConnection) {
        if (instance != null)
            return instance;

        instance = new SqliteUserRepo(jdbcConnection);
        return instance();
    }

    public static SqliteUserRepo instance() {
        if (instance == null)
            throw new IllegalStateException("SqliteUserRepository has not been initialized");

        return instance;
    }

    private SqliteUserRepo(JdbcConnection jdbcConnection) {
        this.jdbcConnection = jdbcConnection;
    }

    @Override
    public Optional<User> byId(UUID userId) {
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_BY_ID)) {
            statement.setString(1, userId.toString());

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next())
                    return Optional.of(
                            User.create(UUID.fromString(resultSet.getString(1)), resultSet.getString(2), resultSet.getBoolean(3)));
            }

            return Optional.empty();
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Failed to retrieve user by id", e);
            throw new IllegalStateException("Failed to retrieve user by id", e);
        }
    }

    @Override
    public void remove(User user) {
        try (Connection connection = jdbcConnection.getConnection()) {
            connection.setAutoCommit(false);

            removeUser(connection, user);

            connection.commit();
        } catch (SQLException e) {
            LOGGER.severe("Failed to remove item" + user);
            throw new IllegalStateException("Failed to remove item", e);
        }
    }

    private void removeUser(Connection connection, User user) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(QRY_DELETE_BY_ID)) {
            statement.setString(1, user.id().toString());
            statement.executeUpdate();
        }
    }

    @Override
    public void save(User user) {
        try (Connection connection = jdbcConnection.getConnection()) {
            // Begin transaction
            connection.setAutoCommit(false);

            remove(user);

            // Then insert the user
            saveUser(connection, user);

            // Commit transaction
            connection.commit();
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Failed to save user", e);
            throw new IllegalStateException("Failed to save user", e);
        }
    }

    private void saveUser(Connection connection, User user) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(QRY_INSERT_USER)) {
            statement.setString(1, user.id().toString());
            statement.setString(2, user.name());
            statement.setBoolean(3, user.isAdmin());
            statement.executeUpdate();
        }
    }


    @Override
    public List<User> findAll() {
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_FIND_ALL)) {

            try (ResultSet resultSet = statement.executeQuery()) {
                List<User> users = new ArrayList<>();
                while (resultSet.next()) {
                    users.add(createUser(resultSet));
                }
                return users;
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Failed to retrieve users", e);
            throw new IllegalStateException("Failed to retrieve users", e);
        }
    }

    @Override
    public boolean adminCheck(UUID adminId) {
        User user = byId(adminId).orElseThrow(() -> new DoraException("user not found"));
        return user.isAdmin();
    }

    private User createUser(ResultSet resultSet) throws SQLException {
        return User.create(
                UUID.fromString(resultSet.getString(1)),
                resultSet.getString(2),
                resultSet.getBoolean(3));
    }

}

