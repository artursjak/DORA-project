<script setup>
import RecomenedList from "@/modules/home/components/RecomenedList.vue";
</script>

<template>
  <main>
    <h1>Recommended Bounty</h1>
    <HomeRecommended :recommendedBounty="recommendedBounty"/>
    <RecomenedList/>
  </main>
</template>

<script>
import HomeRecommended from '../modules/home/components/HomeRecommended.vue';

export default {
  components: {
    HomeRecommended
  },
  data() {
    return {
      recommendedBounty:
          {
            id: 1,
            name: 'Mona Lisa',
            reward: '$$$$$',
            distance: '1km',
            description: 'This is the highest bounty on our platform',
            addedBy: 'Donald Trump'
          }
    };
  }
};
</script>
