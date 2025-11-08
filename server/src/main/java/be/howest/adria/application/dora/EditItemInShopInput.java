package be.howest.adria.application.dora;

import java.util.UUID;

public class EditItemInShopInput {
    public final UUID id;
    public final String name;
    public final String description;
    public final Float price;
    public final UUID adminId;
    public EditItemInShopInput(UUID id, String name, String description, float price, UUID adminId) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.adminId = adminId;
    }
}
