package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.dora.EditItemInShopInput;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;

import java.util.UUID;

public class EditItemInShopController implements Controller<Request> {
    private final UseCase<EditItemInShopInput>editItemInShopUseCase;

    public EditItemInShopController(UseCase<EditItemInShopInput> editItemInShopUseCase) {
        this.editItemInShopUseCase = editItemInShopUseCase;
    }


    @Override
    public void handle(Request request) {
        editItemInShopUseCase.execute(convertToUseCaseInput(request));
    }

    private EditItemInShopInput convertToUseCaseInput(Request request) {
        return new EditItemInShopInput(
                UUID.fromString(request.pathParam("itemId")),
                request.body().getString("name"),
                request.body().getString("description"),
                request.body().getFloat("price"),
                UUID.fromString(request.body().getString("adminId"))
        );
    }
}
