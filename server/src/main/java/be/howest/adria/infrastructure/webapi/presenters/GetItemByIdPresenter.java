package be.howest.adria.infrastructure.webapi.presenters;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.dora.GetItemByIdOutput;
import be.howest.adria.domain.dora.Item;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;

public class GetItemByIdPresenter implements OutputPort<GetItemByIdOutput> {
    private final ResponseHandler<Item> responseHandler;

    public GetItemByIdPresenter(ResponseHandler<Item> responseHandler) {
        this.responseHandler = responseHandler;
    }

    @Override
    public void present(GetItemByIdOutput data) {
        responseHandler.handle(
                data.item
        );
    }
}
