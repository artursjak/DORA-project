package be.howest.adria.application.dora;

import java.util.UUID;

public class AddItemToShopOutput {
    public final UUID itemId;

    public AddItemToShopOutput(UUID itemId) {
        this.itemId = itemId;
    }
}
