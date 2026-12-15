<template>
  <section class="wrap seccion">
    <h1 class="titulo">Renta de montacargas</h1>
    <p class="entrada">Elige un equipo y pide tu cotización de renta. Dinos por cuánto tiempo lo necesitas, qué cargas y dónde trabajas.</p>

    <v-alert v-if="error" type="warning" variant="tonal" class="mb-4">{{ error }}</v-alert>
    <p v-else-if="!cargando && !cards.length" class="entrada">Pronto publicaremos nuestros equipos en renta. Mientras tanto, <router-link to="/contacto">escríbenos</router-link>.</p>
    <CatalogoCarrusel v-else-if="cards.length" :cards="cards" />

    <p v-if="cards.length" class="nota">Imágenes ilustrativas. Disponibilidad y plazos sujetos a confirmación.</p>
  </section>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import CatalogoCarrusel from '@/components/CatalogoCarrusel.vue'
import { listarCatalogo, type CardEquipo } from '@/data/api'

const cards = ref<CardEquipo[]>([])
const cargando = ref(true)
const error = ref('')

onMounted(async () => {
  try {
    cards.value = await listarCatalogo('RENTA')
  } catch (e) {
    error.value = e instanceof Error ? e.message : 'No se pudieron cargar los equipos en renta.'
  } finally {
    cargando.value = false
  }
})
</script>

<style scoped>
.nota { margin-top: 16px; opacity: .7; font-size: .85rem; }
</style>
