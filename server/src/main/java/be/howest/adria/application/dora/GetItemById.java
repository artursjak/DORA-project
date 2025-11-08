package be.howest.adria.application.dora;

import be.howest.adria.application.contracts.repositories.ItemRepo;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.dora.Item;
import be.howest.adria.domain.exceptions.ItemNotFoundException;

public class GetItemById implements UseCase<GetItemByIdInput> {
private final OutputPort<GetItemByIdOutput> outputPort;
private final ItemRepo itemRepository;

    public GetItemById(OutputPort<GetItemByIdOutput> outputPort, ItemRepo itemRepository) {
        this.outputPort = outputPort;
        this.itemRepository = itemRepository;
    }

    @Override
    public void execute(GetItemByIdInput input) {
        Item item = itemRepository.getItemById(input.itemId)
                .orElseThrow(() -> new ItemNotFoundException("item not found"));
        outputPort.present(new GetItemByIdOutput(item));
    }
}
