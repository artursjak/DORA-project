package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.dora.GetAllUserDataOutput;

public class MockGetAllUserDataOutputPort implements OutputPort<GetAllUserDataOutput> {
    private GetAllUserDataOutput output;

    @Override
    public void present(GetAllUserDataOutput data) {
        output = data;
    }


    public GetAllUserDataOutput getOutput() {
        return output;
    }
}
