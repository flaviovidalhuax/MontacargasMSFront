<template>
  <ul class="marcas">
    <li v-for="m in lista" :key="m.nombre" class="marca">
      <img v-if="m.logo" :src="m.logo" :alt="m.nombre" loading="lazy">
      <span v-else>{{ m.nombre }}</span>
    </li>
  </ul>
</template>

<script setup lang="ts">
import { marcas } from '@/data/catalogo'

// El logotipo se busca por nombre en src/assets/marcas/logos/ (ej. nissan.svg)
const archivos = import.meta.glob<string>('@/assets/marcas/logos/*.{svg,png,webp,jpg,jpeg}', {
  eager: true,
  import: 'default',
})

const lista = marcas.map(nombre => ({
  nombre,
  logo: Object.entries(archivos).find(([ruta]) =>
    ruta.split('/').pop()!.replace(/\.\w+$/, '').toLowerCase() === nombre.toLowerCase(),
  )?.[1],
}))
</script>

<style scoped>
.marcas { list-style: none; padding: 0; display: grid; gap: 16px; grid-template-columns: repeat(auto-fit, minmax(min(100%, 150px), 1fr)); }
.marca { display: grid; place-items: center; height: 120px; padding: 20px; border-radius: 12px; background: #fff; color: var(--ms-tinta); font-size: 1.25rem; font-weight: 900; }
.marca img { max-width: 100%; max-height: 80px; object-fit: contain; }
</style>
