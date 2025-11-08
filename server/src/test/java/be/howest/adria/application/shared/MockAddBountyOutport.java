package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.dora.AddBountyOutput;

public class MockAddBountyOutport implements OutputPort<AddBountyOutput> {
    private AddBountyOutput output;

    @Override
    public void present(AddBountyOutput data) {
        output = data;
    }

    public AddBountyOutput getOutput() {
        return output;
    }



}
