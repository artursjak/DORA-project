package be.howest.adria.application.dora;

import be.howest.adria.application.contracts.repositories.UserRepo;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.dora.User;

public class AddUser implements UseCase<AddUserInput> {
    private final UserRepo userRepository;
    private final OutputPort<AddUserOutput> outputPort;

    public AddUser(UserRepo userRepository,
                   OutputPort<AddUserOutput> outputPort) {
        this.userRepository = userRepository;
        this.outputPort = outputPort;
    }

    @Override
    public void execute(AddUserInput input) {
        User user = User.create(input.userName);
        userRepository.save(user);
        outputPort.present(new AddUserOutput(user.id()));
    }
}