<template>
  <div class="profile">
    <h1>profile</h1>
    <div class="lists">
      <List :list="list" title="bounty history"/>
      <List :list="list" title="your posted bounties"/>
    </div>
    <ChartView/>
  </div>
</template>

<style scoped>
.lists {
  display: flex;
  justify-content: space-around;
  width: 100%;
}


</style>

<script>

import List from "@/modules/bountyHistory/componets/List.vue";
import BountyHistoryService from "@/modules/bountyHistory/service/bountyHistoryService.js";
import ChartView from "@/modules/statistics/components/chartView.vue";


export default {
  name: "ProfileView",
  components: {ChartView, List},
  data() {
    return {
      list: BountyHistoryService.getBounties()
    };
  }
};

</script>