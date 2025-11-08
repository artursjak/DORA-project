package be.howest.adria.infrastructure.webapi.presenters;

import be.howest.adria.application.dora.GetAllBountiesOutput;
import be.howest.adria.domain.dora.Bounty;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GetAllBountiesResponse {
    public final List<Map<String, String>> response;

    public GetAllBountiesResponse(GetAllBountiesOutput data) {
        this.response = createResponse(data);
    }

    private List<Map<String, String>> createResponse(GetAllBountiesOutput data) {
        List<Map<String, String>> r = new ArrayList<>();
        for (Bounty bounty : data.allBounties) {
            r.add(createBountyMap(bounty));
        }
        return r;
    }

    private Map<String, String> createBountyMap(Bounty bounty) {
        Map<String, String> temp = new HashMap<>();
        temp.put("id", bounty.getId().toString());
        temp.put("issuer", bounty.getIssuer().name());
        temp.put("name", bounty.getName());
        temp.put("reward", String.valueOf(bounty.getReward()));
        temp.put("amount", String.valueOf(bounty.getAmount()));
        temp.put("status", bounty.getStatus().toString());
        temp.put("claimer", bounty.getClaimer() == null ? null : bounty.getClaimer().name());
        temp.put("deadline", bounty.getDeadline().toString());
        return temp;
    }
}
