package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.dora.NoInput;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;


public class GetAllUserDataController implements Controller<Request> {
    private final UseCase<NoInput> getAllUserDataInputUseCase;

    public GetAllUserDataController(UseCase<NoInput> getUserDataInputUseCase) {
        this.getAllUserDataInputUseCase = getUserDataInputUseCase;
    }

    @Override
    public void handle(Request request) {
        getAllUserDataInputUseCase.execute(new NoInput());
    }
}
