<script>
import '@tensorflow/tfjs-backend-webgl';
import * as cocoSsd from '@tensorflow-models/coco-ssd';

export default {
  name: "Scanner",
  async mounted() {
    // Load the camera feed
    const mediaStream = await navigator.mediaDevices.getUserMedia({video: true});
    this.mediaStream = mediaStream;
    this.$refs.video.srcObject = mediaStream;
    this.$refs.video.play();

    // Initialize object detection model
    this.initObjectDetector();
  },
  data() {
    return {
      mediaStream: null,
      objectDetector: null,
      objects: []
    };
  },
  methods: {
    async initObjectDetector() {
      // Load the COCO-SSD model
      this.objectDetector = Object.freeze(await cocoSsd.load());
      this.detectObjects();
    },
    async detectObjects() {
      if (!this.objectDetector) return;

      const predictions = await this.objectDetector.detect(this.$refs.video);
      this.objects = predictions;

      // Continue detecting objects
      requestAnimationFrame(this.detectObjects);
    }
  }
};
</script>

<template>
  <div class="scanner">
    <video ref="video" autoplay></video>

    <!-- Display detected objects -->
    <div v-for="(object, index) in objects" :key="index" class="object-box"
         :style="{ left: `${object.bbox[0] + -120}px`, top: `${object.bbox[1] - 100}px`, width: `${object.bbox[2]}px`, height: `${object.bbox[3]}px` }">
      <span>{{ object.class }} - {{ (object.score * 100).toFixed(2) }}%</span>
    </div>
  </div>
</template>

<style scoped>
.scanner {
  width: 100%;
  height: 100vh;
  position: relative;
  overflow: hidden;
}

video {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.object-box {
  position: absolute;
  border: medium solid red;
  color: red;
  padding: 2px;
  font-size: 2rem;
  pointer-events: none;
}
</style>
