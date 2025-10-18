<template>

  <main>
    <button>PRESS ME</button>

    <li v-for="flavor in flavors">
      {{ flavor }}
    </li>

  </main>

</template>

<script setup>
  import { onMounted, ref } from "vue";

  let name = "Doritos-Jacked-Ranch-Hot-Wings"
  const flavors = ref([]);

  async function fetchData() {
    try {
      const response = await fetch(`http://localhost:8080/flavors/${name}`);
      if (!response.ok) {
        throw new Error('Network response was not ok');
      }
      const data = await response.json();
      flavors.value.push(...data);
    } catch (error) {
      console.error('Fetch error:', error);
    }
  }


  onMounted(() => {
    fetchData();
  })

</script>


<style scoped>
header {
  line-height: 1.5;
}

.logo {
  display: block;
  margin: 0 auto 2rem;
}

@media (min-width: 1024px) {
  header {
    display: flex;
    place-items: center;
    padding-right: calc(var(--section-gap) / 2);
  }

  .logo {
    margin: 0 2rem 0 0;
  }

  header .wrapper {
    display: flex;
    place-items: flex-start;
    flex-wrap: wrap;
  }
}
</style>
