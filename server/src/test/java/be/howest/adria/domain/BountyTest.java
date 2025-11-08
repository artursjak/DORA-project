package be.howest.adria.domain;

import be.howest.adria.domain.dora.Bounty;
import be.howest.adria.domain.dora.User;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class BountyTest {

    @Test
    void getterTets() {
        User user = User.create("test");
        Bounty bounty = new Bounty(UUID.randomUUID(), user, "test", 1.25, 13);

        assertEquals("test", bounty.getName());
        assertEquals(13, bounty.getAmount());
        assertNull(bounty.getDeadline());
    }
}
