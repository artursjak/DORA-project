import {get, del} from "@/assets/utils/api/api-methods.js";

export default class ShopServices {
    async getResources() {
        const shopItems =  await get("item/all");
        const resources = [];
        for (const shopItem of shopItems.response) {
            if (shopItem.type === "resource") {
                resources.push(shopItem);
            }
        }
        return resources;
    }

    async getSafetyGears() {
        const shopItems =  await get("item/all");
        const safetyGears = [];
        for (const shopItem of shopItems.response) {
            if (shopItem.type === 'equipment') {
                safetyGears.push(shopItem);
            }
        }
        return safetyGears;
    }

    async getDetails(id) {
        const shopItems = await get("item/all");
        for (const shopItem of shopItems.response) {
            if (shopItem.id === id) {
                return shopItem;
            }
        }
    }

    async buy(id, amount) {
        return true;
    }

    async deleteItem(id, body) {
        await del(`item/${id}/delete`, body);
    }
}