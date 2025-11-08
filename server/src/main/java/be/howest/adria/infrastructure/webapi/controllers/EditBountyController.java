package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.dora.EditBountyInput;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;

import java.util.UUID;

public class EditBountyController implements Controller<Request> {
    private final UseCase<EditBountyInput> editBountyUseCase;

    public EditBountyController(UseCase<EditBountyInput> editBountyUseCase) {
        this.editBountyUseCase = editBountyUseCase;
    }


    @Override
    public void handle(Request request) {
        editBountyUseCase.execute(convertToUseCaseInput(request));
    }

    private EditBountyInput convertToUseCaseInput(Request request) {
        UUID id = UUID.fromString(request.pathParam("bountyId"));
        String name = request.body().getString("name");
        double reward = Double.parseDouble(request.body().getString("reward"));
        double amount = Double.parseDouble(request.body().getString("amount"));
        UUID issuer = UUID.fromString(request.body().getString("issuer"));
        return new EditBountyInput(
                id,
                name,
                reward,
                amount,
                issuer
        );
    }
}
