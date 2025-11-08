package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.dora.GetItemByIdInput;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;

import java.util.UUID;

public class GetItemByIdController implements Controller<Request> {
    private final UseCase<GetItemByIdInput> getItemByIdUseCase;
    public GetItemByIdController(UseCase<GetItemByIdInput> getItemByIdUseCase) {
        this.getItemByIdUseCase = getItemByIdUseCase;
    }

    @Override
    public void handle(Request request) {
        getItemByIdUseCase.execute(convertToUseCaseInput(request));
    }

    private GetItemByIdInput convertToUseCaseInput(Request request) {
        return new GetItemByIdInput(
                UUID.fromString(request.pathParam("itemId")));
    }
}
