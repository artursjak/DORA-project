package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.dora.GetUserDataInput;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;

import java.util.UUID;

public class GetUserDataController implements Controller<Request>{
    private final UseCase<GetUserDataInput> getUserDataInputUseCase;

    public GetUserDataController(UseCase<GetUserDataInput> getUserDataInputUseCase) {
        this.getUserDataInputUseCase = getUserDataInputUseCase;
    }

    @Override
    public void handle(Request request) {
        UUID id = UUID.fromString(request.pathParam("id"));
        getUserDataInputUseCase.execute(new GetUserDataInput(id));
    }
}