package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.dora.DeleteItemInput;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;

import java.util.UUID;

public class DeleteItemController implements Controller<Request> {

    private final UseCase<DeleteItemInput> useCase;

    public DeleteItemController(UseCase<DeleteItemInput> useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Request request) {
        useCase.execute(new DeleteItemInput(UUID.fromString(request.pathParam("itemId")), UUID.fromString(request.body().getString("userId"))));
    }
}
