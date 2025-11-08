<template>
  <header id="home-header">
    <div id="header-content">
      <h2><em>{{ recommendedBounty.name }}</em> • {{ recommendedBounty.distance }}</h2>
      <p>{{ recommendedBounty.description }}</p>
      <p class="inline">Reward: {{ recommendedBounty.reward }}</p>
      <p class="inline">Added by: {{ recommendedBounty.addedBy }}</p>
      <button id="header-button">Add to my itinerary</button>
    </div>
  </header>
</template>


<script>
export default {
  props: {
    recommendedBounty: {
      type: Object,
      required: true
    }
  }
};
</script>

<style>
#header-content {
  border-radius: 1rem;
  backdrop-filter: saturate(100%) blur(0.3rem);
  padding: 5rem 0 1.5rem 2rem;
  background: rgba(171, 140, 83, 0.4);
}

#home-header {
  border-radius: 1rem;
  margin: 0 6.25rem 6.25rem;
  background-image: url("@/assets/images/mona-lisa.jpg");
  background-size: cover;
  background-position: center;
  background-repeat: no-repeat;
  box-shadow: 0 0.2rem 0.4rem rgba(0, 0, 0, 0.5);
}

h2 {
  font-family: sans-serif;
  font-size: 3rem;

}

em {
  font-weight: bold;
}

p {
  font-family: sans-serif;
  font-size: 1.2rem;
  margin-top: 1rem;
}

#header-button {
  display: block;
  padding: 1rem 3rem;
  margin-top: 2rem;
  font-size: 1.5rem;
  color: black;
  background-color: #f1faff;
  border: none;
  border-radius: 1rem;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.inline {
  display: inline-block;
  margin-right: 2rem;
}
</style>