package be.howest.adria.infrastructure.webapi.presenters;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.dora.AddBountyOutput;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;

public class AddBountyPresenter implements OutputPort<AddBountyOutput> {
    private ResponseHandler<String> responseHandler;

    public AddBountyPresenter(ResponseHandler<String> responseHandler) {
        this.responseHandler = responseHandler;
    }

    @Override
    public void present(AddBountyOutput data) {
        responseHandler.handle(data.bountyId.toString());
    }
}
