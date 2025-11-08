package be.howest.adria.infrastructure.persistence.repositories;

import be.howest.adria.application.contracts.repositories.BountyRepo;
import be.howest.adria.domain.dora.Bounty;
import be.howest.adria.infrastructure.persistence.repositories.mappers.ResultSetMapper;
import be.howest.adria.infrastructure.persistence.shared.utils.JdbcConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SqliteBountyRepo implements BountyRepo {
    private static final Logger LOGGER = Logger.getLogger(SqliteBountyRepo.class.getName());
    private static final String FAILED_TO_REMOVE_BOUNTY = "Failed to remove bounty";
    private static BountyRepo instance;
    private final JdbcConnection jdbcConnection;
    private final ResultSetMapper<Bounty> bountyMapper;

    private static final String QRY_DELETE_BOUNTY_BY_ID = """
            DELETE FROM bounties WHERE id = ?;
            """;
    private static final String QRY_INSERT_BOUNTY = """
            INSERT INTO bounties (id, name, reward, amount, issuer_id, claimer_id, deadline_date, status)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?);
            """;
    private static final String QRY_SELECT_BOUNTY_BY_ID = """
            SELECT id, issuer_id, claimer_id, name, reward, amount, status, deadline_date, created_at, updated_at FROM bounties WHERE id = ?;
            """;

    private static final String QRY_SELECT_ALL_BOUNTIES = """
            SELECT id, issuer_id, claimer_id, name, reward, amount, status, deadline_date, created_at, updated_at FROM bounties;
            """;

    private SqliteBountyRepo(JdbcConnection jdbcConnection, ResultSetMapper<Bounty> bountyByIdMapper) {
        this.jdbcConnection = jdbcConnection;
        this.bountyMapper = bountyByIdMapper;
    }

    public static BountyRepo instance() {
        if (instance == null) {
            throw new IllegalStateException("BountyRepo not initialized");
        }
        return instance;
    }

    public static BountyRepo initialize(JdbcConnection jdbcConnection, ResultSetMapper<Bounty> bountyByIdMapper) {
        if (instance != null) return instance;
        instance = new SqliteBountyRepo(jdbcConnection, bountyByIdMapper);
        return instance();
    }

    @Override
    public void save(Bounty bounty) {

        try(Connection connection = jdbcConnection.getConnection()) {

            connection.setAutoCommit(false);

            try (PreparedStatement insertBountyStatement = connection.prepareStatement(QRY_INSERT_BOUNTY)) {
                insertBountyStatement.setString(1, bounty.getId().toString());
                insertBountyStatement.setString(2, bounty.getName());
                insertBountyStatement.setDouble(3, bounty.getReward());
                insertBountyStatement.setDouble(4, bounty.getAmount());
                insertBountyStatement.setString(5, bounty.getIssuer().id().toString());
                if (bounty.getClaimer() != null) {
                    insertBountyStatement.setString(6, bounty.getClaimer().id().toString());
                } else {
                    insertBountyStatement.setNull(6, java.sql.Types.VARCHAR);
                }
                insertBountyStatement.setDate(7, java.sql.Date.valueOf(bounty.getDeadline().date()));
                insertBountyStatement.setString(8, bounty.getStatus().toString());
                insertBountyStatement.executeUpdate();
            }

            connection.commit();
        } catch (SQLException e) {
                LOGGER.log(Level.SEVERE, "Failed to save bounty", e);
                throw new IllegalStateException("Failed to save bounty", e);
        }
    }

    @Override
    public void remove(Bounty bounty) {
        try {
            Connection connection = jdbcConnection.getConnection();
            if(connection == null)
                throw new IllegalStateException(FAILED_TO_REMOVE_BOUNTY);
             connection.setAutoCommit(false);

             try (PreparedStatement deleteBountyStatement = connection.prepareStatement(QRY_DELETE_BOUNTY_BY_ID)) {
                 deleteBountyStatement.setString(1, bounty.getId().toString());
                 deleteBountyStatement.executeUpdate();
             }

            connection.commit();
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, FAILED_TO_REMOVE_BOUNTY, e);
            throw new IllegalStateException(FAILED_TO_REMOVE_BOUNTY, e);
        }
    }

    @Override
    public Optional<Bounty> getBountyById(UUID id) {
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement bountyStatement = connection.prepareStatement(QRY_SELECT_BOUNTY_BY_ID)) {

            bountyStatement.setString(1, id.toString());

            try (ResultSet resultSet = bountyStatement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.ofNullable(bountyMapper.map(resultSet));
                }
            }

        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Failed to retrieve bounty by id", e);
            throw new IllegalStateException("Failed to retrieve bounty by id", e);
        }

        return Optional.empty();
    }



    @Override
    public List<Bounty> getAllBounties() {
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_SELECT_ALL_BOUNTIES);
             ResultSet resultSet = statement.executeQuery()) {
            List<Bounty> bounties = new ArrayList<>();
            while (resultSet.next()) {
                bounties.add(bountyMapper.map(resultSet));
            }
            return bounties;
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to retrieve all bounties", e);
        }
    }

    @Override
    public void edit(Bounty bounty) {
        remove(bounty);
        save(bounty);
    }
}
