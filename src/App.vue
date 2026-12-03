<template>
  <v-app>
    <v-app-bar color="primary" density="comfortable" :elevation="4">
      <v-app-bar-nav-icon class="d-md-none" aria-label="Menú" @click="menu = !menu" />
      <v-app-bar-title>Montacargas M&amp;S</v-app-bar-title>
      <div class="d-none d-md-flex">
        <v-btn v-for="e in enlaces" :key="e.to" :to="e.to">{{ e.title }}</v-btn>
      </div>
      <v-btn icon="mdi-theme-light-dark" aria-label="Cambiar tema" @click="theme.cycle()" />
    </v-app-bar>

    <v-navigation-drawer v-model="menu" temporary>
      <v-list :items="enlaces.map(e => ({ title: e.title, props: { to: e.to } }))" />
    </v-navigation-drawer>

    <v-main>
      <router-view v-slot="{ Component }">
        <Transition name="pagina" mode="out-in">
          <div :key="route.path">
            <component :is="Component" />
          </div>
        </Transition>
      </router-view>
    </v-main>

    <v-btn class="flotante" icon="mdi-whatsapp" color="green" size="large" aria-label="WhatsApp"
      :href="enlaceWhatsApp('Hola, quiero información sobre montacargas.')" target="_blank" />

    <Footer />
  </v-app>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { useRoute } from 'vue-router'
import { useTheme } from 'vuetify'
import Footer from '@/components/Footer.vue'
import { enlaceWhatsApp } from '@/data/empresa'

const route = useRoute()
const theme = useTheme()
const menu = ref(false)
const enlaces = [
  { title: 'Inicio', to: '/' },
  { title: 'Mantenimiento', to: '/mantenimiento' },
  { title: 'Venta', to: '/venta' },
  { title: 'Galería', to: '/galeria' },
  { title: 'Contacto', to: '/contacto' },
]
</script>

<style scoped>
.flotante { position: fixed; right: 20px; bottom: 20px; z-index: 1000; }
</style>
