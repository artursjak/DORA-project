package be.howest.adria.application.dora;

import be.howest.adria.application.contracts.repositories.ItemRepo;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;

public class GetAllItems implements UseCase<NoInput> {
    private final ItemRepo itemRepo;
    private final OutputPort<GetAllItemsOutput> outputPort;

    public GetAllItems(ItemRepo itemRepo, OutputPort<GetAllItemsOutput> outputPort) {
        this.itemRepo = itemRepo;
        this.outputPort = outputPort;
    }

    @Override
    public void execute(NoInput noInput) {
        outputPort.present(new GetAllItemsOutput(itemRepo.getAllItems()));
    }
}
