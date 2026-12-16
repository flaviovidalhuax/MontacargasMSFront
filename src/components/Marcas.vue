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
.marcas { list-style: none; padding: 0; display: grid; gap: 18px; grid-template-columns: repeat(auto-fill, minmax(min(100%, 200px), 1fr)); }
.marca { position: relative; aspect-ratio: 4 / 3; overflow: hidden; border-radius: 14px; background: var(--ms-amarillo); color: var(--ms-tinta); cursor: pointer;
  box-shadow: 0 8px 20px rgba(0, 0, 0, .25); transition: transform .2s ease, box-shadow .2s ease; }
.marca:hover { transform: translateY(-3px); box-shadow: 0 14px 28px rgba(0, 0, 0, .35); }
.marca:focus-visible { outline: 3px solid #fff; outline-offset: 3px; }
.nombre { position: absolute; inset: 0; display: grid; place-items: center; font-size: 1.15rem; font-weight: 800; letter-spacing: .08em; text-transform: uppercase; }
.vista { position: absolute; inset: 0; display: grid; place-items: center; background: var(--ms-tinta); color: #fff; opacity: 0; transform: scale(1.12); transition: opacity .35s, transform .35s; }
.vista img { position: absolute; inset: 0; width: 100%; height: 100%; object-fit: cover; }
.vista strong { position: absolute; inset: auto 0 0; padding: 26px 14px 10px; background: linear-gradient(transparent, rgba(0,0,0,.85)); letter-spacing: .06em; text-transform: uppercase; font-size: .9rem; }
.marca:hover .vista, .marca:focus .vista { opacity: 1; transform: scale(1); }
@media (max-width: 600px) { .marcas { grid-template-columns: repeat(2, minmax(0, 1fr)); gap: 12px; } .nombre { font-size: .95rem; } }
/* En pantallas táctiles no hay hover: la foto se muestra siempre */
@media (hover: none) { .vista { opacity: 1; transform: none; } }
@media (prefers-reduced-motion: reduce) { .vista, .marca { transition: none; } .marca:hover { transform: none; } }
</style>
