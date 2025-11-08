package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.dora.GetBoutyByIdInput;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;

import java.util.UUID;

public class GetBountyByIdController implements Controller<Request> {
    private final UseCase<GetBoutyByIdInput> getBoutyByIdInputUseCase;

    public GetBountyByIdController(UseCase<GetBoutyByIdInput> getBoutyByIdInputUseCase) {
        this.getBoutyByIdInputUseCase = getBoutyByIdInputUseCase;
    }



    @Override
    public void handle(Request request) {
        getBoutyByIdInputUseCase.execute(new GetBoutyByIdInput(UUID.fromString(request.pathParam("bountyId"))));
    }
}
