package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.dora.GetUserDataOutput;

public class MockGetUserDataOutputPort implements OutputPort<GetUserDataOutput> {
    private GetUserDataOutput output;

    @Override
    public void present(GetUserDataOutput data) {
        output = data;
    }

    public GetUserDataOutput getOutput() {
        return output;
    }
}
