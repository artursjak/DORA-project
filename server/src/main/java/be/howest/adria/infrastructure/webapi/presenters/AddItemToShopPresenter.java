package be.howest.adria.infrastructure.webapi.presenters;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.dora.AddItemToShopOutput;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;

public class AddItemToShopPresenter implements OutputPort<AddItemToShopOutput> {
    private final ResponseHandler<String> responseHandler;

    public AddItemToShopPresenter(ResponseHandler<String> responseHandler) {
        this.responseHandler = responseHandler;
    }


    @Override
    public void present(AddItemToShopOutput data) {
        responseHandler.handle(data.itemId.toString());
    }
}
