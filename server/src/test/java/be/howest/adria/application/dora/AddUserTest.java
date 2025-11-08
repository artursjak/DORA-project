package be.howest.adria.application.dora;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.shared.MockAddUserOutputPort;
import be.howest.adria.application.shared.MockUserRepo;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AddUserTest {
      @Test
      void testCreateUser() {
          MockUserRepo mockUserRepo = new MockUserRepo();
          AddUserInput addUserInput = new AddUserInput("test");
          MockAddUserOutputPort mockAddUserOutputPort = new MockAddUserOutputPort();
          UseCase<AddUserInput> addUser = new AddUser(mockUserRepo, mockAddUserOutputPort);

          addUser.execute(addUserInput);

          assertFalse(mockUserRepo.findAll().isEmpty());
      }
}
