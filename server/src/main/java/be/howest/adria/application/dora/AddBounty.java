package be.howest.adria.application.dora;

import be.howest.adria.application.contracts.repositories.BountyRepo;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.dora.Bounty;

public class AddBounty implements UseCase<AddBountyInput> {
    private final BountyRepo bountyRepo;
    private final OutputPort<AddBountyOutput> outputPort;

    public AddBounty(BountyRepo bountyRepo, OutputPort<AddBountyOutput> outputPort) {
        this.bountyRepo = bountyRepo;
        this.outputPort = outputPort;
    }


    @Override
    public void execute(AddBountyInput input) {
        Bounty bounty = Bounty.create(input.name, input.reward, input.amount, input.issuer, input.deadline);
        input.issuer.addIssuedBounty(bounty);
        bountyRepo.save(bounty);
        outputPort.present(new AddBountyOutput(bounty.getId()));
    }
}
