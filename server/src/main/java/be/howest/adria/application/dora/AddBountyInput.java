package be.howest.adria.application.dora;

import be.howest.adria.domain.dora.Deadline;
import be.howest.adria.domain.dora.User;

public class AddBountyInput {

    public final String name;
    public final double reward;
    public final double amount;
    public final User issuer;
    public final Deadline deadline;

    public AddBountyInput(String name, double reward, double amount, User issuer, Deadline deadline) {
        this.name = name;
        this.reward = reward;
        this.amount = amount;
        this.issuer = issuer;
        this.deadline = deadline;
    }

}
