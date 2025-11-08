package be.howest.adria.infrastructure.persistence.repositories.mappers;

import be.howest.adria.domain.dora.Bounty;
import be.howest.adria.domain.dora.Deadline;
import be.howest.adria.domain.dora.User;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class BountyMapper implements ResultSetMapper<Bounty> {
    public Bounty map(ResultSet resultSet) throws SQLException {
        UUID id = UUID.fromString(resultSet.getString("id"));
        String name = resultSet.getString("name");
        double reward = resultSet.getDouble("reward");
        double amount = resultSet.getDouble("amount");
        User issuer = new User(resultSet.getString("issuer_id"));
        Deadline deadline = Deadline.create(resultSet.getString("deadline_date"));

        Bounty bounty = new Bounty(id, name, reward, amount, issuer, deadline);
        if (resultSet.getString("claimer_id") != null) {
            User claimer = new User(resultSet.getString("claimer_id"));
            bounty.setClaimer(claimer);
        }
        return bounty;
    }
}
