package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.dora.ClaimBountyInput;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;

import java.util.UUID;

public class ClaimBountyController implements Controller<Request> {
    private final UseCase<ClaimBountyInput> claimBountyInputUseCase;

    public ClaimBountyController(UseCase<ClaimBountyInput> claimBountyInputUseCase) {
        this.claimBountyInputUseCase = claimBountyInputUseCase;
    }

    @Override
    public void handle(Request request) {
        claimBountyInputUseCase.execute(createInput(request));
    }

    private ClaimBountyInput createInput(Request request) {
        return new ClaimBountyInput(UUID.fromString(request.pathParam("userId")), UUID.fromString(request.pathParam("bountyId")));
    }
}
