package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.dora.GetItemByIdOutput;

public class MockGetItemByIdOutputPort implements OutputPort<GetItemByIdOutput> {
    private GetItemByIdOutput output;

    @Override
    public void present(GetItemByIdOutput data) {
        output = data;
    }

    public GetItemByIdOutput getOutput() {
        return output;
    }
}
