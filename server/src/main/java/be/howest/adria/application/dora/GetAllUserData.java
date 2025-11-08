package be.howest.adria.application.dora;

import be.howest.adria.application.contracts.repositories.UserRepo;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.dora.User;

import java.util.List;

public class GetAllUserData implements UseCase<NoInput> {

    private final UserRepo userRepository;
    private final OutputPort<GetAllUserDataOutput> outputPort;

    public GetAllUserData(UserRepo userRepository,
                       OutputPort<GetAllUserDataOutput> outputPort) {
        this.userRepository = userRepository;
        this.outputPort = outputPort;
    }

    @Override
    public void execute(NoInput noInput) {
        List<User> users = userRepository.findAll();
        GetAllUserDataOutput output = new GetAllUserDataOutput(users);

        outputPort.present(output);



    }
}
