<script>
import Item from "@/modules/shop/components/Item.vue";
import Details from "@/modules/shop/components/Details.vue";
import ShopServices from "@/modules/shop/services/ShopServices.js";

export default {
  name: 'ItemList',
  components: {
    Item,
    Details
  },
  async created() {
    await this.fetchResources();
    await this.fetchSafetyGears();
    },
  data() {
    return {
      resources: [],
      safetyGears: [],
      showDetails: "",
    };
  },
  props: {
    selected: {
      type: Boolean,
      required: true
    },
    isAdmin: false
  },
  methods: {
    async fetchResources() {
      const shopService = new ShopServices();
      this.resources = await shopService.getResources();
    },
    async fetchSafetyGears() {
      const shopService = new ShopServices();
      this.safetyGears = await shopService.getSafetyGears();
    },
    clicked(event) {
      this.showDetails = event.currentTarget.id;
    },
    closeDetails() {
      this.showDetails = 0;
    }
  },
};

</script>

<template>
  <div v-if="showDetails">
    <Details @close-details="closeDetails" :itemId="showDetails" :is-Admin="isAdmin"/>
  </div>
    <div v-if="selected" class="items">
      <Item v-for="resource in resources" :name="resource.name" :id="resource.id" :updated="resource.lastModified"
            @click="clicked"/>
    </div>
    <div v-else class="items">
      <Item v-for="safetyGear in safetyGears" :name="safetyGear.name" :id="safetyGear.id"
            :updated="safetyGear.lastModified" @click="clicked"/>
  </div>
</template>

<style scoped>
.items {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 1rem;
  width: 100%;
}

</style>