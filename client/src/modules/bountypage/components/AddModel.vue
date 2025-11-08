<script>
import {post} from "@/assets/utils/api/api-methods.js";

export default {
  methods: {
    addBounty (e) {
      e.preventDefault();
      const date = this.deadline;
      const body = {
        name: this.name,
        reward: this.reward,
        amount: this.amount,
        issuer: localStorage.getItem("UID"),
        deadline: new Date(date).toLocaleDateString("en-GB").replaceAll("/", "-")
      };
      post("bounty", body);
      this.closeAddBountyComponent();
    },
    closeAddBountyComponent () {
      this.$emit("close");
    }
  },
  data () {
    return {
      name: "",
      reward: 0,
      amount: 0,
      issuer: "",
      deadline: ""
    };
  },
  name: "AddModel"
};
</script>

<template>
  <div class="cover">
    <article>
      <h3>Add Bounty</h3>
      <form>
        <label for="name">Name:</label>
        <input type="text" id="name" name="name" required v-model="name">

        <label for="reward">Reward:</label>
        <input type="number" id="reward" name="reward" min="0" required v-model="reward" step="any">

        <label for="amount">Amount:</label>
        <input type="number" id="amount" name="amount" min="0" required v-model="amount" step="any">

        <label for="deadline">Deadline:</label>
        <input type="date" id="deadline" name="deadline" required v-model="deadline">

        <input type="submit" value="Add bounty" @click="addBounty"/>
      <button @click="closeAddBountyComponent">
        close
      </button>
      </form>
    </article>
  </div>
</template>

<style scoped>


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
  display: block;
  color: #666;
}

select,
input[type="text"],
input[type="number"] {
  width: 100%;
  padding: 0.75rem;
  margin-bottom: 0.25rem;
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
  margin-left: 1rem;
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