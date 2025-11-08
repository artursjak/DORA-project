package be.howest.adria.infrastructure.persistence.repositories;

import be.howest.adria.application.contracts.repositories.FinancialRepo;
import be.howest.adria.infrastructure.persistence.shared.utils.JdbcConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.UUID;
import java.util.logging.Logger;

public class SqliteFinancialRepo implements FinancialRepo {

    private final JdbcConnection jdbcConnection;
    private static SqliteFinancialRepo instance;
    private static final Logger LOGGER = Logger.getLogger(SqliteFinancialRepo.class.getName());

    private static final String QRY_PURCHASE_ITEM = """
            INSERT INTO purchases (item_id, user_id, amount, purchase_date, price, id)
            VALUES (?, ?, ?, CURRENT_DATE, (SELECT price FROM items WHERE id = ?), ?);
            """;
    private static final String QRY_SELL_ITEM = """
            INSERT INTO sales (item_id, user_id, amount, purchase_date, price, id)
            VALUES (?, ?, ?, CURRENT_DATE, (SELECT price FROM items WHERE id = ?), ?);
            """;



    public SqliteFinancialRepo(JdbcConnection jdbcConnection) {
        this.jdbcConnection = jdbcConnection;
    }

    public static FinancialRepo initialize(JdbcConnection jdbcConnection) {
        if (instance != null)
            return instance;

        instance = new SqliteFinancialRepo(jdbcConnection);
        return instance();
    }

    public static FinancialRepo instance() {
        if (instance == null)
            throw new IllegalStateException("Repository is not initialized");
        return instance;
    }

    @Override
    public void buyItem(UUID itemId, UUID userId, int amount) {
        Connection connection = null;
        try {
            connection = jdbcConnection.getConnection();
            connection.setAutoCommit(false);

            prepareStatement(connection, QRY_PURCHASE_ITEM, itemId, userId, amount);
            connection.commit();
        } catch (SQLException e) {
            LOGGER.severe("Failed to purchase item" + itemId);
            if (connection != null) {
                try {
                    connection.rollback();
                } catch (SQLException rollbackEx) {
                    LOGGER.severe("Failed to rollback transaction: " + rollbackEx.getMessage());
                }
            }
        }
    }

    public void sellItem(UUID itemId, UUID userId, int amount) {
        Connection connection = null;
        try {
            connection = jdbcConnection.getConnection();
            connection.setAutoCommit(false);

            prepareStatement(connection, QRY_SELL_ITEM, itemId, userId, amount);
            connection.commit();
        } catch (SQLException e) {
            LOGGER.severe("Failed to sell item" + itemId);
            if (connection != null) {
                try {
                    connection.rollback();
                } catch (SQLException rollbackEx) {
                    LOGGER.severe("Failed to rollback transaction: " + rollbackEx.getMessage());
                }
            }
        }
    }

    private void prepareStatement(Connection connection, String query, UUID itemId, UUID userId, int amount) throws SQLException {

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, itemId.toString());
            statement.setString(2, userId.toString());
            statement.setInt(3, amount);
            statement.setString(4, itemId.toString());
            statement.setString(5, UUID.randomUUID().toString());
            statement.executeUpdate();
        }
    }
}
