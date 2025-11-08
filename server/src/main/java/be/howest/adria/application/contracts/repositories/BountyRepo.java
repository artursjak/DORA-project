package be.howest.adria.application.contracts.repositories;

import be.howest.adria.domain.dora.Bounty;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BountyRepo {

    void save(Bounty bounty);
    void remove(Bounty bounty);
    Optional<Bounty> getBountyById(UUID id);
//    List<Bounty> getUserIssuedBounties(UUID userId); To be implemented
//    List<Bounty> getUserClaimedBounties(UUID userId); To be implemented
    List<Bounty> getAllBounties();

    void edit(Bounty bounty);


}
