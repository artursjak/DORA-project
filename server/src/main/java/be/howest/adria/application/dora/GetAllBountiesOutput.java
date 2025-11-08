package be.howest.adria.application.dora;

import be.howest.adria.domain.dora.Bounty;

import java.util.List;

public class GetAllBountiesOutput {
    public final List<Bounty> allBounties;

    public GetAllBountiesOutput(List<Bounty> allBounties) {
        this.allBounties = allBounties;
    }

}
