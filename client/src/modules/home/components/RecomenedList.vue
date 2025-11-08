<script>
import RecommendedListItem from "@/modules/home/components/RecommendedListItem.vue";

export default {
  name: "RecomenedList",
  components: {RecommendedListItem},
  data() {
    return {
      recommendedBounty: [
        {
          id: 1,
          name: 'Mona Lisa',
          reward: '$$$$$',
          distance: '1km',
          description: 'This is the highest bounty on our platform',
          addedBy: 'Donald Trump'
        },
        {
          id: 2,
          name: 'Mona Lisa',
          reward: '$$$$$',
          distance: '1km',
          description: 'This is the highest bounty on our platform',
          addedBy: 'Donald Trump'
        }
      ]
    };
  }
};
</script>

<template>
  <RecommendedListItem v-for="bounty in recommendedBounty" :key="bounty.id" :bounty="bounty" :label-key="bounty.id.toString()"/>
</template>
