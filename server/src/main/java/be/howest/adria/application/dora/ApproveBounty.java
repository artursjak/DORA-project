package be.howest.adria.application.dora;

import be.howest.adria.application.contracts.repositories.BountyRepo;
import be.howest.adria.application.contracts.repositories.UserRepo;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.dora.Bounty;
import be.howest.adria.domain.exceptions.NotAdminException;

import java.util.NoSuchElementException;

public class ApproveBounty implements UseCase<ApproveBountyInput> {
    private final UserRepo userRepo;
    private final BountyRepo bountyRepo;

    public ApproveBounty(UserRepo userRepo, BountyRepo bountyRepo) {
        this.userRepo = userRepo;
        this.bountyRepo = bountyRepo;
    }

    @Override
    public void execute(ApproveBountyInput input) {
        Bounty bounty = bountyRepo.getBountyById(input.bountyId).orElseThrow(() -> new NoSuchElementException("Bounty does not exist"));

        if (!userRepo.adminCheck(input.admin)) throw new NotAdminException("User is not admin");

        if (input.approval) {
            bounty.approveClaim();
            return;
        }

        bounty.deny();
    }
}
