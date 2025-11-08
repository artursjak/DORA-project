package be.howest.adria.infrastructure.webapi.presenters;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.dora.GetBountyByIdOutput;
import be.howest.adria.domain.dora.Bounty;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;

public class GetBountyByIdPresenter implements OutputPort<GetBountyByIdOutput> {
    private final ResponseHandler<Bounty> responseHandler;

    public GetBountyByIdPresenter(ResponseHandler<Bounty> responseHandler) {
        this.responseHandler = responseHandler;
    }

    @Override
    public void present(GetBountyByIdOutput data) {
        responseHandler.handle(data.bounty);
    }
}
