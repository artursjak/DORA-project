package be.howest.adria.domain;

import be.howest.adria.domain.dora.Bounty;
import be.howest.adria.domain.dora.Deadline;
import be.howest.adria.domain.dora.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void userHasEmptyBountyListsWhenInitialized() {
        User user = User.create("testUser");

        assertTrue(user.getIssuedBounties().isEmpty());
        assertTrue(user.getClaimedBounties().isEmpty());
    }

    @Test
    void userIssuedBounty() {
        User user = User.create("testUser");
        Bounty bounty = Bounty.create("testBounty", 10.0, 1.0, user, Deadline.create("10-10-2024"));

        user.addIssuedBounty(bounty);

        assertFalse(user.getIssuedBounties().isEmpty());
    }

    @Test
    void userClaimedBounty() {
        User claimer = User.create("testClaimer");
        User issuer = User.create("testIssuer");
        Bounty bounty = Bounty.create("testBounty", 10.0, 1.0, issuer, Deadline.create("10-10-2024"));

        claimer.addClaimedBounty(bounty);

        assertNotEquals(claimer.name(), issuer.name());
        assertFalse(claimer.getClaimedBounties().isEmpty());
    }
}
