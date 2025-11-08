package be.howest.adria.application.dora;

import be.howest.adria.application.contracts.repositories.BountyRepo;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.dora.Bounty;
import be.howest.adria.domain.exceptions.BountyNotFoundException;

public class GetBountyById implements UseCase<GetBoutyByIdInput> {
    private final BountyRepo bountyRepository;
    private final OutputPort<GetBountyByIdOutput> outputPort;

    public GetBountyById(BountyRepo bountyRepository, OutputPort<GetBountyByIdOutput> outputPort) {
        this.bountyRepository = bountyRepository;
        this.outputPort = outputPort;
    }

    @Override
    public void execute(GetBoutyByIdInput input) {
        Bounty bounty = bountyRepository.getBountyById(input.getId())
                .orElseThrow(() -> new BountyNotFoundException("Bounty not found"));
        outputPort.present(new GetBountyByIdOutput(bounty));
    }
}
