<script>
import ShopServices from "@/modules/shop/services/ShopServices.js";

export default {
  name: "Details",
  async created() {
    await this.getDetails();
  },
  props: {
    itemId: {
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
      return this.details.type === "resource";
    }
  },
  methods: {
    close(event) {
      this.$emit("closeDetails");
    },
    async getDetails() {
      const shopService = new ShopServices();
      this.details = await shopService.getDetails(this.itemId);
    },
    updateAmount(event) {
      this.amount = parseInt(event.target.value);
    },
    buy() {
      const shopService = new ShopServices();
      shopService.buy(this.itemId, this.amount);
      this.$emit("closeDetails");
    },
    del() {
      const shopService = new ShopServices();
      const body = {
        name: this.details.name,
        userId: localStorage.getItem("UID")
      };
      shopService.deleteItem(this.itemId, body);
      location.reload();
      this.$emit("closeDetails");
    }
  },
  emits: ["closeDetails"]
};

</script>

<template>
  <div class="cover">
    <div class="window">
      <div class="cross" @click="close"></div>
      <div class="flex-container">
        <img :alt="this.details.name" src="@/assets/imagePlaceholder.jpg">
        <div class="details">
          <h2>{{ this.details.name }}</h2>
          <p>{{ this.details.description }}</p>
          <p>Price: {{ this.details.price }} ADCO</p>
          <label for="quantity">Quantity:
            <input id="quantity" :value="amount" max="20" min="1" type="number" @input="updateAmount">
            {{ isResource ? "kg" : "" }}
          </label>
          <p>Total price: {{ this.details.price * amount }} ADCO</p>
        </div>
      </div>
      <div class="buy-button" @click="buy">
        <p>Buy</p>
      </div>
      <div v-if="isAdmin" class="del-button" @click="del">
        <p>Delete</p>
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

.buy-button,
.del-button {
  position: fixed;
  bottom: 5rem;
  left: 50%;
  transform: translateX(-50%);
  width: 10rem;
  height: 3rem;
  background-color: #868686;
  color: #868686;
  text-align: center;
  line-height: 3rem;
  border-radius: 1rem;
}

.del-button {
  background-color: red;
  bottom: 1rem;
}

.buy-button:hover,
.del-button:hover {
  cursor: pointer;
}

.buy-button p,
.del-button p {
  margin-top: 0;
}
</style>