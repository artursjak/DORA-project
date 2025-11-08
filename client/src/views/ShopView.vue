<template>
  <div class="shop">
    <h1>Shop</h1>
    <div class="container">
      <div class="filter-container">
        <img :src="bolletjeMetPlus" v-if="isAdmin" @click="handleAddItem" alt="add item"/>
        <div class="filter">
          <select id="Type">
            <option value="all">All</option>
            <option value="clothing">Clothing</option>
            <option value="accessories">Accessories</option>
            <option value="toys">Toys</option>
          </select>
        </div>
        <div class="filter">
          <select id="price">
            <option value="all">All prices</option>
            <option value="low price">Low price</option>
            <option value="medium price">Medium price</option>
            <option value="high price">High price</option>
          </select>
        </div>
        <div class="filter">
          <select id="size">
            <option value="all">All sizes</option>
            <option value="small">Small size</option>
            <option value="medium">Medium size</option>
            <option value="large">Large size</option>
          </select>
        </div>
        <div class="filter">
          <input v-model="selected" value="resources" type="radio" id="Resources" name="type" checked>
          <label for="Resources" class="left">Resources</label>
          <input v-model="selected" value="safetyGear" type="radio" id="SafetyGear" name="type">
          <label for="SafetyGear" class="right">Safety Gear</label>
        </div>
      </div>
      <item-list :selected="selected === `resources`" :is-admin="isAdmin"/>
    </div>
  </div>
  <div class="modal-wrapper" v-if="showAddModel">
    <div class="add" >
      <AddModel @close="showAddModel = false"/>
    </div>
  </div>
</template>

<style scoped>

.shop {
  min-height: 50vh;
  display: flex;
  flex-direction: column;
  margin-left: 1rem;
  margin-right: 1rem;
  margin-bottom: 2rem;
}

.container {
  width: 100%;
  background-color: #f0f0f0;
}

.filter-container {
  display: flex;
  justify-content: space-around;
}

.filter-container img {
  width: 3rem;
  height: 3rem;
  padding-top:1.5rem ;
}

.filter {
  display: flex;
  flex-direction: row;
  justify-content: flex-start;
  margin: 1rem;
}

select {
  padding: 0.5rem;
  margin: 0.5rem;
  border-radius: 5px;
  border: 1px solid #ccc;
}

.add{
  position: absolute;
  bottom: 50%;
  right: 50%;
  transform: translate(50%, 50%);
}

select:hover {
  background-color: #f0f0f0;
  box-shadow: 0 2px 4px #282828;
}

input[type="radio"] {
  display: none;
}

label {
  padding: 0.5rem;
  margin: 0.5rem 0 0.5rem 0;
  border: 1px solid #ccc;
  cursor: pointer;
}

label.left {
  border-top-left-radius: 10px;
  border-bottom-left-radius: 10px;
}

label.right {
  border-top-right-radius: 10px;
  border-bottom-right-radius: 10px;
}

input[type="radio"]:checked + label {
  background-color: #f0f0f0;
  box-shadow: 0 2px 4px #282828;
}
.modal-wrapper{
  position: absolute;
  width: 100vw;
  height: 100vh;
  background-color: rgba(28, 23, 26, 0.62);
}
</style>
<script>
import ItemList from "@/modules/shop/components/ItemList.vue";
import AddModel from "@/modules/shop/components/AddItemModel.vue";
import {get} from "@/assets/utils/api/api-methods.js";
import bolletjeMetPlus from "@/assets/icons/bolletjeMetPlus.jpg";

export default {
  components: {
    ItemList,
    AddModel,
  },

  methods: {
    handleAddItem(){
      this.showAddModel = true;
    }
  },

  data() {
    return {
      selected: `resources`,
      isAdmin: false,
      bolletjeMetPlus,
      showAddModel: false,
    };
  },

  async mounted() {
    const id = localStorage.getItem("UID");
    const userdata = await get(`user/${id}`);
    this.isAdmin = userdata.isAdmin;
  }
};

</script>