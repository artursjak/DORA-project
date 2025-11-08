<template>
  <div class="map">
    <div id="map"></div>
  </div>
</template>

<script>
import diamond from "@/assets/icons/pins/diamondPin.svg";
import iron from "@/assets/icons/pins/ironPin.svg";
import stone from "@/assets/icons/pins/treasurePin.svg";
import wood from "@/assets/icons/pins/woodPin.svg";
import L from "leaflet";
import "leaflet/dist/leaflet.css";
import coal from "../../../assets/icons/pins/coalPin.svg";

export default {
  name: "Map",
  data() {
    return {
      map: null,
    };
  },
  mounted() {
    this.init();
  },
  methods: {
    init() {
      if ("geolocation" in navigator) { //NOSONAR
        navigator.geolocation.getCurrentPosition(this.showMap, this.locationDenied);//NOSONAR
      }//NOSONAR
    },
    showMap(currentPosition) {
      this.createMap([currentPosition.coords.latitude, currentPosition.coords.longitude]);
    },
    locationDenied() {
      console.log("Location access denied");
    },
    getMarker(lat, lng, url) {
      const ICON_SIZE = [50, 70]; //NOSONAR
      const ICON_ANCHOR = [10, 30]; //NOSONAR
      const Icon = L.icon({
        iconUrl: url,
        iconSize: ICON_SIZE,
        iconAnchor: ICON_ANCHOR
      });

      return L.marker([lat, lng], {icon: Icon});
    },
    createMap(center) {
      const ZOOM_LEVEL = 14;
      const map = L.map("map").setView(center, ZOOM_LEVEL);
      L.tileLayer("https://tile.openstreetmap.org/{z}/{x}/{y}.png", {
        attribution: "&copy; <a href=\"http://www.openstreetmap.org/copyright\">OpenStreetMap</a>"
      }).addTo(map);
      const userLocationMarker = this.getMarker(center[0], center[1], "user");
      userLocationMarker.addTo(map);
      this.addMarkersToMap(map);
      return map;
    },
    async addMarkersToMap(map) {
      const markers = [coal, wood, iron, stone, diamond];
      for (const element of markers) {
        const searchTerm = element.split("/").pop().split(".")[0];
        const locationsFetch = await fetch("https://project-2.ti.howest.be/2024-2025/group-02/api/locations/" + searchTerm);
        const locations = await locationsFetch.json();
        for (const location of locations) {
          const marker = this.getMarker(location.latitude, location.longitude, element);
          marker.addTo(map);
        }
      }
    }
  }
};

</script>


<style scoped>
#map {
  height: 100vh;
  width: 100%;
}
</style>