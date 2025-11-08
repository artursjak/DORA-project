package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.dora.DeleteBountyInput;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;

import java.util.UUID;

public class DeleteBountyController implements Controller<Request> {
    private final UseCase<DeleteBountyInput> useCase;

    public DeleteBountyController(UseCase<DeleteBountyInput> useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(Request request) {
        useCase.execute(new DeleteBountyInput(
                UUID.fromString(request.pathParam("bountyId")),
                UUID.fromString(request.body().getString("userId"))));
    }
}
