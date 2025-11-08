package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.dora.ApproveBountyInput;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;

import java.util.UUID;

public class ApproveBountyController implements Controller<Request> {
    private final UseCase<ApproveBountyInput> approveBountyInputUseCase;

    public ApproveBountyController(UseCase<ApproveBountyInput> approveBountyInputUseCase) {
        this.approveBountyInputUseCase = approveBountyInputUseCase;
    }

    @Override
    public void handle(Request request) {
        approveBountyInputUseCase.execute(createInput(request));
    }

    private ApproveBountyInput createInput(Request request) {
        return new ApproveBountyInput(
                UUID.fromString(request.body().getString("adminId")),
                UUID.fromString(request.pathParam("bountyId")),
                request.body().getBoolean("approval")
                );
    }
}
