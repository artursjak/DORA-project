package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.dora.AddUserOutput;

public class MockAddUserOutputPort implements OutputPort<AddUserOutput> {
    private  AddUserOutput output;

    @Override
    public void present(AddUserOutput data) {
        output = data;
    }

    public AddUserOutput getOutput() {
        return output;
    }
}
