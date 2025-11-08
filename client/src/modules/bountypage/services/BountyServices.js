import {get, put} from "@/assets/utils/api/api-methods.js";
export default class BountyServices {
    async getBounties() {
        const bountyItems = await get("bounty/all");
        return bountyItems.response;
    }

    async claimBounty(bountyId, userId) {
        await put(`bounty/${bountyId}/claim/${userId}`);
    }

    async getDetails(id) {
        const bountyItems = await get("bounty/all");
        for (const bountyItem of bountyItems.response) {
            if (bountyItem.id === id) {
                return bountyItem;
            }
        }
    }
}