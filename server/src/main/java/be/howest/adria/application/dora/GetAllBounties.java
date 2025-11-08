package be.howest.adria.application.dora;
import be.howest.adria.application.contracts.repositories.BountyRepo;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;

public class GetAllBounties implements UseCase<NoInput> {
    private final BountyRepo bountyRepo;
    private final OutputPort<GetAllBountiesOutput> outputPort;

    public GetAllBounties(BountyRepo bountyRepo, OutputPort<GetAllBountiesOutput> outputPort) {
        this.bountyRepo = bountyRepo;
        this.outputPort = outputPort;
    }

    @Override
    public void execute(NoInput noInput) {
        outputPort.present(new GetAllBountiesOutput(bountyRepo.getAllBounties()));
    }

}
