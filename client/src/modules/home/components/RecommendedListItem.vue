<script>
import Like from "@/modules/home/components/Like.vue";

export default {
  name: "RecommendedListItem",
  components: {Like},
  props: {
    bounty: Object,
    labelKey: String,
  }
};
</script>

<template>
  <div class="bounty">
    <div class="bounty-details">
      <div class="image-wrapper">
      </div>
      <div class="description">
        <h2>{{ bounty.name }}</h2>
        <p>{{ bounty.description }}</p></div>
    </div>
    <Like :label-key="labelKey"/>
  </div>
</template>
<style scoped>

.bounty {
  display: flex;
  align-items: center;
  font-family: sans-serif;
  justify-content: space-between;
  padding-bottom: 1rem;
  border-bottom: #f2edf6 medium solid;
  margin: auto auto 1rem;
  width: 80%;
}

.bounty-details {
  display: flex;
  justify-content: center;
}

.description {
  display: flex;
  flex-direction: column;
  justify-content: space-around;
  margin-right: 2rem;
  margin-left: 1rem;
}

.image-wrapper {
  width: 10rem;
  height: 10rem;
  background-image: url("@/assets/imagePlaceholder.jpg");
  background-repeat: no-repeat;
  background-size: cover;
  background-position: center;
  border-radius: 1.5rem;
}


input[type="checkbox"] {
  display: none;
}

input[type="checkbox"] + label {
  display: block;
  width: 4rem;
  height: 4rem;
  background-image: url("@/assets/icons/heart.png");
  background-repeat: no-repeat;
  background-size: cover;
  cursor: pointer;
  transition: ease-in 0.1s;

}

input[type="checkbox"]:checked + label {
  background-image: url("@/assets/icons/heartRed.png");
  animation: heartbeat 0.6s ease-in-out;
  display: inline-block;
}

@keyframes heartbeat {
  0%, 100% {
    transform: scale(1);
  }
  50% {
    transform: scale(1.2);
  }
}


</style>