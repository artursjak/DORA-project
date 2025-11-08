package be.howest.adria.application.dora;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.shared.MockItemRepo;
import be.howest.adria.application.shared.MockUserRepo;
import be.howest.adria.domain.dora.Item;
import be.howest.adria.domain.dora.User;
import be.howest.adria.domain.exceptions.ItemNotFoundException;
import be.howest.adria.domain.exceptions.NotAdminException;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DeleteItemTest {

    @Test
    void deleteItemTest () {
        MockItemRepo mockItemRepo = new MockItemRepo();
        MockUserRepo mockUserRepo = new MockUserRepo();
        UseCase<DeleteItemInput> deleteItemInputUseCase = new DeleteItem(mockItemRepo, mockUserRepo);
        Item item = new Item(UUID.randomUUID(), "coal", "fuel", 1.2, true);
        mockItemRepo.save(item);
        User admin = new User(UUID.randomUUID(), "thijs", true);
        mockUserRepo.save(admin);
        DeleteItemInput input = new DeleteItemInput(item.getId(), admin.id());


        deleteItemInputUseCase.execute(input);

        assertTrue(mockItemRepo.getAllItems().isEmpty());
    }

    @Test
    void deleteNonExistingItemTest () {

        MockItemRepo mockItemRepo = new MockItemRepo();
        MockUserRepo mockUserRepo = new MockUserRepo();
        UseCase<DeleteItemInput> deleteItemInputUseCase = new DeleteItem(mockItemRepo, mockUserRepo);
        Item item = new Item(UUID.randomUUID(), "coal", "fuel", 1.2, true);
        mockItemRepo.save(item);
        User admin = new User(UUID.randomUUID(), "thijs", true);
        mockUserRepo.save(admin);
        DeleteItemInput input = new DeleteItemInput(UUID.randomUUID(), admin.id());


        assertThrows(ItemNotFoundException.class, () -> deleteItemInputUseCase.execute(input));
    }

    @Test
    void notAdminTest () {

        MockItemRepo mockItemRepo = new MockItemRepo();
        MockUserRepo mockUserRepo = new MockUserRepo();
        UseCase<DeleteItemInput> deleteItemInputUseCase = new DeleteItem(mockItemRepo, mockUserRepo);
        Item item = new Item(UUID.randomUUID(), "coal", "fuel", 1.2, true);
        mockItemRepo.save(item);
        User admin = new User(UUID.randomUUID(), "thijs", false);
        mockUserRepo.save(admin);
        DeleteItemInput input = new DeleteItemInput(UUID.randomUUID(), admin.id());


        assertThrows(NotAdminException.class, () -> deleteItemInputUseCase.execute(input));
    }
}
