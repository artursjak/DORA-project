<script>
import QrScanner from "@/modules/login/components/QrScanner.vue";

export default {
  name: "Login",
  components: {
    QrScanner,
  },
  methods: {
    login() {
      this.$emit("login");
    }
  },
  emits: ["login"],
};
</script>

<template>
  <div class="login">
    <h1>scan chip</h1>
    <QrScanner @login="login()"/>
  </div>
</template>
<style scoped>
.login {
  width: 80%;
  display: flex;
  flex-direction: column;
  align-content: flex-start;
  background-color: #e3e3e3;
  border-radius: 1rem;
  padding: 2rem;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
}

h1 {
  margin: 0;
  margin-top: 1rem;
  margin-bottom: 1rem;
}
</style>