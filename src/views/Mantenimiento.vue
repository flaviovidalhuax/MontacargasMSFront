<template>
  <section class="wrap seccion">
    <h1 class="titulo">Mantenimiento de montacargas</h1>
    <p class="entrada">Preventivo, correctivo y asesoría. Elige lo que necesitas y pide tu cotización.</p>
    <div class="rejilla">
      <article v-for="s in servicios" :id="s.id" :key="s.id" class="tarjeta">
        <v-icon :icon="s.icono" color="primary" size="36" />
        <h3>{{ s.titulo }}</h3>
        <p>{{ s.texto }}</p>
        <ul><li v-for="p in s.puntos" :key="p">{{ p }}</li></ul>
        <v-btn class="mt-auto" color="primary" :to="{ path: '/contacto', query: { interes: s.titulo } }">Cotizar</v-btn>
      </article>
    </div>
  </section>

  <section class="wrap seccion">
    <h2 class="subtitulo">Cómo trabajamos</h2>
    <ol class="rejilla pasos">
      <li v-for="(p, i) in proceso" :key="p.titulo" class="tarjeta">
        <span class="num">{{ i + 1 }}</span>
        <h3>{{ p.titulo }}</h3>
        <p>{{ p.texto }}</p>
      </li>
    </ol>
  </section>
</template>

<script setup lang="ts">
import { proceso, servicios } from '@/data/catalogo'
</script>

<style scoped>
.pasos { list-style: none; padding: 0; }
.num { width: 40px; height: 40px; border-radius: 50%; background: var(--ms-amarillo); color: var(--ms-tinta); display: grid; place-items: center; font-weight: 900; }
</style>
