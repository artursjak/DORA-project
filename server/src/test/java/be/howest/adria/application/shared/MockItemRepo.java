package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.repositories.ItemRepo;
import be.howest.adria.domain.dora.Item;

import java.util.*;

public class MockItemRepo implements ItemRepo {
    private Set<Item> itemList;

    public MockItemRepo() {
        this.itemList = new HashSet<>();
    }

    @Override
    public Set<Item> getAllItems() {
        return itemList;
    }

    @Override
    public Optional<Item> getItemById(UUID id) {
        return itemList.stream().filter(item -> item.getId().equals(id)).findFirst();
    }

    @Override
    public void save(Item item) {
        if (itemList.contains(item)) throw new IllegalStateException("Item already exists");
        itemList.add(item);
    }

    @Override
    public void remove(Item item) {
        itemList.remove(item);
    }
}
