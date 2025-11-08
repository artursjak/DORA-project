<script>



export default {
  name: "Nav",
  components: {}
};
</script>

<template>
  <header>
    <nav>
    <img alt="DORA logo" class="logo" src="../../../assets/images/logo.jpg" width="125" height="125"/>
      <RouterLink to="/" id="nav-home">Home</RouterLink>
      <RouterLink to="/profile" id="nav-profile">Profile</RouterLink>
      <RouterLink to="/bounty" id="nav-bounty">Bounty</RouterLink>
      <RouterLink to="/shop" id="nav-shop">Shop</RouterLink>
      <RouterLink to="/map" id="nav-map">Map</RouterLink>
      <RouterLink to="/scan" id="nav-scan">Scan</RouterLink>
    </nav>
  </header>
</template>

<style scoped>
nav a{
  background-repeat: no-repeat;
  background-position:top;
  background-size: 2rem;
  text-align: center;
  padding-top: 2.5rem;
  transition: ease-out 0.2s;

}

nav a:hover {
  scale: 1.2;
  transition: ease-out 0.2s;
}

#nav-home {
  background-image: url("../../../assets/icons/home.png");
}

#nav-profile {
  background-image: url("../../../assets/icons/profile.png");
}

#nav-bounty {
  background-image: url("../../../assets/icons/bounty.png");
}

#nav-shop {
  background-image: url("../../../assets/icons/shop.png");
}

#nav-map {
  background-image: url("../../../assets/icons/map.png");
}

#nav-scan {
  background-image: url("../../../assets/icons/scan.png");
}

nav {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: space-around;
  font-family: sans-serif;
  height: 100%;

}

header {
  min-width: 5rem;
  max-width: 7%;
  height: 100dvh;
  background: #fdf7ff;
  align-items: center;
  position: sticky;
  top: 0;
}

img {
  max-width: 80%;
  height: auto;
  border-radius: 50%;
}


</style>