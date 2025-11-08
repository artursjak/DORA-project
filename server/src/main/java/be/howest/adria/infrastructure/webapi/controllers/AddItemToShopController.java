package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.dora.AddItemToShopInput;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;

import java.util.UUID;

public class AddItemToShopController implements Controller<Request> {
    private final UseCase<AddItemToShopInput> addItemToShopUseCase;

    public AddItemToShopController(UseCase<AddItemToShopInput> addItemToShopUseCase) {
        this.addItemToShopUseCase = addItemToShopUseCase;
    }

    @Override
    public void handle(Request request) {
        String name = request.body().getString("name");
        String description = request.body().getString("description");
        float price = request.body().getFloat("price");
        boolean isResource = request.body().getBoolean("isResource");
        UUID adminId = UUID.fromString(request.body().getString("adminId"));
        addItemToShopUseCase.execute(new AddItemToShopInput(name, description, price, isResource, adminId));
    }
}
