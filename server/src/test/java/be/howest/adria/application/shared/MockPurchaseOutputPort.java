package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.dora.BuyItemOutput;

public class MockPurchaseOutputPort implements OutputPort<BuyItemOutput> {
    private BuyItemOutput output;

    @Override
    public void present(BuyItemOutput data) {
        output = data;
    }

    public BuyItemOutput getOutput() {
        return output;
    }

}
