<script>
import Chart from "@/modules/statistics/components/Chart.vue";

export default {
  name: "ChartView",
  components: {Chart},

  data() {
    return {
      selectedChart: "totalEarnings"
    };
  }
};
</script>

<template>
  <div class="chart-view">
    <div class="chart-nav">
      <div>
        <input type="radio" name="chart-nav" value="totalEarnings" id="total-earnings" v-model="selectedChart">
        <label for="total-earnings">Total Earnings</label>
      </div>
      <div>
        <input type="radio" name="chart-nav" value="bountiesClaimed" id="bounties-claimed" v-model="selectedChart">
        <label for="bounties-claimed">Bounties Claimed</label>
      </div>
      <div>
        <input type="radio" name="chart-nav" value="amountOfCoalSold" id="amount-of-coal-sold" v-model="selectedChart">
        <label for="amount-of-coal-sold">Amount of coal sold</label>
      </div>
      <div>
        <input type="radio" name="chart-nav" value="amountOfGoldSold" id="amount-of-gold-sold" v-model="selectedChart">
        <label for="amount-of-gold-sold">Amount of gold sold</label>
      </div>
      <div>
        <input type="radio" name="chart-nav" value="amountOfIronSold" id="amount-of-iron-sold" v-model="selectedChart">
        <label for="amount-of-iron-sold">Amount of iron sold</label>
      </div>
      <div>
        <input type="radio" name="chart-nav" value="treasuresFound" id="treasures-found" v-model="selectedChart">
        <label for="treasures-found">Treasures Found</label>
      </div>
    </div>
    <div class="chart">
      <Chart/>
    </div>

  </div>
</template>

<style scoped>
.chart-view {
  display: flex;
  align-content: space-between;
  padding-bottom: 3rem;
  max-width: 90%;
  margin: 3rem auto 0;
}

input[type=radio] {
  display: none;
}

.chart-nav {
  display: flex;
  flex-direction: column;
  width: auto;
  padding-right: 1rem;
  margin-right: 1rem;
  border-right: #f2edf6 medium solid;
}

input[type=radio] + label {
  margin-bottom: 0.4rem;
  background-color: #f9f5fd;
  padding: 0.7rem;
  display: block;
  border-radius: 0.5rem;
  font-family: sans-serif;
  transition: ease-in 0.1s;
}

input[type=radio]:checked + label {
  background-color: #f1faff;

}

input[type=radio] + label:hover {
  scale: 1.05;
  transition: ease-in 0.1s;
}


.chart {
  width: 80%;
}
</style>