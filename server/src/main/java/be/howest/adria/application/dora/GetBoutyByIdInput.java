package be.howest.adria.application.dora;

import java.util.UUID;

public class GetBoutyByIdInput {
    private final UUID id;
    public GetBoutyByIdInput(UUID id) {
        this.id = id;
    }

    public UUID getId() {
        return id;
    }
}
