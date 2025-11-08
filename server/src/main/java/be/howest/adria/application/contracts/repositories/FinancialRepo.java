package be.howest.adria.application.contracts.repositories;

import java.util.UUID;

public interface FinancialRepo {
    void buyItem(UUID itemId, UUID userId, int amount);

    void sellItem(UUID itemId, UUID userId, int amount);

}
