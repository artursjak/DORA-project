package be.howest.adria.domain.dora;


import be.howest.adria.domain.exceptions.IssuerCannotClaimOwnBountyException;

import java.util.UUID;

public class Bounty {

    private final UUID id;
    private final User issuer;
    private String name;
    private double reward;
    private double amount;
    private BountyStatus status;
    private User claimer;
    private Deadline deadline;

    public Bounty(UUID id, String name, double reward, double amount, User issuer, Deadline deadline) {
        this.id = id;
        this.name = name;
        this.reward = reward;
        this.amount = amount;
        status = BountyStatus.OPEN;
        this.deadline = deadline;
        this.issuer = issuer;
        this.claimer = null;
    }

    public Bounty(UUID id, User issuer, String name, double reward, double amount) {
        this.id = id;
        this.issuer = issuer;
        this.name = name;
        this.reward = reward;
        this.amount = amount;
        status = BountyStatus.OPEN;
        this.claimer = null;
    }
    public static Bounty create(UUID id, String name, double reward , double amount, User issuer, Deadline deadline) {
        return new Bounty(id, name, reward, amount, issuer, deadline);
    }

    public static Bounty create(String name, double reward, double amount, User issuer, Deadline deadline) {
        return create(UUID.randomUUID(), name, reward, amount, issuer, deadline);
    }

    public void setClaimer(User claimer) {
        this.claimer = claimer;
    }



    public UUID getId() {
        return id;
    }

    public User getIssuer() {
        return issuer;
    }

    public String getName() {
        return name;
    }

    public double getReward() {
        return reward;
    }

    public double getAmount() {
        return amount;
    }

    public Deadline getDeadline() {
        return deadline;
    }

    public User getClaimer() {
        return claimer;
    }

    public Enum<BountyStatus> getStatus() {
        return status;
    }

    public void setReward(Double reward) {
        this.reward = reward;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void claim(User claimer) {
        if (claimer.id().equals(this.issuer.id())) throw new IssuerCannotClaimOwnBountyException("cannot claim own bounty");
        this.claimer = claimer;
        this.status = BountyStatus.PROCESSING;

    }

    public void approveClaim() {
        this.status = BountyStatus.CLAIMED;
        claimer.addClaimedBounty(this);
    }

    public void deny() {
        this.status = BountyStatus.OPEN;
        this.claimer = null;
    }

}
