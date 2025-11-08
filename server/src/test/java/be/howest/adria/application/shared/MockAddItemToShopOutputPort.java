package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.dora.AddItemToShopOutput;

public class MockAddItemToShopOutputPort implements OutputPort<AddItemToShopOutput> {
    private AddItemToShopOutput output;

    @Override
    public void present(AddItemToShopOutput data) {
        output = data;
    }

    public AddItemToShopOutput getOutput() {
        return output;
    }
}
