package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.dora.BuyItemInput;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;

import java.util.UUID;

public class PurchaseItemController implements Controller<Request> {

    private final UseCase<BuyItemInput> buyItemUseCase;

    public PurchaseItemController(UseCase<BuyItemInput> buyItemUseCase) {
        this.buyItemUseCase = buyItemUseCase;
    }

    @Override
    public void handle(Request request) {
        UUID userId = UUID.fromString(request.body().getString("userId"));
        UUID itemId = UUID.fromString(request.body().getString("itemId"));
        Integer amount = request.body().getInteger("amount");
        buyItemUseCase.execute(new BuyItemInput(itemId, userId, amount));
    }
}
