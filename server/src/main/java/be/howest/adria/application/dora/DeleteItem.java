package be.howest.adria.application.dora;

import be.howest.adria.application.contracts.repositories.ItemRepo;
import be.howest.adria.application.contracts.repositories.UserRepo;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.exceptions.ItemNotFoundException;
import be.howest.adria.domain.exceptions.NotAdminException;

public class DeleteItem implements UseCase<DeleteItemInput> {
    private final ItemRepo itemRepo;
    private final UserRepo userRepo;
    public DeleteItem(ItemRepo itemRepo, UserRepo userRepo) {
        this.itemRepo = itemRepo;
        this.userRepo = userRepo;
    }

    @Override
    public void execute(DeleteItemInput input) {
        if (!userRepo.adminCheck(input.adminId)) throw new NotAdminException("user is not an admin");
        itemRepo.remove(itemRepo.getItemById(input.id).orElseThrow(() -> new ItemNotFoundException("item not found")));
    }
}
