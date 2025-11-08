<script>
export default {
  props: {
    name: {
      type: String,
      required: true,
    },
    id: {
      type: String,
      required: true,
    },
    updated: {
      type: Number,
    },
    description: {
      type: String,
      default: 'No description available'
    }
  },
  methods: {
    fromDateToDaysAgo(date) {
      date = new Date(date);
      const diffTime = Math.abs(new Date() - date);
      let diffDays = Math.ceil(diffTime / (1000 * 60 * 60 * 24));
      diffDays -= 1;
      if (diffDays === 0) return "due today";

      if (diffDays === 1) return "due tomorrow";

      return diffDays + " days left";
    },
    getRandomDate() {
      const now = new Date();
      const array = new Uint8Array(1);
      crypto.getRandomValues(array);
      const DAYS_IN_WEEK = 7;
      const randomDaysAhead = array[0] % DAYS_IN_WEEK;
      return this.fromDateToDaysAgo(new Date(now.getTime() + randomDaysAhead * 24 * 60 * 60 * 1000));
    }

  },
  async created() {
    this.fromDateToDaysAgo(this.updated);
  },

};

</script>

<template>
  <div class="item" :id="id">
    <img src="@/assets/imagePlaceholder.jpg" :alt="name">
    <p>{{ name }}</p>
    <p>deadline :  {{ getRandomDate()}}</p>
  </div>
</template>

<style scoped>
  .item{
    color: #181818;
    display: flex;
    flex-direction: column;
    padding: 1rem;
    box-shadow:  0 4px 6px rgba(0, 0, 0, 0.1);
    border-radius: 20px;
  }
  .item:hover{
    cursor: pointer;
    box-shadow:  0 4px 6px rgba(0, 0, 0, 0.2);
  }
  img{
    border-radius: 20px;
  }
</style>