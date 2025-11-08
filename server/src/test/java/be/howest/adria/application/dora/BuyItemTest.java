package be.howest.adria.application.dora;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.shared.MockPurchaseOutputPort;
import be.howest.adria.application.shared.MockFinancialRepoRepo;
import be.howest.adria.domain.dora.Item;
import be.howest.adria.domain.dora.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BuyItemTest {

    @Test
    void testBuyItem() {
        MockFinancialRepoRepo mockPurchaseRepo = new MockFinancialRepoRepo();
        MockPurchaseOutputPort mockPurchaseOutputPort = new MockPurchaseOutputPort();
        User bjorn = User.create("Bjorn");
        Item item = Item.create("Test Item", "This item is to test", 10, true);
        UseCase<BuyItemInput> buyItem = new PurchaseItem(mockPurchaseRepo, mockPurchaseOutputPort);

        BuyItemInput input = new BuyItemInput(item.getId(), bjorn.id(), 10);
        BuyItemOutput output = mockPurchaseOutputPort.getOutput();

        buyItem.execute(input);

        assertEquals(1, mockPurchaseRepo.getAllPurchases().size());
        assertTrue(mockPurchaseRepo.getAllPurchases().stream().anyMatch(p -> p.getItemId().equals(item.getId())));
        mockPurchaseOutputPort.present(output);
    }

    @Test
    void testBuyItemWithInvalidItemId() {
        MockFinancialRepoRepo mockPurchaseRepo = new MockFinancialRepoRepo();
        MockPurchaseOutputPort mockPurchaseOutputPort = new MockPurchaseOutputPort();
        User bjorn = User.create("Bjorn");
        UseCase<BuyItemInput> buyItem = new PurchaseItem(mockPurchaseRepo, mockPurchaseOutputPort);

        BuyItemInput input = new BuyItemInput(null, bjorn.id(), 10);

        assertThrows(IllegalArgumentException.class, () -> buyItem.execute(input));
    }

    @Test
    void testBuyItemWithInvalidUserId() {
        MockFinancialRepoRepo mockPurchaseRepo = new MockFinancialRepoRepo();
        MockPurchaseOutputPort mockPurchaseOutputPort = new MockPurchaseOutputPort();
        Item bram = Item.create("test", "test", 1.20, true);
        UseCase<BuyItemInput> buyItem = new PurchaseItem(mockPurchaseRepo, mockPurchaseOutputPort);

        BuyItemInput input = new BuyItemInput(bram.getId(), null, 10);

        assertThrows(IllegalArgumentException.class, () -> buyItem.execute(input));
    }

    @Test
    void testBuyItemWithInvalidAmount() {
        MockFinancialRepoRepo mockPurchaseRepo = new MockFinancialRepoRepo();
        MockPurchaseOutputPort mockPurchaseOutputPort = new MockPurchaseOutputPort();
        Item bram = Item.create("test", "test", 1.20, true);
        User bjorn = User.create("Bjorn");
        UseCase<BuyItemInput> buyItem = new PurchaseItem(mockPurchaseRepo, mockPurchaseOutputPort);

        BuyItemInput input = new BuyItemInput(bram.getId(), bjorn.id(), -5);

        assertThrows(IllegalArgumentException.class, () -> buyItem.execute(input));
    }
}
