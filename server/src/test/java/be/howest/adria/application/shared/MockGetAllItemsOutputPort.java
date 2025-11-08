package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.dora.GetAllItemsOutput;

public class MockGetAllItemsOutputPort implements OutputPort<GetAllItemsOutput> {
    private GetAllItemsOutput output;

    @Override
    public void present(GetAllItemsOutput data) {
        output = data;
    }

    public GetAllItemsOutput getOutput() {
        return output;
    }
}
