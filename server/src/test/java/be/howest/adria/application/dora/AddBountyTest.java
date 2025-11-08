package be.howest.adria.application.dora;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.shared.MockAddBountyOutport;
import be.howest.adria.application.shared.MockBountyRepo;
import be.howest.adria.domain.dora.Deadline;
import be.howest.adria.domain.dora.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AddBountyTest {
    @Test
    void testAddBounty() {
        MockBountyRepo mockBountyRepo = new MockBountyRepo();
        MockAddBountyOutport mockAddBountyOutputPort = new MockAddBountyOutport();
        User bram = User.create("Bram");
        Deadline deadline = Deadline.create("2021-12-31T23:59:59.999Z");
        UseCase<AddBountyInput> addBounty = new AddBounty(mockBountyRepo, mockAddBountyOutputPort);
        AddBountyInput input = new AddBountyInput("Test Bounty", 100.0, 10.0, bram, deadline);
        AddBountyOutput output = mockAddBountyOutputPort.getOutput();

        addBounty.execute(input);

        assertEquals(1, mockBountyRepo.getAllBounties().size());
        mockAddBountyOutputPort.present(output);
    }
}
