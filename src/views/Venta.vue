<template>
  <section class="wrap seccion">
    <h1 class="titulo">Venta de montacargas</h1>
    <p class="entrada">Dinos qué cargas, a qué altura y dónde trabajas; te proponemos el equipo.</p>

    <v-chip-group v-model="filtro" mandatory selected-class="text-primary" class="mb-5">
      <v-chip v-for="t in tipos" :key="t" :value="t" filter>{{ t }}</v-chip>
    </v-chip-group>

    <div class="rejilla">
      <article v-for="e in visibles" :key="e.nombre" class="tarjeta">
        <div class="foto"><img :src="foto" alt="Montacargas (imagen ilustrativa)"></div>
        <h3>{{ e.nombre }}</h3>
        <p><strong>{{ e.condicion }}</strong></p>
        <p>{{ e.uso }}</p>
        <v-btn class="mt-auto" color="primary" :to="{ path: '/contacto', query: { interes: e.nombre } }">Pedir cotización</v-btn>
      </article>
    </div>
    <p class="nota">Imágenes ilustrativas. Disponibilidad sujeta a confirmación.</p>
  </section>
</template>

<script setup lang="ts">
import { computed, ref } from 'vue'
import foto from '@/assets/galeria/equipos/montacargas-vista-completa.jpg'
import { equipos } from '@/data/catalogo'

const tipos = ['Todos', ...new Set(equipos.map(e => e.tipo))]
const filtro = ref('Todos')
const visibles = computed(() => equipos.filter(e => filtro.value === 'Todos' || e.tipo === filtro.value))
</script>

<style scoped>
.foto { aspect-ratio: 3 / 2; border-radius: 8px; overflow: hidden; }
.foto img { width: 100%; height: 100%; object-fit: cover; transition: transform .5s; }
.tarjeta:hover .foto img { transform: scale(1.08); }
.nota { margin-top: 20px; opacity: .7; font-size: .85rem; }
</style>
