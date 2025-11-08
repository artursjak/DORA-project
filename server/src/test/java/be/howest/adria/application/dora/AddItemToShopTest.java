package be.howest.adria.application.dora;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.shared.MockAddItemToShopOutputPort;
import be.howest.adria.application.shared.MockItemRepo;
import be.howest.adria.application.shared.MockUserRepo;
import be.howest.adria.domain.dora.Item;
import be.howest.adria.domain.dora.User;
import be.howest.adria.domain.exceptions.NotAdminException;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AddItemToShopTest {
    @Test
    void addShopItem_withValidInput_addsShopItem() {
        //Arrange
        MockItemRepo mockItemRepo = new MockItemRepo();
        MockUserRepo mockUserRepo = new MockUserRepo();
        MockAddItemToShopOutputPort mockAddItemToShopOutputPort = new MockAddItemToShopOutputPort();
        UseCase<AddItemToShopInput> addItemToShopInputUseCase = new AddItemToShop(mockItemRepo, mockUserRepo,mockAddItemToShopOutputPort);
        User admin = User.create(UUID.randomUUID(), "admin", true);
        mockUserRepo.save(admin);
        AddItemToShopInput input = new AddItemToShopInput("Coal", "very good fuel", 12, true, admin.id());

        //Act
        addItemToShopInputUseCase.execute(input);

        //Assert
        assertTrue(mockItemRepo.getAllItems().contains(Item.create("Coal", "very good fuel", 12, true)));
    }

    @Test
    void addShopItem_withSameItem_addsShopItem() {
        //Arrange
        MockItemRepo mockItemRepo = new MockItemRepo();
        MockUserRepo mockUserRepo = new MockUserRepo();
        MockAddItemToShopOutputPort mockAddItemToShopOutputPort = new MockAddItemToShopOutputPort();
        UseCase<AddItemToShopInput> addItemToShopInputUseCase = new AddItemToShop(mockItemRepo, mockUserRepo, mockAddItemToShopOutputPort);
        User admin = User.create(UUID.randomUUID(), "admin", true);
        mockUserRepo.save(admin);
        AddItemToShopInput input = new AddItemToShopInput("Coal", "very good fuel", 12, true, admin.id());

        //Act
        addItemToShopInputUseCase.execute(input);

        //Assert
        assertThrows(IllegalStateException.class, () -> addItemToShopInputUseCase.execute(input));
    }

    @Test
    void userIsNotAdmin() {
        //Arrange
        MockItemRepo mockItemRepo = new MockItemRepo();
        MockUserRepo mockUserRepo = new MockUserRepo();
        MockAddItemToShopOutputPort mockAddItemToShopOutputPort = new MockAddItemToShopOutputPort();
        UseCase<AddItemToShopInput> addItemToShopInputUseCase = new AddItemToShop(mockItemRepo, mockUserRepo, mockAddItemToShopOutputPort);
        User notAdmin = User.create(UUID.randomUUID(), "notAdmin", false);
        mockUserRepo.save(notAdmin);
        AddItemToShopInput input = new AddItemToShopInput("Coal", "very good fuel", 12, true, notAdmin.id());

        //Assert
        assertThrows(NotAdminException.class, () -> addItemToShopInputUseCase.execute(input));
    }
}