package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.dora.GetBountyByIdOutput;

public class MockGetBountyByIdOutputPort implements OutputPort<GetBountyByIdOutput> {
    private GetBountyByIdOutput output;
    @Override
    public void present(GetBountyByIdOutput data) {
        output = data;
    }

    public GetBountyByIdOutput getOutput () { return output; }
}
