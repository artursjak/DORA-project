package be.howest.adria.application.dora;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.shared.MockBountyRepo;
import be.howest.adria.application.shared.MockUserRepo;
import be.howest.adria.domain.dora.Bounty;
import be.howest.adria.domain.dora.BountyStatus;
import be.howest.adria.domain.dora.Deadline;
import be.howest.adria.domain.dora.User;
import be.howest.adria.domain.exceptions.NotAdminException;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ApproveBountyTest {

    @Test
    void approveBountyTest() {
        MockUserRepo mockUserRepo = new MockUserRepo();
        MockBountyRepo mockBountyRepo = new MockBountyRepo();
        UseCase<ApproveBountyInput> approveBountyInputUseCase = new ApproveBounty(mockUserRepo, mockBountyRepo);
        User admin = new User(UUID.randomUUID(), "Bjorn", true);
        User issuer = new User("Glennderman");
        User claimer = new User("RoeliePoelie");
        Bounty bounty = Bounty.create("I need wood", 100, 30, issuer, Deadline.create(28, 11, 2024));
        ApproveBountyInput input = new ApproveBountyInput(admin.id(), bounty.getId(), true);
        mockBountyRepo.save(bounty);
        mockUserRepo.save(issuer);
        mockUserRepo.save(claimer);
        mockUserRepo.save(admin);

        bounty.claim(claimer);

        approveBountyInputUseCase.execute(input);

        assertEquals(BountyStatus.CLAIMED, bounty.getStatus());
        assertFalse(claimer.getClaimedBounties().isEmpty());
    }

    @Test
    void denyBountyTest() {
        MockUserRepo mockUserRepo = new MockUserRepo();
        MockBountyRepo mockBountyRepo = new MockBountyRepo();
        UseCase<ApproveBountyInput> approveBountyInputUseCase = new ApproveBounty(mockUserRepo, mockBountyRepo);
        User admin = new User(UUID.randomUUID(), "Bjorn", true);
        User issuer = new User("Glennderman");
        User claimer = new User("RoeliePoelie");
        Bounty bounty = Bounty.create("I need wood", 100, 30, issuer, Deadline.create(28, 11, 2024));
        ApproveBountyInput input = new ApproveBountyInput(admin.id(), bounty.getId(), false);
        mockBountyRepo.save(bounty);
        mockUserRepo.save(issuer);
        mockUserRepo.save(claimer);
        mockUserRepo.save(admin);

        bounty.claim(claimer);

        approveBountyInputUseCase.execute(input);

        assertEquals(BountyStatus.OPEN, bounty.getStatus());
        assertTrue(claimer.getClaimedBounties().isEmpty());
    }

    @Test
    void approvalIsNotFromAdminTest() {
        MockUserRepo mockUserRepo = new MockUserRepo();
        MockBountyRepo mockBountyRepo = new MockBountyRepo();
        UseCase<ApproveBountyInput> approveBountyInputUseCase = new ApproveBounty(mockUserRepo, mockBountyRepo);
        User issuer = new User("Glennderman");
        User claimer = new User("RoeliePoelie");
        Bounty bounty = Bounty.create("I need wood", 100, 30, issuer, Deadline.create(28, 11, 2024));
        ApproveBountyInput input = new ApproveBountyInput(claimer.id(), bounty.getId(), false);
        mockBountyRepo.save(bounty);
        mockUserRepo.save(issuer);
        mockUserRepo.save(claimer);

        bounty.claim(claimer);

        assertThrows(NotAdminException.class, () -> approveBountyInputUseCase.execute(input));
    }
}
