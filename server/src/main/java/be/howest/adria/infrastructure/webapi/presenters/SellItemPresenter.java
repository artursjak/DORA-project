package be.howest.adria.infrastructure.webapi.presenters;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.dora.SellItemOutput;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;

public class SellItemPresenter implements OutputPort<SellItemOutput> {
    private final ResponseHandler<String> responseHandler;

    public SellItemPresenter(ResponseHandler<String> responseHandler) {
        this.responseHandler = responseHandler;
    }

    @Override
    public void present(SellItemOutput data) {
        responseHandler.handle(data.itemId.toString());
    }
}
