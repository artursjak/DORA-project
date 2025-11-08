import data from "../dummyData/bountyHistory.json";

class BountyHistoryService {


    static getBounties() {
        return data.bounties;
    }
}

export default BountyHistoryService;