package be.howest.adria.application.dora;

import be.howest.adria.application.shared.MockGetAllUserDataOutputPort;
import be.howest.adria.application.shared.MockUserRepo;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class GetAllUserDataTest {

    @Test
    void getAllUserDataTest () {
        MockUserRepo mockUserRepo = new MockUserRepo();
        MockGetAllUserDataOutputPort mockGetAllUserDataOutputPort = new MockGetAllUserDataOutputPort();
        GetAllUserData getAllUserData = new GetAllUserData(mockUserRepo, mockGetAllUserDataOutputPort);

        getAllUserData.execute(null);
        assertNotNull(mockGetAllUserDataOutputPort.getOutput().users());

    }
}
