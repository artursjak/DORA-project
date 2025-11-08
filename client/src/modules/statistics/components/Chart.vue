<script>
import {Bar} from 'vue-chartjs';
import {Chart as ChartJS, Title, Tooltip, Legend, BarElement, CategoryScale, LinearScale} from 'chart.js';

ChartJS.register(Title, Tooltip, Legend, BarElement, CategoryScale, LinearScale);

export default {
  name: 'Chart',
  components: {Bar},
  data() {
    const DATA_SETS = [40,20, 12]; //NOSONAR
    return {
      chartData: {
        labels: ['January', 'February', 'March'],
        datasets: [{data: DATA_SETS}]
      },
      chartOptions: {
        responsive: true
      }
    };
  }
};

</script>

<template>
  <Bar
      id="my-chart-id"
      :options="chartOptions"
      :data="chartData"
  />
</template>
