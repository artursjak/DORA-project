package be.howest.adria.infrastructure.webapi.presenters;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.dora.GetAllItemsOutput;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;

public class GetAllItemsPresenter implements OutputPort<GetAllItemsOutput> {
    private final ResponseHandler<GetAllItemsResponse> responseHandler;

    public GetAllItemsPresenter(ResponseHandler<GetAllItemsResponse> responseHandler) {
        this.responseHandler = responseHandler;
    }


    @Override
    public void present(GetAllItemsOutput data) {
        GetAllItemsResponse response = new GetAllItemsResponse(data);
        responseHandler.handle(response);
    }
}
