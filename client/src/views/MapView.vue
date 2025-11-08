<template>
  <div class="map">
    <h1>This is a map page</h1>
    <Map/>
  </div>
</template>

<script>
import Map from "@/modules/map/components/Map.vue";

export default {
  name: "MapView",
  components: {
    Map
  }
};
</script>