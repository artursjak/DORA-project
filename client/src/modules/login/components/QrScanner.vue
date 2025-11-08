<template>
  <div class="qr-code-scanner">
    <div id="qr-reader" style="width: 100%;"></div>
    <div v-if="scannedQrCode" class="result">
      <p>Scanned Code: {{ scannedQrCode }}</p>
    </div>
  </div>
</template>

<script>
import {Html5Qrcode} from "html5-qrcode";


export default {
  name: "QrScanner",
  data() {
    return {
      scannedQrCode: "",
    };
  },
  async mounted() {
    try {
      this.html5Qrcode = new Html5Qrcode("qr-reader");
      await this.html5Qrcode.start(
          {facingMode: "environment"}, // Use the back camera
          {
            fps: 10,
            qrbox: 400,
          },
          this.handleScan,
          this.handleError
      );
    } catch (err) {
      console.error("Unable to start scanning: ", err);
    }
  },
  methods: {
    handleScan(decodedText) {
      localStorage.setItem("UID", decodedText);
      this.$emit("login");
      this.stopScanner();
    },
    async stopScanner() {
      try {
        await this.html5Qrcode.stop();
      } catch (err) {
        console.error("Error stopping scanner: ", err);
      }
    },
    handleError(error) {
      console.warn("QR Code scanning error: ", error);
    }
  },
  emits: ["login"],
};
</script>

<style scoped>

.qr-code-scanner {
  width: 90%;
}

</style>