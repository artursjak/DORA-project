<script>
import Details from "@/modules/bountypage/components/Details.vue";
import Item from "@/modules/bountypage/components/Item.vue";
import BountyServices from "@/modules/bountypage/services/BountyServices.js";

export default {
  name: "ItemList",
  components: {
    Item,
    Details
  },
  async created() {
    await this.fetchBounties();
  },
  data() {
    return {
      showDetails: "",
      bounties: []
    };
  },
  props: {
    search: {
      type: String
    }
  },
  methods: {
    async fetchBounties() {
      const bountyService = new BountyServices();
      this.bounties = await bountyService.getBounties();
    },
    clicked(event) {
      this.showDetails = event.currentTarget.id;
    },
    closeDetails() {
      this.showDetails = 0;
    }
  },
  computed: {
    filteredBounties() {
      if (!this.search) return this.bounties;
      return this.bounties.filter(bounty => {
        return Object.values(bounty).some(value => {
          return String(value).toLowerCase().includes(this.search.toLowerCase());
        });
      });
    }
  }
};

</script>

<template>
  <div v-if="showDetails">
    <Details :bountyId="showDetails" @close-details="closeDetails"/>
  </div>
  <div class="items">
    <Item v-for="bounty in filteredBounties" :id="bounty.id" :name="bounty.name" :updated="bounty.lastModified"
          @click="clicked"/>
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