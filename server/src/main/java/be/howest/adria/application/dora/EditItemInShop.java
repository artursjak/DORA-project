package be.howest.adria.application.dora;

import be.howest.adria.application.contracts.repositories.ItemRepo;
import be.howest.adria.application.contracts.repositories.UserRepo;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.dora.Item;
import be.howest.adria.domain.exceptions.ItemNotFoundException;
import be.howest.adria.domain.exceptions.NotAdminException;

public class EditItemInShop implements UseCase<EditItemInShopInput> {
    private final ItemRepo itemRepo;
    private final UserRepo userRepo;
    public EditItemInShop(ItemRepo itemRepo, UserRepo userRepo) {
        this.itemRepo = itemRepo;
        this.userRepo = userRepo;
    }

    @Override
    public void execute(EditItemInShopInput input) {
        if (!userRepo.adminCheck(input.adminId)) throw new NotAdminException("user is not admin");
        Item item = itemRepo.getItemById(input.id).orElseThrow(() -> new ItemNotFoundException("Item not found!"));

        itemRepo.remove(item);

        item.setName(input.name);
        item.setDescription(input.description);
        item.setPrice(input.price);

        item.updateUpdateTime();

        itemRepo.save(item);
    }

}
