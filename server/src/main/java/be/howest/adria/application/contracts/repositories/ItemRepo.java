package be.howest.adria.application.contracts.repositories;

import be.howest.adria.domain.dora.Item;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public interface ItemRepo {
    Set<Item> getAllItems();
    Optional<Item> getItemById(UUID id);
    void save(Item item);
    void remove(Item item);
}
