package be.howest.adria.infrastructure.webapi.presenters;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.dora.GetAllBountiesOutput;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;

public class GetAllBountiesPresenter implements OutputPort<GetAllBountiesOutput> {
    private final ResponseHandler<GetAllBountiesResponse> responseHandler;

    public GetAllBountiesPresenter(ResponseHandler<GetAllBountiesResponse> responseHandler) {
        this.responseHandler = responseHandler;
    }

    @Override
    public void present(GetAllBountiesOutput data) {
        GetAllBountiesResponse response = new GetAllBountiesResponse(data);
        responseHandler.handle(response);
    }
}
