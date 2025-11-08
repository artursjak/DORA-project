package be.howest.adria.infrastructure.webapi.presenters;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.dora.BuyItemOutput;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;

public class PurchaseItemPresenter implements OutputPort<BuyItemOutput> {

    private final ResponseHandler<String> responseHandler;

    public PurchaseItemPresenter(ResponseHandler<String> responseHandler) {
        this.responseHandler = responseHandler;
    }

    @Override
    public void present(BuyItemOutput data) {
        responseHandler.handle(data.itemId.toString());
    }
}
