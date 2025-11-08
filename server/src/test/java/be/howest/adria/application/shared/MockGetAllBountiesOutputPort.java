package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.dora.GetAllBountiesOutput;

public class MockGetAllBountiesOutputPort implements OutputPort<GetAllBountiesOutput> {
    private GetAllBountiesOutput output;

    @Override
    public void present(GetAllBountiesOutput data) {
        output = data;
    }

    public GetAllBountiesOutput getOutput() {
        return output;
    }
}
