package be.howest.adria.application.dora;

import be.howest.adria.domain.dora.Item;

public class GetItemByIdOutput {
    public final Item item;
    public GetItemByIdOutput(Item item) {
        this.item = item;
    }
}
