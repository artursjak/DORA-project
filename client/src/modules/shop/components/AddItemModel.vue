<script>
import { post } from "@/assets/utils/api/api-methods.js";

export default {
  data() {
    return {
      name: "",
      description: "",
      price: "",
      isResource: false,
    };
  },
  methods: {
    addItem(e) {
      e.preventDefault();

      const body = {
        name: this.name,
        description: this.description,
        price: this.price,
        isResource: this.isResource,
        adminId: localStorage.getItem("UID"),
      };

      this.name = "";
      this.description = "";
      this.price = "";
      this.isResource = false;

      post("item", body);

      this.closeAddItemComponent();
    },
    closeAddItemComponent() {
      this.$emit("close");
      document.body.classList.remove("no-scroll"); // Re-enable scrolling
    },
    openAddItemComponent() {
      document.body.classList.add("no-scroll"); // Disable scrolling
    },
  },
  mounted() {
    this.openAddItemComponent();
  },
  beforeUnmount() {
    document.body.classList.remove("no-scroll");
  },
};
</script>

<template>
  <div class="cover">
    <article>
      <h3>Add Item</h3>
      <form>
        <label for="item-type">Select Type</label>
        <select id="item-type" v-model="isResource">
          <option :value="true">Resource</option>
          <option :value="false">Safety Gear</option>
        </select>

        <label for="name">Item Name</label>
        <input
            type="text"
            id="name"
            placeholder="Enter the name of the item"
            v-model="name"
        />

        <label for="description">Item Description</label>
        <input
            type="text"
            id="description"
            placeholder="Enter the description of the item"
            v-model="description"
        />

        <label for="price">Item Price</label>
        <input
            type="number"
            id="price"
            placeholder="Enter the price of the item"
            v-model="price"
            step="any"
        />

        <input type="submit" value="Add Item" @click="addItem" />
      </form>
      <button @click="closeAddItemComponent">
        close
      </button>
    </article>
  </div>
  <div class="no-scroll"></div>
</template>

<style scoped>
/* General Styles */

div.cover {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(0, 0, 0, 0.5);
}

article {
  position: fixed;
  transform: translate(-50%, -50%);
  top: 10%;
  background: linear-gradient(135deg, rgba(255, 255, 255, 1), rgba(245, 245, 245, 1));
  padding: 2rem;
  width: 30rem;
  height: fit-content;
  color: #333;
  border: #282828 solid 0.125rem;
  border-radius: 2rem;
  box-shadow: #282828 0.5rem 0.5rem 0.5rem 0.5rem;
}

/* Heading */
h3 {
  font-size: 1.5rem;
  margin-bottom: 1.5rem;
  text-align: center;
  color: #4A4A4A;
}

/* Form Elements */
label {
  font-size: 1rem;
  margin-bottom: 0.5rem;
  display: block;
  color: #666;
}

select,
input[type="text"],
input[type="number"] {
  width: 100%;
  padding: 0.75rem;
  margin-bottom: 1rem;
  border: 1px solid #ccc;
  border-radius: 6px;
  font-size: 1rem;
  color: #333;
  box-sizing: border-box;
}

select:focus,
input[type="text"]:focus,
input[type="number"]:focus {
  border-color: #4CAF50;
  outline: none;
  box-shadow: 0 0 5px rgba(76, 175, 80, 0.5);
}

/* Submit Button */
input[type="submit"], button {
  width: 100%;
  padding: 0.75rem;
  color: white;
  border: none;
  border-radius: 6px;
  font-size: 1rem;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

input[type="submit"] {
  background-color: #4CAF50;
}

button {
  background-color: #d00009;
}

input[type="submit"]:hover {
  background-color: #45a049;
}

button:hover {
  background-color: #d03b47;
}

/* Responsive Design */
@media (max-width: 600px) {
  article {
    padding: 1.5rem;
  }

  h3 {
    font-size: 1.3rem;
  }
}
</style>

<style>
/* Disable scrolling on the body */
.no-scroll {
  overflow: hidden;
}
</style>
