<script>
import Login from "@/modules/login/components/Login.vue";
import Nav from "@/modules/nav/components/Nav.vue";
import {RouterView} from 'vue-router';
import "./assets/base.css";
import "@/assets/base.css";


export default {
  components: {
    Nav,
    RouterView,
    Login
  },
  data() {
    return {isLoggedIn: false};
  },

  created() {
    this.checkLogin();
  },
  methods: {
    checkLogin() {
      if (localStorage.getItem("UID") !== null) {
        this.isLoggedIn = true;
      }
    },
    login() {
      this.isLoggedIn = true;
    }
  },

};
</script>

<template>
  <div v-if="isLoggedIn" class="nav-and-view">
    <Nav/>
    <RouterView/>
  </div>
  <div v-else class="login">
    <Login @login="login()"/>
  </div>
</template>

<style scoped>
.nav-and-view {
  display: flex;
  align-items: flex-start;
}

.nav-and-view > * {
  flex: 1;
}

.login {
  display: flex;
  align-items: center;
  justify-content: center;
}
</style>

