package be.howest.adria.application.dora;

import java.util.UUID;

public class DeleteBountyInput {
    public final UUID id;
    public final UUID deleterId;
    public DeleteBountyInput(UUID id, UUID deleterId) {
        this.id = id;
        this.deleterId = deleterId;
    }
}
