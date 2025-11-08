package be.howest.adria.application.dora;


import java.util.UUID;

public class EditBountyInput {

    public final UUID id;
    public final String name;
    public final UUID issuer;
    public final Double reward;
    public final Double amount;


    public EditBountyInput(UUID id, String name, Double reward, Double amount, UUID issuer) {
        this.id = id;
        this.name = name;
        this.issuer = issuer;
        this.reward = reward;
        this.amount = amount;

    }
}
