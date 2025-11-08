package be.howest.adria.application.dora;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.shared.MockFinancialRepoRepo;
import be.howest.adria.application.shared.MockSellOutputPort;
import be.howest.adria.domain.dora.Item;
import be.howest.adria.domain.dora.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SellItemTest {
    @Test
    void testSellItem() {
        MockFinancialRepoRepo mockSellRepo = new MockFinancialRepoRepo();
        MockSellOutputPort mockSellOutputPort = new MockSellOutputPort();
        User bjorn = User.create("Bjorn");
        Item item = Item.create("Test item", "This item is to test", 10, true);
        UseCase<SellItemInput> sellItem = new SellItem(mockSellRepo, mockSellOutputPort);

        SellItemInput input = new SellItemInput(item.getId(), bjorn.id(), 10);
        SellItemOutput output = mockSellOutputPort.getOutput();

        sellItem.execute(input);

        assertEquals(1, mockSellRepo.getAllSales().size());
        assertTrue(mockSellRepo.getAllSales().stream().anyMatch(p -> p.getItemId().equals(item.getId())));
        mockSellOutputPort.present(output);
    }

    @Test
    void testSellItemWithInvalidItemId() {
        MockFinancialRepoRepo mockSellRepo = new MockFinancialRepoRepo();
        MockSellOutputPort mockSellOutputPort = new MockSellOutputPort();
        User bjorn = User.create("Bjorn");
        UseCase<SellItemInput> sellItem = new SellItem(mockSellRepo, mockSellOutputPort);

        SellItemInput input = new SellItemInput(null, bjorn.id(), 10);

        assertThrows(IllegalArgumentException.class, () -> sellItem.execute(input));
    }

    @Test
    void testSellItemWithInvalidUserId() {
        MockFinancialRepoRepo mockSellRepo = new MockFinancialRepoRepo();
        MockSellOutputPort mockSellOutputPort = new MockSellOutputPort();
        Item bram = Item.create("test", "test", 1.20, true);
        UseCase<SellItemInput> sellItem = new SellItem(mockSellRepo, mockSellOutputPort);

        SellItemInput input = new SellItemInput(bram.getId(), null, 10);

        assertThrows(IllegalArgumentException.class, () -> sellItem.execute(input));
    }

    @Test
    void testSellItemWithInvalidAmount() {
        MockFinancialRepoRepo mockSellRepo = new MockFinancialRepoRepo();
        MockSellOutputPort mockSellOutputPort = new MockSellOutputPort();
        Item bram = Item.create("test", "test", 1.20, true);
        User bjorn = User.create("Bjorn");
        UseCase<SellItemInput> sellItem = new SellItem(mockSellRepo, mockSellOutputPort);

        SellItemInput input = new SellItemInput(bram.getId(), bjorn.id(), -5);

        assertThrows(IllegalArgumentException.class, () -> sellItem.execute(input));
    }
}
