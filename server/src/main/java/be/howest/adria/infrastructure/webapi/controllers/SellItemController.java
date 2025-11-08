package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.dora.SellItemInput;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;

import java.util.UUID;

public class SellItemController implements Controller<Request> {
    private final UseCase<SellItemInput> sellItemUseCase;

    public SellItemController(UseCase<SellItemInput> sellItemUseCase) {
        this.sellItemUseCase = sellItemUseCase;
    }

    @Override
    public void handle(Request request) {
        UUID userId = UUID.fromString(request.body().getString("userId"));
        UUID itemId = UUID.fromString(request.body().getString("itemId"));
        Integer amount = request.body().getInteger("amount");
        sellItemUseCase.execute(new SellItemInput(itemId, userId, amount));
    }
}
