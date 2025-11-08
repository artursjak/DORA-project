package be.howest.adria.application.dora;

import java.util.UUID;

public class GetItemByIdInput {
    public final UUID itemId;

    public GetItemByIdInput(UUID itemId) {
        this.itemId = itemId;
    }
}
