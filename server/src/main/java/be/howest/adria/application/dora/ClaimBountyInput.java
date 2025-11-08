package be.howest.adria.application.dora;

import java.util.UUID;

public class ClaimBountyInput {
    public final UUID claimer;
    public final UUID bountyId;

    public ClaimBountyInput(UUID claimer, UUID bountyId) {
        this.claimer = claimer;
        this.bountyId = bountyId;
    }
}
