package be.howest.adria.domain.dora;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class User {
    private final UUID id;
    private final String username;
    private final Boolean isAdmin;
    private final List<Bounty> claimedBounties;
    private final List<Bounty> issuedBounties;

    public User(String username) {
        this(UUID.randomUUID(), username, false);
    }
    public User(UUID id, String username, Boolean isAdmin) {
        this.id = id;
        this.username = username;
        this.isAdmin = isAdmin;
        claimedBounties = new ArrayList<>();
        issuedBounties = new ArrayList<>();
    }

    public static User create(String userName) {
        return new User(userName);
    }

    public static User create(UUID id, String userName, Boolean isAdmin) {
        return new User(id, userName, isAdmin);
    }

    public UUID id() {
        return id;
    }

    public String name() {
        return username;
    }

    public boolean isAdmin() {
        return isAdmin;
    }

    public List<Bounty> getClaimedBounties() {
        return claimedBounties;
    }

    public List<Bounty> getIssuedBounties() {
        return issuedBounties;
    }


    public void addIssuedBounty(Bounty bounty) {
        issuedBounties.add(bounty);
    }

    public void addClaimedBounty(Bounty bounty) {
        claimedBounties.add(bounty);
    }
}
