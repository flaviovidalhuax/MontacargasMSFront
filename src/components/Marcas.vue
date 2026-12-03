<template>
  <ul class="marcas">
    <li v-for="m in lista" :key="m.nombre" class="marca" tabindex="0">
      <span class="nombre">{{ m.nombre }}</span>
      <div class="vista">
        <img v-if="m.imagen" :src="m.imagen" :alt="`Montacargas ${m.nombre}`">
        <span v-else>Foto pendiente</span>
        <strong>{{ m.nombre }}</strong>
      </div>
    </li>
  </ul>
</template>

<script setup lang="ts">
import { marcas } from '@/data/catalogo'

// La imagen se busca por nombre en src/assets/marcas/ (ej. nissan.jpg)
const archivos = import.meta.glob<string>('@/assets/marcas/*.{jpg,jpeg,png,webp}', {
  eager: true,
  import: 'default',
})

const lista = marcas.map(nombre => ({
  nombre,
  imagen: Object.entries(archivos).find(([ruta]) =>
    ruta.split('/').pop()!.replace(/\.\w+$/, '').toLowerCase() === nombre.toLowerCase(),
  )?.[1],
}))
</script>

<style scoped>
.marcas { list-style: none; padding: 0; display: grid; gap: 16px; grid-template-columns: repeat(auto-fill, minmax(min(100%, 190px), 1fr)); }
.marca { position: relative; aspect-ratio: 4 / 3; overflow: hidden; border-radius: 12px; background: var(--ms-amarillo); color: var(--ms-tinta); cursor: pointer; }
.nombre { position: absolute; inset: 0; display: grid; place-items: center; font-size: 1.3rem; font-weight: 900; }
.vista { position: absolute; inset: 0; display: grid; place-items: center; background: var(--ms-tinta); color: #fff; opacity: 0; transform: scale(1.12); transition: opacity .35s, transform .35s; }
.vista img { position: absolute; inset: 0; width: 100%; height: 100%; object-fit: cover; }
.vista strong { position: absolute; inset: auto 0 0; padding: 22px 12px 8px; background: linear-gradient(transparent, rgba(0,0,0,.8)); }
.marca:hover .vista, .marca:focus .vista { opacity: 1; transform: scale(1); }
@media (prefers-reduced-motion: reduce) { .vista { transition: none; } }
</style>
