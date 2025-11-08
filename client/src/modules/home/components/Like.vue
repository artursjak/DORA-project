<template>
  <div class="like">
    <input type="checkbox" :id="labelKey">
    <label :for="labelKey">Kusjes ROEL</label>
  </div>

</template>
<script>
export default {
  name: "Like",
  props: {
    labelKey : String
  }
};
</script>
<style scoped>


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
  color : transparent;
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