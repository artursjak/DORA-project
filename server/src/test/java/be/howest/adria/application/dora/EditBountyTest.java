package be.howest.adria.application.dora;

import be.howest.adria.application.shared.MockBountyRepo;
import be.howest.adria.application.shared.MockUserRepo;
import be.howest.adria.domain.dora.Bounty;
import be.howest.adria.domain.dora.Deadline;
import be.howest.adria.domain.dora.User;
import be.howest.adria.domain.exceptions.BountyNotFoundException;
import be.howest.adria.domain.exceptions.NotAdminException;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EditBountyTest {

    @Test
    void testEditBounty() {
        MockUserRepo mockUserRepo = new MockUserRepo();
        MockBountyRepo mockBountyRepo = new MockBountyRepo();
        EditBounty editBounty = new EditBounty(mockBountyRepo, mockUserRepo);
        User user = User.create("Bjorn");
        User user2 = User.create("Raoel");
        mockUserRepo.save(user);
        mockUserRepo.save(user2);
        Bounty bounty = Bounty.create("testBounty", 10.0, 1.0, user, Deadline.create("10-10-2024"));
        Bounty bounty2 = Bounty.create("testBounty2", 10.0, 1.0, user2, Deadline.create("10-10-2024"));
        mockBountyRepo.save(bounty);
        mockBountyRepo.save(bounty2);
        EditBountyInput input = new EditBountyInput(bounty.getId(), "testBounty", 100.0, 1.0, user.id());
        EditBountyInput input2 = new EditBountyInput(bounty2.getId(), "testBounty2", 100.0, 1.0, user.id());
        EditBountyInput input3 = new EditBountyInput(UUID.randomUUID(), "testBounty2", 10.0, 1.0, user2.id());
        editBounty.execute(input);
        assertThrows(NotAdminException.class, () -> editBounty.execute(input2));
        assertThrows(BountyNotFoundException.class, () -> editBounty.execute(input3));

        assertEquals(100.0, bounty.getReward());
        assertEquals(10.0, bounty2.getReward());
    }
}
