package be.howest.adria.domain;

import be.howest.adria.domain.dora.Item;
import be.howest.adria.domain.exceptions.ItemIsNotResourceException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class ItemTest {

    @Test
    void itemIsResourceAndHasValidBuyPrice() {
        Item item = Item.create("Coal", "ok", 1.00, true);
        assertEquals(0.80, item.getBuyPrice());
    }

    @Test
    void itemIsNotResource() {
        Item item = Item.create("Coal", "ok", 1.00, false);
        Assertions.assertThrows(ItemIsNotResourceException.class, item::getBuyPrice);
    }

    @Test
    void getterTests() {
        LocalDateTime time = LocalDateTime.now();
        Item item = new Item(UUID.randomUUID(),"Coal", "ok", 1.00, false, time, time);



        assertEquals("Coal", item.getName());
        assertEquals("ok", item.getDescription());
        assertEquals(1.00, item.getPrice());
        assertFalse(item.isResource());
        assertEquals(time, item.getCreatedAt());
        assertEquals(time, item.getLastUpdatedAt());
    }
}
