package be.howest.adria.application.dora;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.shared.MockGetItemByIdOutputPort;
import be.howest.adria.application.shared.MockItemRepo;
import be.howest.adria.domain.dora.Item;
import be.howest.adria.domain.exceptions.ItemNotFoundException;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GetItemByIDTest {

    @Test
    void getItemByIDTest() {
        // Arrange
        MockItemRepo mockItemRepo = new MockItemRepo();
        MockGetItemByIdOutputPort mockGetItemByIdOutputPort = new MockGetItemByIdOutputPort();
        UseCase<GetItemByIdInput> getItemByIdInputUseCase = new GetItemById(mockGetItemByIdOutputPort, mockItemRepo);
        Item item = Item.create("Coal", "very good fuel", 12, true);
        mockItemRepo.save(item);
        GetItemByIdInput input = new GetItemByIdInput(item.getId());

        //Act
        getItemByIdInputUseCase.execute(input);

        // Assert
        assertEquals(item, mockGetItemByIdOutputPort.getOutput().item);
    }
    @Test
    void getItemByIDTestItemNotFound() {
        // Arrange
        MockItemRepo mockItemRepo = new MockItemRepo();
        MockGetItemByIdOutputPort mockGetItemByIdOutputPort = new MockGetItemByIdOutputPort();
        UseCase<GetItemByIdInput> getItemByIdInputUseCase = new GetItemById(mockGetItemByIdOutputPort, mockItemRepo);
        Item item = Item.create("Coal", "very good fuel", 12, true);
        mockItemRepo.save(item);
        UUID id = UUID.randomUUID();
        GetItemByIdInput input = new GetItemByIdInput(id);
        // Assert
        assertThrows(ItemNotFoundException.class, () -> getItemByIdInputUseCase.execute(input));
    }
}
