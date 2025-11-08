package be.howest.adria.application.dora;

import be.howest.adria.application.contracts.repositories.ItemRepo;
import be.howest.adria.application.contracts.repositories.UserRepo;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.dora.Item;
import be.howest.adria.domain.exceptions.NotAdminException;

public class AddItemToShop implements UseCase<AddItemToShopInput> {
    private final ItemRepo itemRepo;
    private final UserRepo userRepo;
    private final OutputPort<AddItemToShopOutput> outputPort;

    public AddItemToShop(ItemRepo itemRepo, UserRepo userRepo, OutputPort<AddItemToShopOutput> outputPort) {
        this.itemRepo = itemRepo;
        this.userRepo = userRepo;
        this.outputPort = outputPort;
    }

    @Override
    public void execute(AddItemToShopInput input) {
            if (!userRepo.adminCheck(input.adminId)) throw new NotAdminException("user is not an admin");
            Item item = Item.create(input.name, input.description, input.price, input.isResource);
            itemRepo.save(item);
            outputPort.present(new AddItemToShopOutput(item.getId()));
    }
}
