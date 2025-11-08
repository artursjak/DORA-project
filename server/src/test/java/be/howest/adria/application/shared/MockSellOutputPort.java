package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.dora.SellItemOutput;

public class MockSellOutputPort implements OutputPort<SellItemOutput> {
    private SellItemOutput output;

    @Override
    public void present(SellItemOutput data) {
        output = data;
    }

    public SellItemOutput getOutput() {
        return output;
    }
}
