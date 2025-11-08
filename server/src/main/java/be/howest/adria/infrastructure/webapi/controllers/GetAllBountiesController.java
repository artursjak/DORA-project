package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.dora.NoInput;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;

public class GetAllBountiesController implements Controller<Request> {

    private final UseCase<NoInput> getAllBountiesUseCase;

    public GetAllBountiesController(UseCase<NoInput> getAllBountiesUseCase) {
        this.getAllBountiesUseCase = getAllBountiesUseCase;
    }

    @Override
    public void handle(Request request) {
        getAllBountiesUseCase.execute(new NoInput());
    }
}
