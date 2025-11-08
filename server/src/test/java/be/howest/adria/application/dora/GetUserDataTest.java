package be.howest.adria.application.dora;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.shared.MockGetUserDataOutputPort;
import be.howest.adria.application.shared.MockUserRepo;
import be.howest.adria.domain.dora.User;
import be.howest.adria.domain.exceptions.UserNotFoundException;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GetUserDataTest {

    @Test
    void getItemByIDTest() {
        // Arrange
        MockUserRepo mockUserRepo = new MockUserRepo();
        MockGetUserDataOutputPort mockGetUserDataOutputPort = new MockGetUserDataOutputPort();
        UseCase<GetUserDataInput> getUserDataInputUseCase = new GetUserData(mockUserRepo, mockGetUserDataOutputPort);
        User user = new User("Aaron");
        mockUserRepo.save(user);
        GetUserDataInput input = new GetUserDataInput(user.id());
        //Act
        getUserDataInputUseCase.execute(input);

        // Assert
        assertEquals(user, mockGetUserDataOutputPort.getOutput().user);
    }
    @Test
    void getItemByIDTestItemNotFound() {
        // Arrange
        MockUserRepo mockUserRepo = new MockUserRepo();
        MockGetUserDataOutputPort mockGetUserDataOutputPort = new MockGetUserDataOutputPort();
        UseCase<GetUserDataInput> getUserDataInputUseCase = new GetUserData(mockUserRepo, mockGetUserDataOutputPort);
        User user = new User("Aaron");
        mockUserRepo.save(user);
        GetUserDataInput input = new GetUserDataInput(UUID.randomUUID());
        // Assert
        assertThrows(UserNotFoundException.class, () -> getUserDataInputUseCase.execute(input));
    }
}
