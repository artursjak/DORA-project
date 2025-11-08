package be.howest.adria.application.dora;

import be.howest.adria.application.contracts.repositories.BountyRepo;
import be.howest.adria.application.contracts.repositories.UserRepo;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.dora.Bounty;
import be.howest.adria.domain.exceptions.BountyNotFoundException;
import be.howest.adria.domain.exceptions.NotAdminException;

public class EditBounty implements UseCase<EditBountyInput> {
    private final BountyRepo bountyRepo;
    private final UserRepo userRepo;

    public EditBounty(BountyRepo bountyRepo, UserRepo userRepo) {
        this.bountyRepo = bountyRepo;
        this.userRepo = userRepo;
    }

    @Override
    public void execute(EditBountyInput input) {
        Bounty bounty = bountyRepo.getBountyById(input.id).orElseThrow(() -> new BountyNotFoundException("Bounty not found!"));

        if (bounty.getIssuer().id().equals(input.issuer) || userRepo.adminCheck(input.issuer)) {
            bountyRepo.remove(bounty);
        } else throw new NotAdminException("user is not issuer or admin");
        bounty.setAmount(input.amount);
        bounty.setName(input.name);
        bounty.setReward(input.reward);

        bountyRepo.edit(bounty);
    }
}
