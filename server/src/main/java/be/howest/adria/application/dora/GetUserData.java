package be.howest.adria.application.dora;

import be.howest.adria.application.contracts.repositories.UserRepo;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.dora.User;
import be.howest.adria.domain.exceptions.UserNotFoundException;

public class GetUserData implements UseCase<GetUserDataInput> {
    private final UserRepo userRepository;
    private final OutputPort<GetUserDataOutput> outputPort;

    public GetUserData(UserRepo userRepository,
                   OutputPort<GetUserDataOutput> outputPort) {
        this.userRepository = userRepository;
        this.outputPort = outputPort;
    }

    @Override
    public void execute(GetUserDataInput input) {

        User user = userRepository.byId(input.id).orElseThrow(() -> new UserNotFoundException("User not found"));
        outputPort.present(new GetUserDataOutput(user));

    }


}
