<script>
import Bounty from "@/modules/bountyHistory/componets/Bounty.vue";

export default {
  name: "List",
  components: {Bounty},
  props: {
    list: Array,
    title: String
  },
};
</script>

<template>
  <div class="list-wrapper">
    <h2>{{ title }}</h2>
    <div class="list">
      <div class="item" v-for="item in list">
        <Bounty :list="item"/>
      </div>
    </div>
  </div>
</template>

<style scoped>
h2 {
  display: block;
  font-family: sans-serif;
  font-size: 1.5rem;
  font-weight: 600;
  margin-bottom: 1rem;
}

.list-wrapper {
  max-width: 35%;
  width: 100%;
}

.list {
  display: flex;
  flex-direction: column;
  max-height: 20rem;
  overflow: scroll;
  scrollbar-width: none;
  background-color: #fcf7ff;
  padding: 2rem;
  border-radius: 1.5rem;
  box-shadow: 0 0 10px #d9d9d9;
}

.item {
  padding: 1rem 0;
  border-bottom: 1px solid #d9d9d9;
}

.item:nth-child(even) {
  background-color: #f5eff8;
}

</style>