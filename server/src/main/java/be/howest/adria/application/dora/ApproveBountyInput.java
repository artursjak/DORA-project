package be.howest.adria.application.dora;

import java.util.UUID;

public class ApproveBountyInput {
    public final UUID admin;
    public final UUID bountyId;
    public final boolean approval;

    public ApproveBountyInput(UUID admin, UUID bountyId, boolean approval) {
        this.admin = admin;
        this.bountyId = bountyId;
        this.approval = approval;
    }
}
