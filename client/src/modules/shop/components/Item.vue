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
      type: String,
      //default: new Date(),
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
      if (diffDays === 0) return "today";

      if (diffDays === 1) return "yesterday";

      return diffDays + " days ago";
    }
  },
  async created() {
    this.fromDateToDaysAgo(this.updated);
  }
};

</script>

<template>
  <div class="item" :id="id">
    <img src="@/assets/imagePlaceholder.jpg" :alt="name">
    <p>{{ name }}</p>
    <p>Updated {{ fromDateToDaysAgo(updated) }}</p>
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