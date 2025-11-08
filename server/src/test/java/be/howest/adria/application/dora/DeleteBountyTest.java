package be.howest.adria.application.dora;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.shared.MockBountyRepo;
import be.howest.adria.application.shared.MockUserRepo;
import be.howest.adria.domain.dora.Bounty;
import be.howest.adria.domain.dora.Deadline;
import be.howest.adria.domain.dora.User;
import be.howest.adria.domain.exceptions.BountyNotFoundException;
import be.howest.adria.domain.exceptions.DoraException;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DeleteBountyTest {

    @Test
    void deleteBountyTest () {
        MockBountyRepo mockBountyRepo = new MockBountyRepo();
        MockUserRepo mockUserRepo = new MockUserRepo();
        UseCase<DeleteBountyInput> deleteBountyInputUseCase = new DeleteBounty(mockBountyRepo, mockUserRepo);
        User user = User.create("Pommelien");
        Bounty bounty = new Bounty(UUID.randomUUID(), "test", 12.4, 2.4, user, Deadline.create(12, 4, 2025));
        mockBountyRepo.save(bounty);
        mockUserRepo.save(user);
        DeleteBountyInput input = new DeleteBountyInput(bounty.getId(), user.id());

        deleteBountyInputUseCase.execute(input);

        assertTrue(mockBountyRepo.getAllBounties().isEmpty());
    }

    @Test
    void deleteNonExistingBountyTest () {
        MockBountyRepo mockBountyRepo = new MockBountyRepo();
        MockUserRepo mockUserRepo = new MockUserRepo();
        UseCase<DeleteBountyInput> deleteBountyInputUseCase = new DeleteBounty(mockBountyRepo, mockUserRepo);
        User user = User.create("Pommelien");
        mockUserRepo.save(user);
        DeleteBountyInput input = new DeleteBountyInput(UUID.randomUUID(), user.id());

        assertThrows(BountyNotFoundException.class, () -> deleteBountyInputUseCase.execute(input));
    }

    @Test
    void notUserDoesntExistTest () {
        MockBountyRepo mockBountyRepo = new MockBountyRepo();
        MockUserRepo mockUserRepo = new MockUserRepo();
        UseCase<DeleteBountyInput> deleteBountyInputUseCase = new DeleteBounty(mockBountyRepo, mockUserRepo);
        User user = User.create("Pommelien");
        Bounty bounty = new Bounty(UUID.randomUUID(), "test", 12.4, 2.4, user, Deadline.create(12, 4, 2025));
        mockBountyRepo.save(bounty);
        mockUserRepo.save(user);
        DeleteBountyInput input = new DeleteBountyInput(bounty.getId(), UUID.randomUUID());

        assertThrows(DoraException.class, () -> deleteBountyInputUseCase.execute(input));
    }

    @Test
    void notIssuerOrAdminTest () {
        MockBountyRepo mockBountyRepo = new MockBountyRepo();
        MockUserRepo mockUserRepo = new MockUserRepo();
        UseCase<DeleteBountyInput> deleteBountyInputUseCase = new DeleteBounty(mockBountyRepo, mockUserRepo);
        User user = User.create("Pommelien");
        User tester = User.create("deleter");
        Bounty bounty = new Bounty(UUID.randomUUID(), "test", 12.4, 2.4, user, Deadline.create(12, 4, 2025));
        mockBountyRepo.save(bounty);
        mockUserRepo.save(user);
        DeleteBountyInput input = new DeleteBountyInput(bounty.getId(), tester.id());

        assertThrows(DoraException.class, () -> deleteBountyInputUseCase.execute(input));
    }
}
