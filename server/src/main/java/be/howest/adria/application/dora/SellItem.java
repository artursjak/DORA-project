package be.howest.adria.application.dora;

import be.howest.adria.application.contracts.repositories.FinancialRepo;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;



public class SellItem implements UseCase<SellItemInput> {
    private final FinancialRepo financialRepo;
    private final OutputPort<SellItemOutput> outputPort;

    public SellItem(FinancialRepo financialRepo, OutputPort<SellItemOutput> outputPort) {
        this.financialRepo = financialRepo;
        this.outputPort = outputPort;
    }

    @Override
    public void execute(SellItemInput input) {
        if (input.itemId == null) throw new IllegalArgumentException("itemId cannot be null");
        if (input.userId == null) throw new IllegalArgumentException("userId cannot be null");
        if (input.amount <= 0) throw new IllegalArgumentException("amount must be greater than 0");
        financialRepo.sellItem(input.itemId, input.userId, input.amount);
        outputPort.present(new SellItemOutput(input.itemId));
    }
}
