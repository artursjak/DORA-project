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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EditItemInShopTest {

    @Test
    void editItemToShopTest () {
        MockItemRepo mockItemRepo = new MockItemRepo();
        MockUserRepo mockUserRepo = new MockUserRepo();
        UseCase<EditItemInShopInput> editItemInShopUseCase = new EditItemInShop(mockItemRepo, mockUserRepo);
        Item item = new Item(UUID.randomUUID(), "coal", "fuel", 1.2F, true);
        User user = new User(UUID.randomUUID(), "Baba", true);
        EditItemInShopInput input = new EditItemInShopInput(item.getId(), "coal", "fuel", 1.5F, user.id());
        mockItemRepo.save(item);
        mockUserRepo.save(user);
        editItemInShopUseCase.execute(input);

        assertEquals(1.5F, mockItemRepo.getItemById(item.getId()).get().getPrice());
    }

    @Test
    void ItemDoesntExistTest () {
        MockItemRepo mockItemRepo = new MockItemRepo();
        MockUserRepo mockUserRepo = new MockUserRepo();
        UseCase<EditItemInShopInput> editItemInShopUseCase = new EditItemInShop(mockItemRepo, mockUserRepo);
        User user = new User(UUID.randomUUID(), "Baba", true);
        EditItemInShopInput input = new EditItemInShopInput(UUID.randomUUID(), "coal", "fuel", 1.5F, user.id());
        mockUserRepo.save(user);

        assertThrows(ItemNotFoundException.class, () -> editItemInShopUseCase.execute(input));

    }

    @Test
    void notAdminTest () {
        MockItemRepo mockItemRepo = new MockItemRepo();
        MockUserRepo mockUserRepo = new MockUserRepo();
        UseCase<EditItemInShopInput> editItemInShopUseCase = new EditItemInShop(mockItemRepo, mockUserRepo);
        Item item = new Item(UUID.randomUUID(), "coal", "fuel", 1.2F, true);
        User user = new User(UUID.randomUUID(), "Baba", false);
        EditItemInShopInput input = new EditItemInShopInput(item.getId(), "coal", "fuel", 1.5F, user.id());
        mockItemRepo.save(item);
        mockUserRepo.save(user);

        assertThrows(NotAdminException.class, () -> editItemInShopUseCase.execute(input));
    }
}
