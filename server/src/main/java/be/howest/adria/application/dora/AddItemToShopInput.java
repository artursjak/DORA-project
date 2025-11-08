package be.howest.adria.application.dora;

import java.util.UUID;

public class AddItemToShopInput {
    public final String name;
    public final String description;
    public final float price;
    public final boolean isResource;
    public final UUID adminId;

    public AddItemToShopInput(String name, String description, float price, boolean isResource, UUID adminId) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.isResource = isResource;
        this.adminId = adminId;
    }
}
