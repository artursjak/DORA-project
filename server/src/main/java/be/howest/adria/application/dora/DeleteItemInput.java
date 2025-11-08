package be.howest.adria.application.dora;

import java.util.UUID;

public class DeleteItemInput {
    public final UUID id;
    public final UUID adminId;
    public DeleteItemInput(UUID id, UUID adminId) {
        this.id = id;
        this.adminId = adminId;
    }

}
