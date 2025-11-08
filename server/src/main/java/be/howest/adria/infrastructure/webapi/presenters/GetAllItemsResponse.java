package be.howest.adria.infrastructure.webapi.presenters;

import be.howest.adria.application.dora.GetAllItemsOutput;
import be.howest.adria.domain.dora.Item;

import java.util.*;

public class GetAllItemsResponse {
    public final List<Map<String, String>> response;

    public GetAllItemsResponse(GetAllItemsOutput data) {
        this.response = createResponse(data);
    }

    private List<Map<String, String>> createResponse(GetAllItemsOutput data) {
        List<Map<String, String>> r = new ArrayList<>();
        for (Item item : data.allItems) {
            r.add(createItemMap(item));
        }
        return r;
    }

    private Map<String, String> createItemMap(Item item) {
        Map<String, String> temp = new HashMap<>();
        temp.put("id", item.getId().toString());
        temp.put("name", item.getName());
        temp.put("type", getType(item.isResource()));
        temp.put("price", String.valueOf(item.getPrice()));
        temp.put("lastModified", item.getLastUpdatedAt().toString());
        temp.put("description", item.getDescription());
        return temp;
    }

    private String getType(boolean resource) {
        if (resource) {
            return "resource";
        }
        return "equipment";
    }

}
