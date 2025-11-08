package be.howest.adria.application.dora;

import be.howest.adria.application.shared.MockBountyRepo;
import be.howest.adria.application.shared.MockGetAllBountiesOutputPort;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class GetAllBountiesTest {

    @Test
    void testGetAllBounties_giveAllBounties() {
        MockBountyRepo mockBountyRepo = new MockBountyRepo();
        MockGetAllBountiesOutputPort mockGetAllBountiesOutputPort = new MockGetAllBountiesOutputPort();
        GetAllBounties getAllBounties = new GetAllBounties(mockBountyRepo, mockGetAllBountiesOutputPort);

        getAllBounties.execute(null);
        assertNotNull(mockGetAllBountiesOutputPort.getOutput());
    }
}
