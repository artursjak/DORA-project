package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.repositories.BountyRepo;
import be.howest.adria.domain.dora.Bounty;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class MockBountyRepo implements BountyRepo {
    private final List<Bounty> bounties;

    public MockBountyRepo() {
        this.bounties = new ArrayList<>();
    }

    @Override
    public void save(Bounty bounty) {
        bounties.add(bounty);
    }

    @Override
    public void remove(Bounty bounty) {
        bounties.remove(bounty);
    }

    @Override
    public Optional<Bounty> getBountyById(UUID id) {
        return bounties.stream().filter(bounty -> bounty.getId().equals(id)).findFirst();
    }


    public List<Bounty> getUserBounties(UUID userId) {
        return bounties.stream().filter(bounty -> bounty.getIssuer().id().equals(userId)).toList();
    }

    @Override
    public List<Bounty> getAllBounties() {
        return bounties;
    }

    @Override
    public void edit(Bounty bounty) {
        bounties.remove(bounty);
        bounties.add(bounty);
    }
}
