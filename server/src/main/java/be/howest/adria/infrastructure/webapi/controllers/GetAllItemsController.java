package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.dora.NoInput;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;

public class GetAllItemsController implements Controller<Request> {
    private final UseCase<NoInput> getAllItemsUseCase;

    public GetAllItemsController(UseCase<NoInput> getAllItemsUseCase) {
        this.getAllItemsUseCase = getAllItemsUseCase;
    }

    @Override
    public void handle(Request request) {
        getAllItemsUseCase.execute(new NoInput());
    }
}
