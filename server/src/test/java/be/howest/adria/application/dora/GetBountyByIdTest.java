package be.howest.adria.application.dora;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.shared.MockBountyRepo;
import be.howest.adria.application.shared.MockGetBountyByIdOutputPort;
import be.howest.adria.domain.dora.Bounty;
import be.howest.adria.domain.dora.Deadline;
import be.howest.adria.domain.dora.User;
import be.howest.adria.domain.exceptions.BountyNotFoundException;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GetBountyByIdTest {

    @Test
    void getBountyByIdTest () {
        MockBountyRepo mockBountyRepo = new MockBountyRepo();
        MockGetBountyByIdOutputPort outputPort = new MockGetBountyByIdOutputPort();
        UseCase<GetBoutyByIdInput> useCase = new GetBountyById(mockBountyRepo, outputPort);
        User user = User.create("test");
        Bounty bounty = Bounty.create("test", 12.35, 25, user, Deadline.create(12, 2, 2024));
        mockBountyRepo.save(bounty);
        GetBoutyByIdInput input = new GetBoutyByIdInput(bounty.getId());

        useCase.execute(input);

        assertEquals(bounty, outputPort.getOutput().bounty);
    }

    @Test
    void getBountyByIdTestBountyNotFound () {
        MockBountyRepo mockBountyRepo = new MockBountyRepo();
        MockGetBountyByIdOutputPort outputPort = new MockGetBountyByIdOutputPort();
        UseCase<GetBoutyByIdInput> useCase = new GetBountyById(mockBountyRepo, outputPort);
        User user = User.create("test");
        Bounty bounty = Bounty.create("test", 12.35, 25, user, Deadline.create(12, 2, 2024));
        mockBountyRepo.save(bounty);
        GetBoutyByIdInput input = new GetBoutyByIdInput(UUID.randomUUID());

        assertThrows(BountyNotFoundException.class, () -> useCase.execute(input));
    }
}
