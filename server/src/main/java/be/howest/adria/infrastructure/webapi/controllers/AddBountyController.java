package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.dora.AddBountyInput;
import be.howest.adria.domain.dora.Deadline;
import be.howest.adria.domain.dora.User;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;

public class AddBountyController implements Controller<Request> {
    private final UseCase<AddBountyInput> addBountyUseCase;

    public AddBountyController(UseCase<AddBountyInput> addBountyUseCase) {
        this.addBountyUseCase = addBountyUseCase;
    }
    @Override
    public void handle(Request request) {
        String name = request.body().getString("name");
        double reward = Double.parseDouble(request.body().getString("reward"));
        double amount = Double.parseDouble(request.body().getString("amount"));
        User issuer = User.create(request.body().getString("issuer"));
        Deadline deadline = Deadline.create(request.body().getString("deadline"));
        AddBountyInput input = new AddBountyInput(
                name,
                reward,
                amount,
                issuer,
                deadline
        );
        addBountyUseCase.execute(input);
    }
}
