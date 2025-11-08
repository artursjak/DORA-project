package be.howest.adria.infrastructure.persistence.repositories;

import be.howest.adria.application.contracts.repositories.ItemRepo;
import be.howest.adria.domain.dora.Item;
import be.howest.adria.infrastructure.persistence.shared.utils.JdbcConnection;

import java.sql.*;
import java.util.HashSet;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SqliteItemRepo implements ItemRepo {

    private static final Logger LOGGER = Logger.getLogger(SqliteItemRepo.class.getName());
    private static final String QRY_DELETE_ITEM_BY_ID = """
            DELETE FROM items WHERE id = ?;
            """;
    private static final String QRY_INSERT_ITEM = """
            INSERT INTO items (id, name, description, price, is_resource, created_at, updated_at)
            VALUES (?, ?, ?, ?, ?, ?, ?);
            """;
    private static final String QRY_GET_ITEMS = """
            SELECT id, name, description, price, is_resource, created_at, updated_at
            FROM items;
            """;
    private static final String QRY_BY_ID = """
            SELECT id, name, description, price, is_Resource
            FROM items
            WHERE id = ?;
            """;


    private static ItemRepo instance;
    private final JdbcConnection jdbcConnection;

    public static ItemRepo initialize(JdbcConnection jdbcConnection) {
        if (instance != null)
            return instance;

        instance = new SqliteItemRepo(jdbcConnection);
        return instance();
    }

    public static ItemRepo instance() {
        if (instance == null)
            throw new IllegalStateException("Repository is not initialized");

        return instance;
    }
    public SqliteItemRepo(JdbcConnection jdbcConnection) {
        this.jdbcConnection = jdbcConnection;
    }

    @Override
    public Set<Item> getAllItems() {
        Connection connection = null;
        Set<Item> items = new HashSet<>();
        try {
            connection =jdbcConnection.getConnection();

            try (PreparedStatement statement = connection.prepareStatement(QRY_GET_ITEMS)) {
                ResultSet resultSet = statement.executeQuery();

                while (resultSet.next()) {
                    Item item = getItemFromResultSet(resultSet);
                    items.add(item);
                }
            }
        } catch (SQLException e) {
            LOGGER.severe("Failed to get items");
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException closeEx) {
                    LOGGER.severe("Failed to close connection" + closeEx.getMessage());
                }
            }
        }
        return items;
    }

    private Item getItemFromResultSet(ResultSet resultSet) throws SQLException {
        return new Item(UUID.fromString(resultSet.getString("id")),
                resultSet.getString("name"),
                resultSet.getString("description"),
                Double.parseDouble(resultSet.getString("price")),
                resultSet.getBoolean("is_resource"),
                resultSet.getTimestamp("created_at").toLocalDateTime(),
                resultSet.getTimestamp("updated_at").toLocalDateTime());
    }

    @Override
    public Optional<Item> getItemById(UUID id) {
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_BY_ID)) {
            statement.setString(1, id.toString());

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next())
                    return Optional.of(createItemForItemById(resultSet));
            }

            return Optional.empty();
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Failed to retrieve item by id", e);
            throw new IllegalStateException("Failed to retrieve item by id", e);
        }
    }

    private Item createItemForItemById(ResultSet resultSet) throws SQLException {
        return Item.create(
                UUID.fromString(resultSet.getString(1)),
                resultSet.getString(2),
                resultSet.getString(3),
                resultSet.getDouble(4),
                resultSet.getBoolean(5)
        );
    }

    @Override
    public void save(Item item) {
        Connection connection = null;
        try {
            connection =jdbcConnection.getConnection();

            connection.setAutoCommit(false);
            removeItem(connection, item);

            saveItemWithStatement(connection, item);

            connection.commit();
        } catch (SQLException e) {
            //JUST DON'T
            LOGGER.severe("Failed to save item" + item);
            if (connection != null) {
                try{
                    connection.rollback();
                } catch (SQLException rollbackEx) {
                    LOGGER.severe("Failed to rollback transaction: " + rollbackEx.getMessage());
                }
            }
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException closeEx) {
                    LOGGER.severe("Failed to close connection" + closeEx.getMessage());
                }
            }
        }
    }

    private void saveItemWithStatement(Connection connection, Item item) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(QRY_INSERT_ITEM)) {
            statement.setString(1, item.getId().toString());
            statement.setString(2, item.getName());
            statement.setString(3, item.getDescription());
            statement.setDouble(4,item.getPrice());
            statement.setBoolean(5, item.isResource());
            statement.setTimestamp(6, Timestamp.valueOf(item.getCreatedAt()));
            statement.setTimestamp(7, Timestamp.valueOf(item.getLastUpdatedAt()));
            statement.executeUpdate();
        }
    }

    @Override
    public void remove(Item item) {
        try (Connection connection = jdbcConnection.getConnection()) {
            connection.setAutoCommit(false);

            removeItem(connection, item);

            connection.commit();
        } catch (SQLException e) {
            LOGGER.severe("Failed to remove item" + item);
            throw new IllegalStateException("Failed to remove item", e);
        }
    }

    private void removeItem(Connection connection, Item item) throws SQLException{
        try (PreparedStatement statement = connection.prepareStatement(QRY_DELETE_ITEM_BY_ID)) {
            statement.setString(1, item.getId().toString());
            statement.executeUpdate();
        }
    }
}
