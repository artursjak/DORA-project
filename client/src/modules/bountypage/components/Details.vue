<script>
import BountyServices from "@/modules/bountypage/services/BountyServices.js";

export default {
  name: 'Details',
  async created() {
    await this.getDetails();
  },
  props: {
    bountyId: {
      type: String,
      required: true
    },
    isAdmin: false
  },
  data() {
    return {
      details: {},
      amount: 1
    };
  },
  computed: {
    isResource() {
      return this.details.type === 'resource';
    }
  },
  methods: {
    close(event) {
      this.$emit('closeDetails');
    },
    async getDetails() {
      const bountyService = new BountyServices();
      this.details = await bountyService.getDetails(this.bountyId);
    },
    claim() {
      const BountyService = new BountyServices();
      BountyService.claimBounty(this.bountyId, localStorage.getItem("UID"));
      this.$emit('closeDetails');
    }
  },
  emits: ['closeDetails']
};

</script>

<template>
  <div class="cover">
    <div class="window">
      <div class="cross" @click="close"></div>
      <div class="flex-container">
        <img src="@/assets/imagePlaceholder.jpg" :alt="this.details.name">
        <div class="details">
          <h2>{{ this.details.name }}</h2>
          <p>Minimal amount: {{ this.details.amount }}</p>
          <p>Total reward: {{ this.details.reward }} ADCO</p>
        </div>
      </div>
      <div class="claim-button" @click="claim">
        <p>Claim this bounty</p>
      </div>
    </div>
  </div>

</template>

<style scoped>
div.cover {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(0, 0, 0, 0.5);
}

div.window {
  position: fixed;
  margin-top: 5rem;
  left: 50%;
  top: 30%;
  transform: translate(-50%, -50%);
  background-color: #f0f0f0;
  width: 50rem;
  height: fit-content;
  border: #282828 solid 0.125rem;
  border-radius: 2rem;
  box-shadow: #282828 0.5rem 0.5rem 0.5rem 0.5rem;
}

.cross {
  float: right;
  width: 4rem;
  height: 4rem;
  margin-right: 1rem;
  margin-top: 1rem;
  background-image: url("@/assets/icons/cross.png");
  background-repeat: no-repeat;
  background-size: cover;
}

.cross:hover {
  cursor: pointer;
}

.flex-container {
  display: flex;
  flex-direction: row;
  margin-top: 4rem;
  margin-left: 2rem;
  margin-bottom: 7rem;
}

.details {
  margin-left: 2rem;
  margin-bottom: 3rem;
}

img {
  width: fit-content;
  height: fit-content;
}

p, label {
  font-size: 1.5rem;
  font-family: Verdana, Geneva, Tahoma, sans-serif;
  font-weight: 200;
  color: #282828;
}

input {
  width: 5rem;
  height: 1.5rem;
  margin-top: 1rem;
  font-size: 1.5rem;
  font-family: Verdana, Geneva, Tahoma, sans-serif;
  font-weight: 200;
  color: #282828;
  border: none;
}

.claim-button{
  position: fixed;
  bottom: 5rem;
  left: 50%;
  transform: translateX(-50%);
  padding: 0.5rem;
  background-color: #868686;
  color: #868686;
  text-align: center;
  line-height: 2rem;
  border-radius: 1rem;
}


.claim-button:hover {
  cursor: pointer;
}

.claim-button p{
  margin-top: 0;
}
</style>