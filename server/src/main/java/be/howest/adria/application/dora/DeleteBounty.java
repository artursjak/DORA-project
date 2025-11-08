package be.howest.adria.application.dora;

import be.howest.adria.application.contracts.repositories.BountyRepo;
import be.howest.adria.application.contracts.repositories.UserRepo;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.dora.Bounty;
import be.howest.adria.domain.exceptions.BountyNotFoundException;
import be.howest.adria.domain.exceptions.DoraException;

public class DeleteBounty implements UseCase<DeleteBountyInput> {
    private final BountyRepo bountyRepo;
    private final UserRepo userRepo;
    public DeleteBounty(BountyRepo bountyRepo, UserRepo userRepo) {
        this.bountyRepo = bountyRepo;
        this.userRepo = userRepo;
    }

    @Override
    public void execute(DeleteBountyInput input) {
        Bounty bounty = bountyRepo.getBountyById(input.id).orElseThrow(() -> new BountyNotFoundException("bounty not found"));
        if (bounty.getIssuer().id().equals(input.deleterId) || userRepo.adminCheck(input.deleterId)) {
            bountyRepo.remove(bounty);
        } else throw new DoraException("user is not issuer or admin");
    }
}
