package be.howest.adria.application.dora;

import java.util.UUID;

public class SellItemInput {
    public final UUID itemId;
    public final UUID userId;
    public final int amount;

    public SellItemInput(UUID itemId, UUID userId, int amount) {
        this.userId = userId;
        this.itemId = itemId;
        this.amount = amount;
    }

    // For testing purposes
    public Object getItemId() {
        return itemId;
    }
}
