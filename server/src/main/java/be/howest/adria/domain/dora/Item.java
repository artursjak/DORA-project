package be.howest.adria.domain.dora;

import be.howest.adria.domain.exceptions.ItemIsNotResourceException;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class Item {
    private final UUID id;
    private String name;
    private String description;
    private double price;
    private final boolean isResource;
    private final LocalDateTime createdAt;
    private LocalDateTime lastUpdatedAt;

    public Item(UUID id, String name, String description, double price, boolean isResource) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
        this.isResource = isResource;
        this.createdAt = LocalDateTime.now();
        this.lastUpdatedAt = LocalDateTime.now();
    }

    public Item(UUID id, String name, String description, double price, boolean isResource, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
        this.isResource = isResource;
        this.createdAt = createdAt;
        this.lastUpdatedAt = updatedAt;
    }

    public static Item create (UUID id, String name, String description, double price, boolean isResource) {
        return new Item(id, name, description, price, isResource);
    }

    public static  Item create (String name, String description, double price, boolean isResource) {
        return create(UUID.randomUUID(), name, description, price, isResource);
    }

    public UUID getId() {
        return id;
    }

    public double getBuyPrice() {
        if (this.isResource) {
            return this.price * 0.8;
        }
        throw new ItemIsNotResourceException("Item doesn't have buy price");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Item item = (Item) o;
        return Objects.equals(name, item.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public boolean isResource() {
        return isResource;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getLastUpdatedAt() {
        return lastUpdatedAt;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void updateUpdateTime() {
        this.lastUpdatedAt = LocalDateTime.now();
    }
}
