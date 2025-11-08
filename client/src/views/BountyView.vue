<template>
  <div class="bounty">
    <header>
      <input v-model="search" placeholder="Search..." type="text">
      <img :src="bolletjeMetPlus" @click="showAddBountyView" alt="bolletjeMetPlus">
    </header>
    <item-list :search="search"/>
  </div>
  <div class="modal-wrapper" v-if="showAddModel">
    <div class="add">
      <AddModel @close="closeAddBountyView"/>
    </div>
  </div>
</template>

<style>
.add {
  position: absolute;
  bottom: 50%;
  right: 50%;
  transform: translate(50%, 50%);
}

header img {
  width: 3rem;
  height: 3rem;
  margin-top:1.5rem;
  mix-blend-mode: multiply;
}

.modal-wrapper {
  position: fixed; /* Use fixed to ensure it covers the viewport */
  top: 0;
  left: 0;
  width: 100vw;
  height: 100vh;
  background-color: rgba(28, 23, 26, 0.62);
  z-index: 1000;
}

input {
  width: 15rem;
  padding: 12px 20px;
  margin: 1rem;
  display: inline-block;
  border: 1px solid #ccc;
  border-radius: 4px;
  box-sizing: border-box;
}

.bounty {
  background-color: #f9f5fd;
}
</style>

<script>
import itemList from "@/modules/bountypage/components/ItemList.vue";
import bolletjeMetPlus from "@/assets/icons/bolletjeMetPlus.jpg";
import AddModel from "@/modules/bountypage/components/AddModel.vue";

export default {
  name: "BountyView",
  methods: {
    showAddBountyView() {
      this.showAddModel = true;
      document.body.classList.add("no-scroll"); // Disable scrolling
    },
    closeAddBountyView() {
      this.showAddModel = false;
      document.body.classList.remove("no-scroll"); // Re-enable scrolling
    },
  },
  components: {
    AddModel,
    itemList,
  },
  data() {
    return {
      search: "",
      bolletjeMetPlus,
      showAddModel: false,
    };
  },
};
</script>
