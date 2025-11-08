package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.repositories.FinancialRepo;
import be.howest.adria.application.dora.BuyItemInput;
import be.howest.adria.application.dora.SellItemInput;

import java.util.*;

public class MockFinancialRepoRepo implements FinancialRepo {
    private final List<BuyItemInput> purchaseList;
    private final List<SellItemInput> sellList;

    public MockFinancialRepoRepo() {
        this.purchaseList = new ArrayList<>();
        this.sellList = new ArrayList<>();
    }

    @Override
    public void buyItem(UUID itemId, UUID userId, int amount) {

        purchaseList.add(new BuyItemInput(itemId, userId, amount));
    }

    public void sellItem(UUID itemId, UUID userId, int amount) {
        sellList.add(new SellItemInput(itemId, userId, amount));
    }

    public List<BuyItemInput> getAllPurchases() {
        return purchaseList;
    }

    public List<SellItemInput> getAllSales() {
        return sellList;
    }
}
