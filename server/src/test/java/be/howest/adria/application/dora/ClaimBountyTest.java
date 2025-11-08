package be.howest.adria.application.dora;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.shared.MockBountyRepo;
import be.howest.adria.application.shared.MockUserRepo;
import be.howest.adria.domain.dora.Bounty;
import be.howest.adria.domain.dora.Deadline;
import be.howest.adria.domain.dora.User;
import be.howest.adria.domain.exceptions.IssuerCannotClaimOwnBountyException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ClaimBountyTest {

    @Test
    void claimBountyTest () {
        MockUserRepo mockUserRepo = new MockUserRepo();
        MockBountyRepo mockBountyRepo = new MockBountyRepo();
        UseCase<ClaimBountyInput> claimBountyInputUseCase = new ClaimBounty(mockUserRepo, mockBountyRepo);
        User issuer = new User("Roel");
        User claimer = new User("Glenn");
        Bounty bounty = Bounty.create("I need wood", 100, 30, issuer, Deadline.create(28, 11, 2024));
        ClaimBountyInput input = new ClaimBountyInput(claimer.id(), bounty.getId());
        mockUserRepo.save(issuer);
        mockUserRepo.save(claimer);
        mockBountyRepo.save(bounty);

        claimBountyInputUseCase.execute(input);

        assertEquals(claimer, bounty.getClaimer());
    }

    @Test
    void claimerIsSameUserAsIssuer() {
        MockUserRepo mockUserRepo = new MockUserRepo();
        MockBountyRepo mockBountyRepo = new MockBountyRepo();
        UseCase<ClaimBountyInput> claimBountyInputUseCase = new ClaimBounty(mockUserRepo, mockBountyRepo);
        User issuer = new User("Roel");
        Bounty bounty = Bounty.create("I need wood", 100, 30, issuer, Deadline.create(28, 11, 2024));
        ClaimBountyInput input = new ClaimBountyInput(issuer.id(), bounty.getId());
        mockUserRepo.save(issuer);
        mockBountyRepo.save(bounty);

        assertThrows(IssuerCannotClaimOwnBountyException.class, () -> claimBountyInputUseCase.execute(input));
    }
}
