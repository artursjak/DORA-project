<script>

export default {
  name: "Bounty",
  props: {
    list: Object
  }
};
</script>

<template>
  <div class="bounty">
    <h3>{{ list.name }}</h3>
    <div class="description">
      <div class="item-description">
        <p v-if="list.type">{{ list.type }}</p>
        <p v-if="list.weight">{{ list.weight }}</p>
        <p v-if="list.price">{{ list.price }}</p></div>
      <div class="item-date">
        <span>{{ list.date }} 5/11/05</span>
      </div>
    </div>
  </div>
</template>

<style scoped>
.bounty {
  display: flex;
  flex-direction: column;
  font-family: sans-serif;
  padding: 1rem 0.5rem;
  flex-wrap: nowrap;
  overflow: hidden;
}

.item-description {
  display: inline-flex;
}

p {
  background-image: url("@/assets/images/bulletPoint.png");
  background-repeat: no-repeat;
  background-position: left;
  background-size: 1.5rem;
  color: #868686;
  padding-left: 2rem;
}

p:first-child {
  background-image: none;
  padding-left: 0;
}


.description {
  display: flex;
  justify-content: space-between;
  margin-top: 1rem;
}
</style>