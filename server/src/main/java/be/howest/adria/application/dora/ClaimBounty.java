package be.howest.adria.application.dora;

import be.howest.adria.application.contracts.repositories.BountyRepo;
import be.howest.adria.application.contracts.repositories.UserRepo;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.dora.Bounty;
import be.howest.adria.domain.dora.User;
import be.howest.adria.domain.exceptions.BountyNotFoundException;
import be.howest.adria.domain.exceptions.UserNotFoundException;

public class ClaimBounty implements UseCase<ClaimBountyInput> {
    private final UserRepo userRepo;
    private final BountyRepo bountyRepo;

    public ClaimBounty(UserRepo userRepo, BountyRepo bountyRepo) {
        this.userRepo = userRepo;
        this.bountyRepo = bountyRepo;
    }

    @Override
    public void execute(ClaimBountyInput input) {
        User claimer = userRepo.byId(input.claimer).orElseThrow(() -> new UserNotFoundException("User does not exist"));
        Bounty bounty = bountyRepo.getBountyById(input.bountyId).orElseThrow(() -> new BountyNotFoundException("Bounty does not exist"));
        bounty.claim(claimer);
    }
}
