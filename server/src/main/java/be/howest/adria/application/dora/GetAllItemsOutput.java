package be.howest.adria.application.dora;

import be.howest.adria.domain.dora.Item;

import java.util.Set;

public class GetAllItemsOutput {
    public final Set<Item> allItems;
    public GetAllItemsOutput(Set<Item> allItems) {
        this.allItems = allItems;
    }
}
